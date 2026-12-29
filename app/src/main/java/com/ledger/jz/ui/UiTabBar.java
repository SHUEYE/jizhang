package com.ledger.jz.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import com.ledger.jz.detail.DetailCreateActivity;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.ledger.jz.R;

/** The single navigation view shared by MainActivity and the root bill list. */
public final class UiTabBar extends LinearLayout {
    public interface Listener {void onSelect(String page);}
    public static final String[] PAGES={"home","bills","accounts","stats"};
    private final TextView[] buttons=new TextView[4];private final UiThemes.Palette palette;private String selected;private long lastClick;
    private static boolean hideHomeBottomTab(){try{return com.ledger.jz.entity.AppConfigEntity.a("hide_home_bottom_tab",false);}catch(Throwable ignored){return false;}}
    public static boolean floating(Context c){ThemePackage t=UiThemes.imported(c);return !hideHomeBottomTab()&&!UiThemes.topNavigation(c)&&(t==null||!"standard".equals(ThemePackage.str(t.section("navigation"),"style")));}
    public UiTabBar(Context context,String page,Listener listener){super(context);setId(R.id.ui_tab_bar);setTag(R.id.ui_module_style,true);palette=UiThemes.palette(context);boolean rail=UiThemes.topNavigation(context);ThemePackage theme=UiThemes.imported(context);boolean showIcons=theme==null?!rail:theme.section("navigation").get("showIcons").getAsBoolean();setGravity(Gravity.CENTER);setBackgroundColor(palette.bg);setPadding(dp(8),dp(4),dp(8),dp(4));if(floating(context)){GradientDrawable glass=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{(palette.panel&0xffffff)|0xd5000000,(palette.soft&0xffffff)|0xc5000000});glass.setCornerRadius(dp(40));glass.setStroke(dp(1),0xb0ffffff);setBackground(glass);setElevation(dp(7));setPadding(dp(7),dp(5),dp(7),dp(5));}String[] labels={rail?"概览":"首页","账单","账户","统计"};int[] icons={R.drawable.ic_home_selector,R.drawable.ic_ui_bill,R.drawable.ic_account_selector,R.drawable.ic_chart_selector};
        for(int i=0;i<4;i++){if(floating(context)&&i==2){TextView add=UiThemes.text(context,"＋",27,palette.onAccent);add.setGravity(Gravity.CENTER);add.setContentDescription("记一笔");add.setBackground(UiThemes.shape(context,palette.accent,28,false));add.setOnClickListener(v->context.startActivity(new Intent(context,DetailCreateActivity.class)));LayoutParams plus=new LayoutParams(dp(48),dp(48));plus.setMargins(dp(5),0,dp(5),0);addView(add,plus);}final String key=PAGES[i];TextView t=UiThemes.text(context,labels[i],12,palette.muted);if(theme!=null){UiPackageStyle.polish(t,palette);t.setTextSize(floating(context)?11:12);}t.setGravity(Gravity.CENTER);t.setMinHeight(dp(rail?42:54));t.setTag("ui_tab_"+key);t.setContentDescription(labels[i]);if(showIcons){Drawable icon=theme==null?AppCompatResources.getDrawable(context,icons[i]):UiPackageStyle.icon(context,"stats".equals(key)?"statistics":key,palette.muted);if(icon!=null){icon=icon.mutate();icon.setBounds(0,0,dp(19),dp(19));t.setCompoundDrawables(null,icon,null,null);t.setCompoundDrawablePadding(dp(3));}}t.setOnClickListener(v->{long now=SystemClock.elapsedRealtime();if(key.equals(selected)||now-lastClick<300)return;lastClick=now;listener.onSelect(key);});buttons[i]=t;addView(t,new LayoutParams(0,-2,1));}setCurrent(page);
    }
    private int dp(float n){return UiThemes.dp(getContext(),n);}
    public void setCurrent(String page){selected=page;for(int i=0;i<4;i++){boolean active=PAGES[i].equals(page);TextView t=buttons[i];t.setSelected(active);t.setTextColor(active?palette.accent:palette.muted);t.setBackground(active?UiThemes.shape(getContext(),floating(getContext())?(palette.accent&0xffffff)|0x18000000:palette.soft,floating(getContext())?32:palette.imported!=null?palette.radius:"rail".equals(palette.id)?3:12,false):null);Drawable icon=t.getCompoundDrawables()[1];if(icon!=null){icon.setState(active?new int[]{android.R.attr.state_checked}:new int[]{});icon.setTint(active?palette.accent:palette.muted);}}}
    public String current(){return selected;}
}
