package com.cxincx.jz.ui;
import android.app.Activity;
import android.os.*;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.concurrent.*;
/** The live-preview banner also commits files in the background. */
public final class UiThemeApply {
 private static final ExecutorService IO=Executors.newSingleThreadExecutor();
 private static final Handler MAIN=new Handler(Looper.getMainLooper());
 private UiThemeApply(){}
 public static void apply(Activity activity,String key){if(key==null)return;if(!key.startsWith("preview:")){try{UiThemes.apply(activity,key);}catch(RuntimeException e){Toast.makeText(activity,e.getMessage(),Toast.LENGTH_LONG).show();}return;}
  AlertDialog progress=new MaterialAlertDialogBuilder(activity).setTitle("应用主题").setMessage("正在保存主题配置…").setCancelable(false).create();progress.show();android.content.Context app=activity.getApplicationContext();IO.execute(()->{try{String id=ThemePackages.install(app,key);MAIN.post(()->{if(progress.isShowing()&&!activity.isDestroyed())progress.dismiss();try{UiThemes.apply(app,id);ThemePackages.discard(key);}catch(RuntimeException e){Toast.makeText(app,e.getMessage(),Toast.LENGTH_LONG).show();}});}catch(Exception e){MAIN.post(()->{if(progress.isShowing()&&!activity.isDestroyed())progress.dismiss();Toast.makeText(app,"无法应用主题："+e.getMessage(),Toast.LENGTH_LONG).show();});}});
 }
}
