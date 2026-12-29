package com.cxincx.jz.ui;

import android.content.Context;
import android.net.Uri;
import android.util.AtomicFile;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/** Private, bounded theme storage. Atomic updates keep one previous version. No ledger writes. */
public final class ThemePackages {
 private static final Map<String,ThemePackage> CACHE=new ConcurrentHashMap<>();
 private static String scope;
 private ThemePackages(){}
 private static synchronized File folder(Context c){File dir=new File(c.getFilesDir(),"theme-packages");String path=dir.getAbsolutePath();if(!path.equals(scope)){CACHE.clear();scope=path;}if(!dir.exists()&&!dir.mkdirs())throw new IllegalStateException("无法创建主题目录");return dir;}
 private static boolean safe(String id){return id!=null&&id.matches("(community|user)\\.[a-z0-9]+(?:[.-][a-z0-9]+)*")&&id.length()<=80;}
 private static File file(Context c,String id,boolean previous){if(!safe(id))throw new IllegalArgumentException("主题标识无效");return new File(folder(c),id+(previous?".previous":".jztheme"));}
 public static byte[] read(InputStream input)throws IOException{try(InputStream in=input;ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] buf=new byte[8192];int n;while((n=in.read(buf))!=-1){if(out.size()+n>ThemePackage.MAX_BYTES)throw new IOException("主题文件超过512KB");out.write(buf,0,n);}return out.toByteArray();}}
 public static ThemePackage read(Context c,Uri uri)throws IOException{InputStream in=c.getContentResolver().openInputStream(uri);if(in==null)throw new IOException("无法读取主题文件");return ThemePackage.parse(read(in));}
 public static synchronized ThemePackage get(Context c,String id){folder(c);ThemePackage cached=CACHE.get(id);if(cached!=null)return cached;if(!safe(id))return null;File f=file(c,id,false);if(!f.exists()&&!new File(f.getPath()+".bak").exists())return null;try{ThemePackage theme=ThemePackage.parse(read(new AtomicFile(f).openRead()));if(!id.equals(theme.id))return null;CACHE.put(id,theme);return theme;}catch(IOException|RuntimeException e){return null;}}
 public static synchronized boolean known(String id){return id!=null&&CACHE.containsKey(id);}
 public static synchronized ThemePackage cached(String id){return id==null?null:CACHE.get(id);}
 public static synchronized String stage(Context c,ThemePackage theme){folder(c);String key="preview:"+UUID.randomUUID();CACHE.put(key,theme);return key;}
 public static synchronized void discard(String key){if(key!=null&&key.startsWith("preview:"))CACHE.remove(key);}
 public static synchronized List<ThemePackage> list(Context c){File[] files=folder(c).listFiles((d,n)->n.endsWith(".jztheme")||n.endsWith(".jztheme.bak"));List<ThemePackage> result=new ArrayList<>();Set<String> ids=new HashSet<>();if(files!=null)for(File f:files){String name=f.getName();String id=name.substring(0,name.length()-(name.endsWith(".bak")?12:8));if(!ids.add(id))continue;ThemePackage t=get(c,id);if(t!=null)result.add(t);}Collections.sort(result,(a,b)->a.name.compareTo(b.name));return result;}
 private static void write(File file,byte[] data)throws IOException{
  File backup=new File(file.getPath()+".bak"),fresh=new File(file.getPath()+".new");
  if(backup.exists()){if(file.exists()&&!file.delete())throw new IOException("无法恢复主题文件");if(!backup.renameTo(file))throw new IOException("无法恢复主题备份");}
  boolean hadPrevious=file.exists();
  try{
   try(FileOutputStream out=new FileOutputStream(fresh)){out.write(data);out.getFD().sync();}
   if(hadPrevious&&!file.renameTo(backup))throw new IOException("无法备份当前主题");
   if(!fresh.renameTo(file))throw new IOException("无法提交主题文件");
   if(!Arrays.equals(read(new FileInputStream(file)),data))throw new IOException("主题写入校验失败");
   if(backup.exists()&&!backup.delete())throw new IOException("无法完成主题提交");
  }catch(IOException e){if(backup.exists()){if(file.exists())file.delete();backup.renameTo(file);}else if(!hadPrevious&&file.exists())file.delete();if(fresh.exists())fresh.delete();throw e;}
 }

 public static synchronized String install(Context c,String key)throws IOException{ThemePackage theme=get(c,key);if(theme==null)throw new IOException("待导入主题已失效，请重新选择文件");File target=file(c,theme.id,false);if(!target.exists()&&list(c).size()>=20)throw new IOException("最多保存20个导入主题，请先移除不使用的主题");byte[] bytes=theme.source().getBytes(StandardCharsets.UTF_8);if(target.exists()){byte[] old=read(new AtomicFile(target).openRead());if(Arrays.equals(old,bytes)){CACHE.put(theme.id,theme);discard(key);return theme.id;}write(file(c,theme.id,true),old);}write(target,bytes);CACHE.put(theme.id,theme);discard(key);return theme.id;}
 public static synchronized boolean hasPrevious(Context c,String id){return safe(id)&&file(c,id,true).exists();}
 public static synchronized void restore(Context c,String id)throws IOException{File previous=file(c,id,true);byte[] old=read(new AtomicFile(previous).openRead());ThemePackage theme=ThemePackage.parse(old);if(!id.equals(theme.id))throw new IOException("上一版主题标识不一致");File target=file(c,id,false);byte[] current=read(new AtomicFile(target).openRead());write(previous,current);try{write(target,old);}catch(IOException e){try{write(previous,old);}catch(IOException ignored){}throw e;}CACHE.put(id,theme);}
 public static synchronized void remove(Context c,String id)throws IOException{if(!safe(id))throw new IOException("主题标识无效");File target=file(c,id,false);new AtomicFile(target).delete();if(target.exists())throw new IOException("未能移除主题");new AtomicFile(file(c,id,true)).delete();CACHE.remove(id);}
 public static synchronized void resetForTests(){CACHE.clear();scope=null;}
}
