package com.ledger.jz.ui;
import android.app.Application;
import android.content.Context;
import android.graphics.*;
import android.view.*;
import androidx.test.core.app.ApplicationProvider;
import com.google.gson.*;
import java.util.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=34,application=Application.class,shadows=ThemePackageTest.Prefs.class)
public class UiPackageStatisticsTest {
 @Test public void allSevenNativeWidgetsMeasureDrawAndDrillToTheGroupedRecords()throws Exception{
  Context context=ApplicationProvider.getApplicationContext();ThemePackages.resetForTests();UiThemes.cancelTrial();
  ThemePackage theme=ThemePackage.parse(ThemePackageTest.fixture("plain"));String id=ThemePackages.install(context,ThemePackages.stage(context,theme));UiThemes.apply(context,id);
  ThemeStatisticsTest fixtures=new ThemeStatisticsTest();StatisticsData data=fixtures.data();long anchor=fixtures.date(2026,12,28);
  for(String kind:new String[]{"table","rank","line","bar","donut","heatmap","kpi"}){
   JsonObject component=fixtures.component();component.addProperty("type",kind);if("heatmap".equals(kind))component.getAsJsonObject("binding").addProperty("dimension","day");
   JsonArray components=new JsonArray();components.add(component);Map<String,ThemeStatistics.Result> queries=UiPackageStatistics.compute(components,data,anchor);List<StatisticsData.Row> drilled=new ArrayList<>();
   View view=new UiPackageStatistics(context,data,anchor,(name,rows)->drilled.addAll(rows),queries).render(component);
   view.measure(View.MeasureSpec.makeMeasureSpec(360,View.MeasureSpec.EXACTLY),View.MeasureSpec.makeMeasureSpec(5000,View.MeasureSpec.AT_MOST));view.layout(0,0,360,view.getMeasuredHeight());assertTrue(kind,view.getMeasuredHeight()>50);
   Bitmap image=Bitmap.createBitmap(360,view.getMeasuredHeight(),Bitmap.Config.ARGB_8888);view.draw(new Canvas(image));image.recycle();
   View target=findDrill(view);assertNotNull(kind,target);target.performClick();assertFalse(kind,drilled.isEmpty());assertTrue(kind,drilled.stream().allMatch(row->row.id==2||row.id==3));
  }
 }
 private View findDrill(View view){if(view instanceof UiPackageStatistics.NativePlot&&!("donut".equals(((UiPackageStatistics.NativePlot)view).kind)))return view;if(view.getContentDescription()!=null&&view.getContentDescription().toString().contains("笔，查看明细"))return view;if(view instanceof ViewGroup){ViewGroup group=(ViewGroup)view;for(int i=0;i<group.getChildCount();i++){View found=findDrill(group.getChildAt(i));if(found!=null)return found;}}return null;}
}
