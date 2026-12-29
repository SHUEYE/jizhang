package com.cxincx.jz.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.R;
import com.cxincx.jz.widget.AmountTextView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Display-only preferences. No ledger entities or existing accounting preferences are written. */
public final class UiThemes {
    public static final String[] IDS = {"plain", "grid", "rail"};
    private static String trial;
    public static final class Palette {
        public final String id, name, key;
        public final ThemePackage imported;
        public final int income, expense;
        public final int[] originalColors=new int[6];
        public final int bg, panel, ink, muted, accent, soft, edge, onAccent;
        public final float radius;
        Palette(Context c,String selected){key=selected;imported=ThemePackages.get(c,selected);id=imported==null?selected:imported.family();name=name(selected);String prefix="ui_"+id+"_";String[] originalKeys={"bg","panel","ink","muted","accent","soft"};for(int i=0;i<originalKeys.length;i++)originalColors[i]=color(c,prefix+originalKeys[i]);
            if(imported==null){bg=color(c,prefix+"bg");panel=color(c,prefix+"panel");ink=color(c,prefix+"ink");muted=color(c,prefix+"muted");accent=color(c,prefix+"accent");soft=color(c,prefix+"soft");edge=c.getColor(R.color.ui_edge);onAccent=c.getColor(R.color.ui_on_accent);income=Color.rgb(52,123,100);expense=Color.rgb(174,92,81);radius="grid".equals(id)?16:"rail".equals(id)?4:7;}
            else{boolean night=(c.getResources().getConfiguration().uiMode&android.content.res.Configuration.UI_MODE_NIGHT_MASK)==android.content.res.Configuration.UI_MODE_NIGHT_YES;bg=imported.color(night,"background");panel=imported.color(night,"surface");ink=imported.color(night,"text");muted=imported.color(night,"muted");accent=imported.color(night,"accent");soft=imported.color(night,"soft");edge=imported.color(night,"line");income=imported.color(night,"income");expense=imported.color(night,"expense");onAccent=androidx.core.graphics.ColorUtils.calculateContrast(Color.WHITE,accent)>=androidx.core.graphics.ColorUtils.calculateContrast(Color.BLACK,accent)?Color.WHITE:Color.BLACK;radius=imported.shape("radius");}}

    }
    private UiThemes(){}
    private static int color(Context c,String key){return c.getColor(c.getResources().getIdentifier(key,"color",c.getPackageName()));}
    public static SharedPreferences prefs(Context c){return c.getSharedPreferences("ui_theme_store_v1",Context.MODE_PRIVATE);}
    public static boolean valid(String id){return Arrays.asList(IDS).contains(id)||ThemePackages.known(id);}
    public static String name(String id){ThemePackage t=ThemePackages.cached(id);if(t!=null)return t.name;return "grid".equals(id)?"方格":"rail".equals(id)?"序列":"留白";}
    public static String selected(Context c){String id=prefs(c).getString("active","plain");if(Arrays.asList(IDS).contains(id))return id;if(ThemePackages.get(c,id)!=null)return id;prefs(c).edit().putString("active","plain").putString("statistics","plain").apply();return "plain";}
    public static String effective(Context c){String active=selected(c);return valid(trial)?trial:active;}
    public static ThemePackage imported(Context c){return ThemePackages.get(c,effective(c));}
    public static String base(Context c){ThemePackage t=imported(c);return t==null?effective(c):t.family();}
    public static String changeKey(Context c){ThemePackage t=imported(c);return effective(c)+(t==null?"":"/"+t.revision);}
    public static boolean topNavigation(Context c){ThemePackage t=imported(c);return t==null?"rail".equals(effective(c)):t.topNavigation();}
    public static String statistics(Context c){if(trial!=null)return trial;String id=prefs(c).getString("statistics",selected(c));return valid(id)?id:selected(c);}
    public static Palette palette(Context c){return new Palette(c,effective(c));}
    public static String trial(){return trial;}
    public static void beginTrial(String id){if(valid(id)){trial=id;notifyChange();}}
    public static void cancelTrial(){String old=trial;trial=null;ThemePackages.discard(old);notifyChange();}
    public static void apply(Context c,String id){String requested=id;if(!valid(id))throw new IllegalArgumentException("Unknown UI theme");if(id.startsWith("preview:"))try{id=ThemePackages.install(c,id);}catch(java.io.IOException e){throw new IllegalStateException(e.getMessage(),e);}ThemePackage imported=ThemePackages.get(c,id);if(imported!=null&&!prefs(c).getBoolean("defaults_"+id,false)){com.cxincx.jz.entity.AppConfigEntity.d("top".equals(ThemePackage.str(imported.section("recognition"),"defaultPosition"))?1:0,"auto_card_style");com.cxincx.jz.entity.AppConfigEntity.d(imported.section("recognition").get("dim").getAsBoolean(),"auto_card_dim");prefs(c).edit().putBoolean("defaults_"+id,true).apply();}prefs(c).edit().putString("active",id).putString("statistics",id).commit();trial=null;ThemePackages.discard(requested);notifyChange();}
    public static void setStatistics(Context c,String id){if(valid(id)){prefs(c).edit().putString("statistics",id).commit();notifyChange();}}
    public static void notifyChange(){da.e.b().e(new com.cxincx.jz.core.event.i());}
    public static boolean isFavorite(Context c,String id){return prefs(c).getStringSet("favorites",new HashSet<>()).contains(id);}
    public static void favorite(Context c,String id){Set<String> set=new HashSet<>(prefs(c).getStringSet("favorites",new HashSet<>()));if(!set.add(id))set.remove(id);prefs(c).edit().putStringSet("favorites",set).apply();}
    public static void overlay(Activity a){String id=base(a);a.getTheme().applyStyle("grid".equals(id)?R.style.UiTheme_Grid:"rail".equals(id)?R.style.UiTheme_Rail:R.style.UiTheme_Plain,true);}
    public static Context wrap(Context c){Context base=c instanceof Activity?c:com.cxincx.jz.utils.a.g(c);android.view.ContextThemeWrapper themed=new android.view.ContextThemeWrapper(base,R.style.Theme_Jz);String id=base(c);themed.getTheme().applyStyle("grid".equals(id)?R.style.UiTheme_Grid:"rail".equals(id)?R.style.UiTheme_Rail:R.style.UiTheme_Plain,true);return themed;}
    public static int dp(Context c,float n){return Math.round(n*c.getResources().getDisplayMetrics().density);}
    public static GradientDrawable shape(Context c,int fill,float radius,boolean border){GradientDrawable d=new GradientDrawable();d.setColor(fill);d.setCornerRadius(dp(c,radius));if(border)d.setStroke(dp(c,.6f),c.getColor(R.color.ui_edge));return d;}
    public static TextView text(Context c,String value,float size,int color){TextView t=new TextView(c);t.setText(value);t.setTextSize(size);t.setTextColor(color);return t;}
    public static void remove(View v){if(v!=null&&v.getParent() instanceof ViewGroup)((ViewGroup)v.getParent()).removeView(v);}
    private static boolean isMain(Context c){while(c instanceof android.content.ContextWrapper){if(c instanceof Activity)break;Context next=((android.content.ContextWrapper)c).getBaseContext();if(next==c)break;c=next;}return c instanceof com.cxincx.jz.main.MainActivity || c instanceof com.cxincx.jz.detail.DetailListActivity && ((android.app.Activity)c).getIntent().getBooleanExtra("UI_BILLS_TAB",false);}
    public static void polish(View view){
        if(view==null)return;polish(view,palette(view.getContext()));
    }
    private static void polish(View view,Palette p){
        if(Boolean.TRUE.equals(view.getTag(R.id.ui_module_style)))return;
        if(p.imported!=null){UiPackageStyle.polish(view,p);}
        if(view instanceof MaterialCardView&&view.getTag(R.id.ui_theme_marker)==null){MaterialCardView card=(MaterialCardView)view;card.setCardElevation(0);card.setRadius(dp(view.getContext(),p.radius));card.setCardBackgroundColor(p.panel);card.setStrokeColor(p.edge);card.setStrokeWidth("rail".equals(p.id)?dp(view.getContext(),.6f):0);if(p.imported!=null)UiPackageStyle.card(card,p);}
        if(p.imported==null&&view instanceof AmountTextView){TextView t=(TextView)view;float sp=t.getTextSize()/t.getResources().getDisplayMetrics().scaledDensity;t.setTextSize(TypedValue.COMPLEX_UNIT_SP,Math.min(sp,20));}
        if(view instanceof MaterialToolbar){MaterialToolbar bar=(MaterialToolbar)view;bar.setBackgroundColor(p.bg);bar.setTitleTextColor(p.ink);bar.setNavigationIconTint(p.ink);if(bar.getNavigationIcon()!=null)bar.setNavigationIcon(isMain(view.getContext())?R.drawable.ic_action_menu:R.drawable.ic_action_back);if(bar.getOverflowIcon()!=null){android.graphics.drawable.Drawable overflow=androidx.appcompat.content.res.AppCompatResources.getDrawable(view.getContext(),R.drawable.ic_action_more);if(overflow!=null){overflow.setTint(p.ink);bar.setOverflowIcon(overflow);}}}
        if(view instanceof RecyclerView&&view.getTag(R.id.ui_recycler_marker)==null){RecyclerView rv=(RecyclerView)view;rv.setTag(R.id.ui_recycler_marker,Boolean.TRUE);rv.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener(){public void onChildViewAttachedToWindow(View child){polish(child,p);}public void onChildViewDetachedFromWindow(View child){}});}
        if(view instanceof ViewGroup){ViewGroup g=(ViewGroup)view;for(int i=0;i<g.getChildCount();i++)polish(g.getChildAt(i),p);}
    }
}
