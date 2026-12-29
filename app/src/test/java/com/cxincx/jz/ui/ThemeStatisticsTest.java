package com.cxincx.jz.ui;
import android.app.Application;
import com.google.gson.*;
import java.util.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;
@RunWith(RobolectricTestRunner.class) @Config(sdk=34,application=Application.class)
public class ThemeStatisticsTest {
 long date(int year,int month,int day){Calendar c=Calendar.getInstance();c.clear();c.set(year,month-1,day,12,0,0);return c.getTimeInMillis();}
 JsonObject component()throws Exception{return ThemePackage.parse(ThemePackageTest.fixture("plain")).components().get(0).getAsJsonObject();}
 StatisticsData.Row row(long id,int month,int day,int type,double amount,String category,String account){StatisticsData.Row r=new StatisticsData.Row();r.id=id;r.time=date(2026,month,day);r.type=type;r.amount=amount;r.category=category;r.account=account;r.book="日常账本";r.shop="商户";r.item=category;r.tags.put("日常",amount);return r;}
 StatisticsData data(){StatisticsData d=new StatisticsData();d.rows.add(row(1,12,5,1,1000,"工资","银行"));d.rows.add(row(2,12,6,0,40,"餐饮","微信"));d.rows.add(row(3,12,7,0,60,"购物","银行"));d.rows.add(row(4,11,6,0,20,"餐饮","微信"));return d;}
 @Test public void metricsUseOnlyRelevantRecordsAndWeightedAverage()throws Exception{JsonObject c=component();ThemeStatistics.Result q=ThemeStatistics.query(data(),c,date(2026,12,28));assertEquals(100,q.total,0.0001);assertEquals(2,q.count);c.getAsJsonObject("binding").addProperty("metric","income");q=ThemeStatistics.query(data(),c,date(2026,12,28));assertEquals(1000,q.total,0.0001);assertEquals(1,q.count);c.getAsJsonObject("binding").addProperty("metric","net");assertEquals(900,ThemeStatistics.query(data(),c,date(2026,12,28)).total,.0001);c.getAsJsonObject("binding").addProperty("metric","average");assertEquals(50,ThemeStatistics.query(data(),c,date(2026,12,28)).total,.0001);}
 @Test public void filtersAndDrilldownContainTheSameRecords()throws Exception{JsonObject c=component();c.getAsJsonObject("binding").addProperty("account","微信");ThemeStatistics.Result q=ThemeStatistics.query(data(),c,date(2026,12,28));assertEquals(40,q.total,.0001);assertEquals(1,q.records.size());assertEquals(2,q.visible.get(0).rows.get(0).id);assertEquals(100,q.visible.get(0).change,.0001);}
 @Test public void displayLimitDoesNotChangeTotalsOrShareDenominator()throws Exception{StatisticsData d=data();d.rows.add(row(5,12,8,0,20,"交通","微信"));d.rows.add(row(6,12,9,0,80,"居家","银行"));JsonObject c=component();c.getAsJsonObject("display").addProperty("limit",3);ThemeStatistics.Result q=ThemeStatistics.query(d,c,date(2026,12,28));assertEquals(3,q.visible.size());assertEquals(4,q.all.size());assertEquals(200,q.total,.0001);assertEquals(40,q.visible.get(0).share,.0001);}
 @Test public void multiTagGroupsDoNotDuplicateOverallLedgerTotals()throws Exception{StatisticsData d=data();d.rows.get(1).tags.put("通勤",40d);JsonObject c=component();c.getAsJsonObject("binding").addProperty("dimension","tag");ThemeStatistics.Result q=ThemeStatistics.query(d,c,date(2026,12,28));assertEquals(100,q.total,.0001);assertTrue(q.overlappingTags);assertEquals(2,q.records.size());assertEquals(140,q.all.stream().mapToDouble(g->g.value).sum(),.0001);}
 @Test public void periodsCoverWholeCalendarCyclesWithLeapYears(){ThemeStatistics.Period q=ThemeStatistics.period(date(2024,2,20),"month");assertEquals("2024-02-01",StatisticsData.date(q.start,"yyyy-MM-dd"));assertEquals("2024-02-29",StatisticsData.date(q.end,"yyyy-MM-dd"));q=ThemeStatistics.period(date(2026,5,10),"quarter");assertEquals("2026-04-01",StatisticsData.date(q.start,"yyyy-MM-dd"));assertEquals("2026-06-30",StatisticsData.date(q.end,"yyyy-MM-dd"));}
 @Test public void yearGroupingAndZeroBaselineDoNotInventComparison()throws Exception{JsonObject c=component();c.getAsJsonObject("binding").addProperty("range","year");c.getAsJsonObject("binding").addProperty("dimension","month");ThemeStatistics.Result q=ThemeStatistics.query(data(),c,date(2026,12,28));assertEquals(120,q.total,.0001);assertEquals(2,q.all.size());assertNull(q.all.get(0).change);}
}
