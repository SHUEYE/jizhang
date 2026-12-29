package com.cxincx.jz.ui;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cxincx.jz.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

/** Card choices live in the existing automatic-accounting card settings page. */
public final class UiCardSettings {
 private UiCardSettings(){}
 public static void add(Activity activity,LinearLayout host){if(host.findViewById(R.id.ui_card_preview_top)!=null)return;UiThemes.Palette p=UiThemes.palette(activity);String theme=UiThemes.effective(activity);TextView title=UiThemes.text(activity,UiThemes.name(theme)+"的识别卡片",17,p.ink);title.setTypeface(null,android.graphics.Typeface.BOLD);title.setPadding(dp(activity,16),dp(activity,22),dp(activity,16),dp(activity,6));host.addView(title);TextView note=UiThemes.text(activity,"样式随主题切换。顶部和底部的选择分别保存。",12,p.muted);note.setPadding(dp(activity,16),0,dp(activity,16),dp(activity,12));host.addView(note);group(activity,host,theme,true,p);group(activity,host,theme,false,p);}
 private static int dp(Activity a,int n){return UiThemes.dp(a,n);}
 private static void group(Activity a,LinearLayout host,String theme,boolean top,UiThemes.Palette p){TextView label=UiThemes.text(a,top?"顶部悬浮样式":"底部弹出样式",13,p.ink);label.setPadding(dp(a,16),dp(a,12),dp(a,16),dp(a,8));host.addView(label);MaterialButtonToggleGroup choices=new MaterialButtonToggleGroup(a);choices.setSingleSelection(true);choices.setSelectionRequired(true);int[] ids=top?new int[]{R.id.ui_card_top_a,R.id.ui_card_top_b}:new int[]{R.id.ui_card_bottom_a,R.id.ui_card_bottom_b};for(int i=0;i<2;i++){MaterialButton button=new MaterialButton(a);button.setId(ids[i]);ThemePackage pkg=UiThemes.imported(a);button.setText(pkg==null?UiCardPreferences.name(theme,i):pkg.cardName(top,i));button.setTextSize(12);button.setCheckable(true);button.setMinWidth(0);button.setMinimumWidth(0);button.setMinHeight(dp(a,44));button.setInsetTop(0);button.setInsetBottom(0);button.setPadding(dp(a,6),0,dp(a,6),0);int[][] states={new int[]{android.R.attr.state_checked},new int[]{}};button.setBackgroundTintList(new ColorStateList(states,new int[]{p.accent,p.panel}));button.setTextColor(new ColorStateList(states,new int[]{p.onAccent,p.ink}));choices.addView(button,new LinearLayout.LayoutParams(0,-2,1));}choices.check(ids[UiCardPreferences.get(a,theme,top)]);choices.addOnButtonCheckedListener((g,id,checked)->{if(checked)UiCardPreferences.set(a,theme,top,id==ids[1]?1:0);});LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(dp(a,16),0,dp(a,16),dp(a,7));host.addView(choices,lp);MaterialButton preview=new MaterialButton(a);preview.setId(top?R.id.ui_card_preview_top:R.id.ui_card_preview_bottom);preview.setText(top?"预览顶部悬浮卡片":"预览底部弹出卡片");preview.setTextSize(12);preview.setBackgroundTintList(ColorStateList.valueOf(p.soft));preview.setTextColor(p.accent);preview.setOnClickListener(v->UiAutoDashboard.preview(a,top));LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,-2);pp.setMargins(dp(a,16),0,dp(a,16),dp(a,9));host.addView(preview,pp);}
}
