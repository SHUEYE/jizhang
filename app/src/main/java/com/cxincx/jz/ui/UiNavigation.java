package com.cxincx.jz.ui;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.cxincx.jz.R;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.main.vm.MainViewModel;

public final class UiNavigation {
    private UiNavigation(){}
    public static int pageIndex(MainActivity a,String page){if("bills".equals(page))return 3;int style=((MainViewModel)a.getViewModel()).getBottomBarStyle();return "accounts".equals(page)?(style==2?0:style==1?2:1):"stats".equals(page)?(style==1?1:2):(style==2?1:0);}
    public static void systemBars(android.app.Activity a){UiThemes.Palette p=UiThemes.palette(a);a.getWindow().setStatusBarColor(p.bg);a.getWindow().setNavigationBarColor(p.bg);boolean night=(a.getResources().getConfiguration().uiMode&android.content.res.Configuration.UI_MODE_NIGHT_MASK)==android.content.res.Configuration.UI_MODE_NIGHT_YES;androidx.core.view.WindowInsetsControllerCompat control=androidx.core.view.WindowCompat.getInsetsController(a.getWindow(),a.getWindow().getDecorView());boolean light=androidx.core.graphics.ColorUtils.calculateLuminance(p.bg)>.5;control.setAppearanceLightStatusBars(light);control.setAppearanceLightNavigationBars(light);}
    public static String currentPage(MainActivity a){int index=a.mBinding.viewpager.getCurrentItem();return index==3?"bills":index==pageIndex(a,"stats")?"stats":index==pageIndex(a,"accounts")?"accounts":"home";}
    public static void openMain(android.app.Activity from,String page,boolean drawer){Intent intent=new Intent(from,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP).putExtra("UI_PREVIEW_PAGE",page).putExtra("UI_OPEN_DRAWER",drawer);from.startActivity(intent);from.finish();}
    public static void relocateRail(MainActivity a){if(!UiThemes.topNavigation(a))return;View nav=a.findViewById(R.id.ui_nav_container);if(nav==null)return;View root=findHost(a.mBinding.viewpager,currentPage(a));ViewGroup target=root==null?null:(ViewGroup)root.findViewById(R.id.app_bar_layout);if(target!=null&&nav.getParent()!=target){UiThemes.remove(nav);target.addView(nav,new com.google.android.material.appbar.AppBarLayout.LayoutParams(-1,-2));}}
    private static View findHost(View view,String key){if(key.equals(view.getTag(R.id.ui_nav_host)))return view;if(view instanceof ViewGroup){ViewGroup g=(ViewGroup)view;for(int i=0;i<g.getChildCount();i++){View found=findHost(g.getChildAt(i),key);if(found!=null)return found;}}return null;}
    public static void configure(MainActivity a){
        if(a.mBinding==null||!(a.mBinding.bottomNavView.getParent() instanceof LinearLayout))return;
        LinearLayout host=(LinearLayout)a.mBinding.bottomNavView.getParent();View old=host.findViewById(R.id.ui_nav_container);if(old!=null)UiThemes.remove(old);View oldBanner=host.findViewById(R.id.ui_trial_banner);if(oldBanner!=null&&oldBanner.getParent()==host)host.removeView(oldBanner);
        systemBars(a);host.setFitsSystemWindows(true);UiThemes.Palette p=UiThemes.palette(a);boolean rail=UiThemes.topNavigation(a);a.mBinding.bottomNavView.setVisibility(View.GONE);
        LinearLayout container=new LinearLayout(a);container.setOrientation(LinearLayout.VERTICAL);container.setId(R.id.ui_nav_container);container.setBackgroundColor(p.bg);
        UiTabBar nav=new UiTabBar(a,currentPage(a),page->a.mBinding.viewpager.setCurrentItem(pageIndex(a,page),false));
        LinearLayout.LayoutParams navParams=new LinearLayout.LayoutParams(-1,-2);if(UiTabBar.floating(a))navParams.setMargins(UiThemes.dp(a,14),UiThemes.dp(a,8),UiThemes.dp(a,14),UiThemes.dp(a,12));container.addView(nav,navParams);if(rail){TextView add=UiThemes.text(a,"＋  记一笔",14,p.onAccent);add.setGravity(Gravity.CENTER);add.setMinHeight(UiThemes.dp(a,46));add.setBackground(UiThemes.shape(a,p.accent,5,false));add.setOnClickListener(v->a.startActivity(new Intent(a,DetailCreateActivity.class)));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(UiThemes.dp(a,16),UiThemes.dp(a,6),UiThemes.dp(a,16),UiThemes.dp(a,8));
            // Keep the navigation above the pager; the fixed record action stays below it.
            LinearLayout bottom=new LinearLayout(a);bottom.setTag("ui_rail_record");bottom.addView(add,lp);View previous=null;for(int i=0;i<host.getChildCount();i++)if("ui_rail_record".equals(host.getChildAt(i).getTag()))previous=host.getChildAt(i);if(previous!=null)host.removeView(previous);host.addView(bottom);host.addView(container,0);
        }else{View previous=null;for(int i=0;i<host.getChildCount();i++)if("ui_rail_record".equals(host.getChildAt(i).getTag()))previous=host.getChildAt(i);if(previous!=null)host.removeView(previous);host.addView(container);}
        Runnable selected=()->{nav.setCurrent(currentPage(a));if(UiTabBar.floating(a)&&!AppConfigEntity.a("hide_home_bottom_tab",false)){View pageRoot=findHost(a.mBinding.viewpager,currentPage(a));if(pageRoot!=null){View fab=pageRoot.findViewById(R.id.fab);if(fab!=null)fab.setVisibility(View.GONE);}}relocateRail(a);if("stats".equals(currentPage(a)))UiStatisticsPage.onVisible(a);};Object oldListener=a.mBinding.viewpager.getTag(R.id.ui_nav_container);if(oldListener instanceof ViewPager.OnPageChangeListener)a.mBinding.viewpager.removeOnPageChangeListener((ViewPager.OnPageChangeListener)oldListener);ViewPager.OnPageChangeListener listener=new ViewPager.SimpleOnPageChangeListener(){@Override public void onPageSelected(int position){selected.run();}};a.mBinding.viewpager.setTag(R.id.ui_nav_container,listener);a.mBinding.viewpager.addOnPageChangeListener(listener);selected.run();
        if(AppConfigEntity.a("hide_home_bottom_tab",false))container.setVisibility(View.GONE);
        if(UiThemes.trial()!=null){LinearLayout banner=new LinearLayout(a);banner.setId(R.id.ui_trial_banner);banner.setGravity(Gravity.CENTER_VERTICAL);banner.setPadding(UiThemes.dp(a,12),UiThemes.dp(a,3),UiThemes.dp(a,8),UiThemes.dp(a,3));banner.setBackgroundColor(p.soft);banner.addView(UiThemes.text(a,"试用 · "+UiThemes.name(UiThemes.trial()),12,p.ink),new LinearLayout.LayoutParams(0,-2,1));TextView apply=UiThemes.text(a,"应用",12,p.accent);apply.setPadding(UiThemes.dp(a,12),UiThemes.dp(a,12),UiThemes.dp(a,12),UiThemes.dp(a,12));apply.setOnClickListener(v->UiThemeApply.apply(a,UiThemes.trial()));banner.addView(apply);TextView cancel=UiThemes.text(a,"退出",12,p.muted);cancel.setPadding(UiThemes.dp(a,12),UiThemes.dp(a,12),UiThemes.dp(a,12),UiThemes.dp(a,12));cancel.setOnClickListener(v->UiThemes.cancelTrial());banner.addView(cancel);container.addView(banner,0);}
    }
}
