package com.ledger.jz;
import com.ledger.jz.ui.StatisticsData;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class StatisticsDataTest {
 StatisticsData.Row row(double amount,int type,String category){StatisticsData.Row r=new StatisticsData.Row();r.amount=amount;r.type=type;r.category=category;r.item=category;r.account="现金";r.shop="商家";return r;}
 @Test public void categoryCountsNetAmountsAndSeparatesIncome(){StatisticsData s=new StatisticsData();s.rows.add(row(80,0,"餐饮"));s.rows.add(row(20,0,"餐饮"));s.rows.add(row(500,1,"工资"));List<StatisticsData.Group> g=s.groups(s.rows,0,0);assertEquals(1,g.size());assertEquals(100,g.get(0).amount,0);assertEquals(2,g.get(0).rows.size());assertEquals(500,s.groups(s.rows,0,1).get(0).amount,0);}
 @Test public void overlappingTagsKeepSourceTotalIndependent(){StatisticsData s=new StatisticsData();StatisticsData.Row r=row(90,0,"购物");r.tags.put("家庭",90d);r.tags.put("日常",90d);s.rows.add(r);List<StatisticsData.Group> g=s.groups(s.rows,2,0);assertEquals(2,g.size());assertEquals(90,StatisticsData.sum(s.rows),0);assertEquals(180,g.get(0).amount+g.get(1).amount,0);}
 @Test public void memberGroupsUseAllocatedAmounts(){StatisticsData s=new StatisticsData();StatisticsData.Row r=row(100,0,"餐饮");r.members.put("甲",35d);r.members.put("乙",65d);s.rows.add(r);List<StatisticsData.Group> g=s.groups(s.rows,3,0);assertEquals("乙",g.get(0).name);assertEquals(65,g.get(0).amount,0);assertEquals(100,g.get(0).amount+g.get(1).amount,0);}
 @Test public void hiddenUnassignedDimensionsDoNotRemoveLedgerRows(){StatisticsData s=new StatisticsData();StatisticsData.Row r=row(100,0,"餐饮");r.tags.put("无标签",100d);r.shop="无商家";s.rows.add(r);s.hideTags=true;s.hideShops=true;assertTrue(s.groups(s.rows,2,0).isEmpty());assertTrue(s.groups(s.rows,4,0).isEmpty());assertEquals(100,StatisticsData.sum(s.rows),0);}
 @Test public void noBaselineDoesNotInventPercentage(){assertEquals("—",StatisticsData.change(100,0));assertEquals("+20.0%",StatisticsData.change(120,100));assertEquals("-20.0%",StatisticsData.change(80,100));}
 @Test public void calendarDaysRespectDstAndLeapYears(){TimeZone old=TimeZone.getDefault();try{TimeZone.setDefault(TimeZone.getTimeZone("America/New_York"));Calendar c=Calendar.getInstance();c.clear();c.set(2024,Calendar.MARCH,9);long a=c.getTimeInMillis();c.set(2024,Calendar.MARCH,11,23,59,59);assertEquals(3,StatisticsData.dayCount(a,c.getTimeInMillis()));c.clear();c.set(2024,1,1);a=c.getTimeInMillis();c.set(2024,1,29,23,59,59);assertEquals(29,StatisticsData.dayCount(a,c.getTimeInMillis()));assertEquals(0,StatisticsData.dayCount(a,a-1));}finally{TimeZone.setDefault(old);}}
 @Test public void dailyDrillIncludesOnlyRequestedRange(){StatisticsData s=new StatisticsData();StatisticsData.Row a=row(10,0,"餐饮"),b=row(20,1,"工资");a.time=100;b.time=200;s.rows.add(a);s.rows.add(b);assertEquals(1,s.between(100,199).size());assertEquals(a,s.between(100,199).get(0));assertEquals(2,s.between(100,200).size());}
}
