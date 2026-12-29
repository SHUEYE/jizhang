package com.cxincx.jz;
import android.app.Application;
import android.content.Intent;
import android.os.Looper;
import android.view.*;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.test.core.app.ApplicationProvider;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.main.vm.MainViewModel;
import com.cxincx.jz.databinding.MainActivityBinding;
import com.cxincx.jz.ui.*;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.junit.*;import org.junit.runner.RunWith;import org.robolectric.*;import org.robolectric.annotation.Config;
import static org.junit.Assert.*;
@RunWith(RobolectricTestRunner.class) @Config(sdk=34,application=Application.class,shadows=RootNavigationTest.Preferences.class)
public class RootNavigationTest {
 @org.robolectric.annotation.Implements(value=com.cxincx.jz.entity.AppConfigEntity.class,isInAndroidSdk=false) public static class Preferences {@org.robolectric.annotation.Implementation public static int b(String name,int fallback){return fallback;}@org.robolectric.annotation.Implementation public static boolean a(String name,boolean fallback){return fallback;}}
 @Before public void setup(){new AppSmokeTest().setUp();UiThemes.cancelTrial();}
 public static class Host extends MainActivity {MainViewModel vm;int starts;@Override public MainViewModel getViewModel(){if(vm==null)vm=new MainViewModel();return vm;}@Override public void startActivity(Intent intent){starts++;}}
 public static class QueryProbe extends UiBillsViewModel {int queries;@Override public void loadData(){queries++;}void clear(){super.onCleared();}}
 @Test public void rootBillTabReusesPagerWithoutLaunchingAnActivity(){Host a=Robolectric.buildActivity(Host.class).get();a.setTheme(R.style.Theme_Jz);UiThemes.apply(a,"plain");a.mBinding=MainActivityBinding.inflate(LayoutInflater.from(a));a.mBinding.viewpager.setAdapter(new PagerAdapter(){public int getCount(){return 4;}public boolean isViewFromObject(@NonNull View v,@NonNull Object object){return v==object;}@NonNull public Object instantiateItem(@NonNull ViewGroup parent,int position){FrameLayout page=new FrameLayout(parent.getContext());parent.addView(page);return page;}public void destroyItem(@NonNull ViewGroup p,int position,@NonNull Object item){p.removeView((View)item);}});Shadows.shadowOf(Looper.getMainLooper()).idleFor(400,TimeUnit.MILLISECONDS);UiNavigation.configure(a);View root=a.mBinding.getRoot();root.findViewWithTag("ui_tab_bills").performClick();assertEquals(3,a.mBinding.viewpager.getCurrentItem());assertEquals("bills",UiNavigation.currentPage(a));assertEquals(0,a.starts);Shadows.shadowOf(Looper.getMainLooper()).idleFor(400,TimeUnit.MILLISECONDS);root.findViewWithTag("ui_tab_home").performClick();assertEquals(UiNavigation.pageIndex(a,"home"),a.mBinding.viewpager.getCurrentItem());assertEquals(0,a.starts);}
 @Test public void rootBillModelKeepsMonthAndKeywordAcrossViewInitialization(){UiBillsViewModel vm=new UiBillsViewModel();vm.mSearchModel=new com.cxincx.jz.detail.vm.DetailQueryModel();Date start=new Date(1_700_000_000_000L);vm.setStartDate(start);vm.mKeyWord="午餐";vm.mSortType=2;vm.setArguments(new android.os.Bundle());assertEquals(start,vm.getStartDate());assertEquals("午餐",vm.mKeyWord);assertEquals(2,vm.mSortType);}
 @Test public void rapidKeywordChangesProduceOneQueryForTheLatestText(){QueryProbe vm=new QueryProbe();vm.setKeyWord("l");vm.setKeyWord("lu");vm.setKeyWord("lunch");assertEquals(0,vm.queries);Shadows.shadowOf(Looper.getMainLooper()).idleFor(179,TimeUnit.MILLISECONDS);assertEquals(0,vm.queries);Shadows.shadowOf(Looper.getMainLooper()).idleFor(1,TimeUnit.MILLISECONDS);assertEquals(1,vm.queries);assertEquals("lunch",vm.mKeyWord);vm.setKeyWord("lunch");Shadows.shadowOf(Looper.getMainLooper()).idleFor(200,TimeUnit.MILLISECONDS);assertEquals(1,vm.queries);}
 @Test public void hiddenStatisticsPageIgnoresAnotherPagesDatePicker(){com.cxincx.jz.chart.ChartFragment f=new com.cxincx.jz.chart.ChartFragment();f.mHasPaused=false;f.setUserVisibleHint(false);f.onEventDateUpdate(null);assertNull(f.getViewModel());}
 @Test public void clearedRootPageDoesNotRunAnOldPendingSearch(){QueryProbe vm=new QueryProbe();vm.setKeyWord("x");vm.clear();Shadows.shadowOf(Looper.getMainLooper()).idleFor(300,TimeUnit.MILLISECONDS);assertEquals(0,vm.queries);}
}
