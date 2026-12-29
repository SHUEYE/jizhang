package com.ledger.jz.ui;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.MaterialToolbar;
import com.ledger.jz.R;
import com.ledger.jz.databinding.WidgetDateTitleBottomLayoutBinding;

/** Approved single-row month toolbar; original date-picker, swipe and arrow controls are retained. */
public final class UiBillHeader {
 private UiBillHeader(){}
 public static TextView install(Context c,MaterialToolbar toolbar,WidgetDateTitleBottomLayoutBinding b,String book){
  UiThemes.Palette p=UiThemes.palette(c);toolbar.setTitle(null);toolbar.setSubtitle(null);toolbar.setNavigationContentDescription("打开侧栏");
  UiThemes.remove(b.getRoot());b.getRoot().setPadding(0,0,0,0);b.getRoot().setBackgroundColor(Color.TRANSPARENT);b.getRoot().setElevation(0);b.layoutTip.setVisibility(View.GONE);
  b.layout.setLayoutParams(new FrameLayout.LayoutParams(-1,-1));UiThemes.remove(b.imgLeft);UiThemes.remove(b.imgRight);UiThemes.remove(b.tvTitle);b.layoutButton.removeAllViews();b.layoutButton.setGravity(Gravity.CENTER_VERTICAL);b.layoutButton.setPadding(0,0,0,0);
  LinearLayout title=new LinearLayout(c);title.setOrientation(LinearLayout.VERTICAL);title.setGravity(Gravity.CENTER_VERTICAL);b.tvTitle.setTextSize(14);b.tvTitle.setTypeface(null,Typeface.BOLD);b.tvTitle.setTextColor("grid".equals(p.id)?p.accent:p.ink);b.tvTitle.setGravity(Gravity.START|Gravity.CENTER_VERTICAL);b.tvTitle.setTextAlignment(View.TEXT_ALIGNMENT_GRAVITY);b.tvTitle.setMinWidth(0);b.tvTitle.setMinimumWidth(0);b.tvTitle.setMinHeight(0);b.tvTitle.setMinimumHeight(0);b.tvTitle.setInsetTop(0);b.tvTitle.setInsetBottom(0);b.tvTitle.setPadding(0,0,0,0);b.tvTitle.setCornerRadius(3);b.tvTitle.setBackgroundTintList(ColorStateList.valueOf(Color.TRANSPARENT));b.tvTitle.setRippleColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed},new int[]{}},new int[]{p.soft,Color.TRANSPARENT}));if(android.os.Build.VERSION.SDK_INT>=26)b.tvTitle.setDefaultFocusHighlightEnabled(false);b.tvTitle.setIconResource(R.drawable.ic_group_arrow_bottom);b.tvTitle.setIconSize(UiThemes.dp(c,11));b.tvTitle.setIconPadding(UiThemes.dp(c,4));b.tvTitle.setIconGravity(com.google.android.material.button.MaterialButton.ICON_GRAVITY_TEXT_END);b.tvTitle.setIconTint(ColorStateList.valueOf(p.muted));b.tvTitle.setBackground(null);b.tvTitle.setMaxLines(1);b.tvTitle.setEllipsize(android.text.TextUtils.TruncateAt.END);title.addView(b.tvTitle,new LinearLayout.LayoutParams(-1,UiThemes.dp(c,26)));
  TextView subtitle=UiThemes.text(c,"账单 · "+book,10,p.muted);subtitle.setIncludeFontPadding(false);subtitle.setMaxLines(1);subtitle.setEllipsize(android.text.TextUtils.TruncateAt.END);subtitle.setPadding(0,0,0,UiThemes.dp(c,1));title.addView(subtitle,new LinearLayout.LayoutParams(-1,-2));b.layoutButton.addView(title,new LinearLayout.LayoutParams(0,-1,1));
  for(ImageView arrow:new ImageView[]{b.imgLeft,b.imgRight}){arrow.setPadding(UiThemes.dp(c,9),UiThemes.dp(c,14),UiThemes.dp(c,9),UiThemes.dp(c,14));arrow.setImageTintList(ColorStateList.valueOf(p.muted));b.layoutButton.addView(arrow,new LinearLayout.LayoutParams(UiThemes.dp(c,36),UiThemes.dp(c,48)));}
  toolbar.addView(b.getRoot(),new Toolbar.LayoutParams(-1,UiThemes.dp(c,56),Gravity.START|Gravity.CENTER_VERTICAL));return subtitle;
 }
 public static String monthLabel(com.ledger.jz.detail.vm.DetailListViewModel vm,Context c){if(UiThemes.imported(c)!=null&&"compact".equals(ThemePackage.str(UiThemes.imported(c).page("bills"),"header")))return vm.getDate(false);if(!vm.isCustomDate()&&c.getResources().getConfiguration().fontScale<=1.2f)return vm.getDate(true);return vm.getDate(false);}
}
