package com.ledger.jz.ui;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.widget.ImageView;
import com.ledger.jz.R;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.*;
/** Decode catalog images off the UI thread, near display size, and reuse a bounded bitmap cache. */
final class UiPreviewBitmaps {
 private static final LruCache<String,Bitmap> CACHE=new LruCache<String,Bitmap>(12*1024){@Override protected int sizeOf(String key,Bitmap value){return Math.max(1,value.getAllocationByteCount()/1024);}};
 private static final ExecutorService WORKERS=Executors.newFixedThreadPool(2);
 private static final Handler UI=new Handler(Looper.getMainLooper());
 static void load(Context context,ImageView image,String theme,String page,int heightDp){int height=UiThemes.dp(context,heightDp);image.setTag(R.id.ui_image_height,heightDp);String key=theme+"/"+page+"/"+height;image.setTag(R.id.ui_image_request,key);Bitmap cached=CACHE.get(key);if(cached!=null){image.setImageBitmap(cached);return;}image.setImageDrawable(null);AssetManager assets=context.getApplicationContext().getAssets();WeakReference<ImageView> target=new WeakReference<>(image);WORKERS.execute(()->{try{Bitmap bitmap=CACHE.get(key);if(bitmap==null){String path="ui-themes/"+theme+"_"+page+".webp";BitmapFactory.Options bounds=new BitmapFactory.Options();bounds.inJustDecodeBounds=true;try(InputStream in=assets.open(path)){BitmapFactory.decodeStream(in,null,bounds);}BitmapFactory.Options options=new BitmapFactory.Options();options.inSampleSize=1;while(bounds.outHeight/(options.inSampleSize*2)>=height)options.inSampleSize*=2;try(InputStream in=assets.open(path)){bitmap=BitmapFactory.decodeStream(in,null,options);}if(bitmap==null)return;CACHE.put(key,bitmap);if(com.ledger.jz.BuildConfig.DEBUG)android.util.Log.d("UiThemePreview",key+" decoded "+bitmap.getWidth()+"x"+bitmap.getHeight()+" bytes="+bitmap.getAllocationByteCount());}final Bitmap result=bitmap;UI.post(()->{ImageView view=target.get();if(view!=null&&key.equals(view.getTag(R.id.ui_image_request)))view.setImageBitmap(result);});}catch(Exception e){android.util.Log.w("UiThemePreview","Preview unavailable",e);}});}
}
