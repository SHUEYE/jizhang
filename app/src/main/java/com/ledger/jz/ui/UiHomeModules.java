package com.ledger.jz.ui;
import android.content.*;
import android.view.*;
import com.ledger.jz.main.home.HomeFragment;
import com.ledger.jz.main.MainActivity;
import com.ledger.jz.detail.*;
import com.ledger.jz.entity.*;
import com.ledger.jz.databinding.DetailListItemBinding;
import java.util.*;

final class UiHomeModules {
 private UiHomeModules(){}
 static List<ThemeModules.Row> rows(HomeFragment f,String key){
  List<ThemeModules.Row> rows=new ArrayList<>();Context c=f.requireContext();ThemePackage theme=UiThemes.imported(c);int limit=ThemeModules.config(theme,"home",key).get("limit").getAsInt();
  if("balance".equals(key))rows.add(new ThemeModules.Row().put("income",f.mBinding.tvMonthIncome.getText()).put("expense",f.mBinding.tvMonthSpeeding.getText()).put("net",f.mBinding.tvMonthBalance1.getText().toString()+f.mBinding.tvMonthBalance2.getText()));
  if("quickEntry".equals(key))for(com.google.gson.JsonElement e:ThemeModules.config(theme,"home",key).getAsJsonArray("fields")){String action=e.getAsString();ThemeModules.Row row=new ThemeModules.Row().put("action",action);row.action=()->{if("entry".equals(action))c.startActivity(new Intent(c,DetailCreateActivity.class));else if(f.requireActivity() instanceof MainActivity){MainActivity a=(MainActivity)f.requireActivity();a.mBinding.viewpager.setCurrentItem(UiNavigation.pageIndex(a,"statistics".equals(action)?"stats":action),false);}};rows.add(row);}
  if("recentBills".equals(key)&&f.mAdapter!=null){List<DetailEntity> items=f.mAdapter.getData();if(items!=null)for(DetailEntity d:items){if(rows.size()>=limit)break;DetailListItemBinding b=DetailListItemBinding.inflate(LayoutInflater.from(c));com.ledger.jz.detail.adapter.b helper=new com.ledger.jz.detail.adapter.b(c,b,true);helper.c(d,true,false,false);helper.d(d,true,true);ThemeModules.Row row=new ThemeModules.Row().put("category",b.tvName.getText()).put("amount",b.tvAmount.getText()).put("date",b.tvDate.getText()).put("account",b.tvAccount.getText()).put("remark",d.remark).put("tags",b.tvTag.getText());ShopEntity shop=d.shop.getTarget();row.put("merchant",shop==null?"":shop.name);row.icon=b.imgIcon;row.action=()->DetailCreateStarter.startToEdit(c,d);rows.add(row);}}
  if("budget".equals(key)&&f.mBudgetListAdapter!=null){List<BudgetItemEntity> items=f.mBudgetListAdapter.getData();if(items!=null)for(BudgetItemEntity item:items){if(rows.size()>=limit)break;double total=item.d(),used=item.speeding;ThemeModules.Row row=new ThemeModules.Row().put("name",item.name).put("used",com.ledger.jz.utils.b.e(used)).put("total",com.ledger.jz.utils.b.e(total)).put("remaining",com.ledger.jz.utils.b.e(total-used)).put("percent",total<=0?"—":String.format(Locale.CHINA,"%.1f%%",used/total*100));row.progress=total<=0?Double.NaN:used/total*100;row.action=()->com.ledger.jz.main.budget.BudgetDetailActivity.startForBudget(c,item.id);rows.add(row);}}
  return rows;
 }
}
