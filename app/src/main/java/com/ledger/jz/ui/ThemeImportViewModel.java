package com.ledger.jz.ui;
import android.app.Application;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.*;
import java.util.*;
import java.util.concurrent.*;

/** Import work survives rotation; parsing and file updates run off the main thread. */
public final class ThemeImportViewModel extends AndroidViewModel {
 public static final class Event {public String type,key,message;public long serial;Event(String t,String k,String m,long n){type=t;key=k;message=m;serial=n;}}
 final MutableLiveData<List<ThemePackage>> themes=new MutableLiveData<>();
 final MutableLiveData<Event> events=new MutableLiveData<>();
 final MutableLiveData<Boolean> busy=new MutableLiveData<>(false);
 private final ExecutorService io=Executors.newSingleThreadExecutor();
 String pending;long serial,consumed;
 public ThemeImportViewModel(@NonNull Application app){super(app);}
 void refresh(){io.execute(()->{try{themes.postValue(ThemePackages.list(getApplication()));}catch(RuntimeException e){event("error",null,e.getMessage());}});}
 void open(Uri uri){busy.setValue(true);io.execute(()->{try{ThemePackage theme=ThemePackages.read(getApplication(),uri);ThemePackages.discard(pending);pending=ThemePackages.stage(getApplication(),theme);event("preview",pending,null);}catch(Exception e){event("error",null,e.getMessage());}finally{busy.postValue(false);}});}
 void install(String key,boolean apply){busy.setValue(true);io.execute(()->{try{String id=ThemePackages.install(getApplication(),key);UiThemeCatalog.onInstalled(getApplication(),id);pending=null;themes.postValue(ThemePackages.list(getApplication()));event(apply?"apply":"installed",id,null);}catch(Exception e){event("error",null,e.getMessage());}finally{busy.postValue(false);}});}
 void remove(String id){busy.setValue(true);io.execute(()->{try{boolean active=id.equals(UiThemes.selected(getApplication()));String trial=UiThemes.trial();ThemePackage preview=trial==null?null:ThemePackages.cached(trial);ThemePackages.remove(getApplication(),id);UiThemeCatalog.onRemoved(getApplication(),id);if(active)UiThemes.prefs(getApplication()).edit().putString("active","plain").putString("statistics","plain").commit();if(id.equals(trial)||preview!=null&&id.equals(preview.id))UiThemes.cancelTrial();themes.postValue(ThemePackages.list(getApplication()));event("changed",id,"已移除主题");}catch(Exception e){event("error",null,e.getMessage());}finally{busy.postValue(false);}});}
 void restore(String id){busy.setValue(true);io.execute(()->{try{ThemePackages.restore(getApplication(),id);themes.postValue(ThemePackages.list(getApplication()));event("changed",id,"已恢复上一版");}catch(Exception e){event("error",null,e.getMessage());}finally{busy.postValue(false);}});}
 private synchronized void event(String type,String key,String message){events.postValue(new Event(type,key,message,++serial));}
 void cancelPending(){ThemePackages.discard(pending);pending=null;}
 @Override protected void onCleared(){io.shutdownNow();if(!Objects.equals(pending,UiThemes.trial()))ThemePackages.discard(pending);}
}
