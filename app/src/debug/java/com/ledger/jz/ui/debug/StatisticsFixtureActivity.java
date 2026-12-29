package com.ledger.jz.ui.debug;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ledger.jz.entity.*;
import com.ledger.jz.ui.*;
import java.util.*;

/** Explicit, emulator-only synthetic ledger for matching the approved HTML reference. Debug only. */
public class StatisticsFixtureActivity extends AppCompatActivity {
 @Override public void onCreate(Bundle state){UiThemes.overlay(this);super.onCreate(state);TextView result=new TextView(this);result.setPadding(30,100,30,30);setContentView(result);
  if(!getPackageName().endsWith(".astest")||!android.os.Build.FINGERPRINT.contains("generic")||!"SYNTHETIC_ONLY".equals(getIntent().getStringExtra("fixture"))){result.setText("样例数据仅允许在独立测试包模拟器运行");return;}
  try{seed();StatisticsData d=StatisticsData.load(date(2026,12,1).getTime(),date(2027,1,1).getTime()-1,new long[]{com.ledger.jz.core.state.d.s().a().id},false,false);
   if(Math.abs(d.expense-3286)>.001||Math.abs(d.income-12000)>.001||d.typed(0).size()!=8)throw new IllegalStateException("sample aggregate mismatch");
   verifyPredicates();result.setText("统计草图样例：8笔支出 3286.00，收入 12000.00；预算5000；历史5个月。统计筛选、退款净额、原版统计对照与只读检查通过。仅独立测试包。");
  }catch(Exception ex){android.util.Log.e("StatisticsFixture","failed",ex);result.setText("样例失败："+ex.getClass().getSimpleName());}
 }
 void verifyPredicates(){
  List<Long> inserted=new ArrayList<>();long start=date(2026,12,1).getTime(),end=date(2027,1,1).getTime()-1;long[] books={com.ledger.jz.core.state.d.s().a().id};
  DetailEntity source=(DetailEntity)com.ledger.jz.core.db.h.n(DetailEntity.class).g().get(0);
  try{for(int flag=0;flag<9;flag++){DetailEntity probe=source.clone();probe.amount=100;probe.refundAmount=0;
    if(flag==0)probe.isDelete=true;if(flag==1)probe.isPre=true;if(flag==2)probe.isNotInclude=true;if(flag==3)probe.bx=1;if(flag==4)probe.bx=2;if(flag==5)probe.detailType=2;if(flag==6)probe.detailType=3;if(flag==7)probe.accountBook.setTargetId(999999);if(flag==8)probe.refundAmount=30;
    inserted.add(com.ledger.jz.core.db.h.n(DetailEntity.class).j(probe));}
   long count=com.ledger.jz.core.db.h.n(DetailEntity.class).box.count();StatisticsData report=StatisticsData.load(start,end,books,false,false);
   if(Math.abs(report.expense-3356)>.001||report.typed(0).size()!=9||com.ledger.jz.core.db.h.n(DetailEntity.class).box.count()!=count)throw new IllegalStateException("inclusion / refund / readonly mismatch");
   com.ledger.jz.chart.vm.ChartViewModel legacy=new com.ledger.jz.chart.vm.ChartViewModel();legacy.setStartDate(new Date(start));legacy.setEndDate(new Date(end));legacy.setBook(books);legacy.loadSpeedingPieChart();
   if(Math.abs(legacy.getSumSpeeding()-report.expense)>.001||legacy.mSpeedingCount!=9)throw new IllegalStateException("legacy report mismatch");
   java.util.List<com.github.mikephil.charting.data.Entry> oldMonths=legacy.loadEveryMonth(0);
   for(int i=0;i<6;i++){double total=0;for(StatisticsData.Row r:report.history)if(r.type==0&&r.time>=report.monthStarts[i]&&r.time<=report.monthEnds[i])total+=r.amount;if(Math.abs(total-oldMonths.get(i).getY())>.01)throw new IllegalStateException("legacy monthly report mismatch");}
   android.util.Log.i("StatisticsFixture","PASS: inclusion/refund/book/legacy/readonly/monthly-periods");
  }finally{for(long id:inserted)com.ledger.jz.core.db.h.n(DetailEntity.class).o(id);}
 }
 static Date date(int year,int month,int day){Calendar cal=Calendar.getInstance();cal.clear();cal.set(year,month-1,day,12,0,0);return cal.getTime();}
 void seed(){
  AccountBookEntity book=com.ledger.jz.core.state.d.s().a();long bid=book.id;
  com.ledger.jz.core.db.h.n(DetailEntity.class).r();com.ledger.jz.core.db.h.n(BudgetItemEntity.class).r();com.ledger.jz.core.db.h.n(BudgetEntity.class).r();
  AccountEntity bank=account("银行卡",bid,1),wechat=account("微信",bid,3);account("支付宝",bid,3);
  String[] names={"午餐","地铁","日用品","晚餐","家电","家庭聚餐","通勤费用","生活缴费","十二月工资"};
  String[] categories={"餐饮","交通","购物","餐饮","购物","餐饮","交通","居家","工资"};
  String[] shops={"午间食堂","城市交通","生活超市","街角餐厅","线上商城","家庭餐厅","城市交通","生活缴费","工作单位"};
  int[] days={27,27,26,26,23,21,18,12,5};double[] amounts={32,6,128,48,857.8,1234.4,651.2,328.6,12000};double[] factors={1,1.12,.87,1.08,.96,.91};
  for(int ago=0;ago<6;ago++)for(int i=0;i<9;i++){
   int type=i==8?1:0;TypeEntity category=null;for(TypeEntity t:(List<TypeEntity>)com.ledger.jz.core.db.h.n(TypeEntity.class).g())if(t.bookId==bid&&categories[i].equals(t.name))category=t;
   if(category==null){category=new TypeEntity(bid,categories[i],type==1?TypeEntity.ICON.Income:TypeEntity.ICON.Food,type);com.ledger.jz.core.db.h.n(TypeEntity.class).j(category);}
   ItemTypeEntity item=null;for(ItemTypeEntity t:(List<ItemTypeEntity>)com.ledger.jz.core.db.h.n(ItemTypeEntity.class).g())if(t.bookId==bid&&names[i].equals(t.name))item=t;
   if(item==null){item=new ItemTypeEntity(bid,names[i],type);item.type.setTarget(category);com.ledger.jz.core.db.h.n(ItemTypeEntity.class).j(item);}
   DetailEntity r=new DetailEntity();r.amount=Math.round(amounts[i]*(type==1?1-ago*.035:factors[ago])*100)/100d;r.currencyAmount=r.amount;r.baseCurrencyAmount=r.amount;r.accountAmount=r.amount;r.currencyRate=1;r.detailType=type;
   r.time=date(2026,12-ago,days[i]);r.type.setTarget(category);r.itemType.setTarget(item);r.typeName=categories[i];r.itemTypeName=names[i];r.remark=names[i];r.accountBook.setTarget(book);r.account.setTarget(i<4?wechat:bank);
   ShopEntity shop=new ShopEntity();shop.name=shops[i];shop.bookId=bid;com.ledger.jz.core.db.h.n(ShopEntity.class).j(shop);r.shop.setTarget(shop);
   MemberEntity member=null;String mn=i==5||i==7?"家庭":"本人";for(MemberEntity m:(List<MemberEntity>)com.ledger.jz.core.db.h.n(MemberEntity.class).g())if(m.bookId==bid&&mn.equals(m.name))member=m;
   if(member==null){member=new MemberEntity(mn,bid);com.ledger.jz.core.db.h.n(MemberEntity.class).j(member);}r.members.add(member);
   TagEntity tag=new TagEntity();tag.name=i==1||i==6?"通勤":mn.equals("家庭")?"家庭开支":"日常";tag.bookId=bid;com.ledger.jz.core.db.h.n(TagEntity.class).j(tag);r.tags.add(tag);com.ledger.jz.core.db.h.n(DetailEntity.class).j(r);
  }
  BudgetItemEntity budget=new BudgetItemEntity();budget.bookId=bid;budget.name="本月预算";budget.isDefault=true;budget.amount=5000;budget.startDate=date(2026,12,1);budget.endDate=date(2026,12,31);com.ledger.jz.core.db.h.n(BudgetItemEntity.class).j(budget);
 }
 AccountEntity account(String name,long bid,int type){for(AccountEntity a:(List<AccountEntity>)com.ledger.jz.core.db.h.n(AccountEntity.class).g())if(name.equals(a.name))return a;AccountEntity a=new AccountEntity();a.name=name;a.bookId=bid;a.books=Arrays.asList(bid);a.type=type;a.icon="iw7c_155";com.ledger.jz.core.db.h.n(AccountEntity.class).j(a);return a;}
}
