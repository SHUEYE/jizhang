package com.ledger.jz.ui;
import android.view.*;
import android.widget.*;
import androidx.core.widget.NestedScrollView;
import com.ledger.jz.R;
import com.ledger.jz.account.*;
import com.ledger.jz.account.vm.*;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.databinding.AccountManageListItemBinding;
import com.google.gson.JsonElement;
import java.util.*;

/** Presents existing account model results without changing its calculations or queries. */
public final class UiAccountModules {
 private UiAccountModules(){}
 public static void attach(AccountFragment f){
  if(f.mBinding==null||f.mHeaderBinding==null||!ThemeModules.enabled(UiThemes.imported(f.requireContext()),"accounts"))return;
  Object existing=f.mBinding.getRoot().getTag(R.id.ui_account_modules);State state=existing instanceof State?(State)existing:new State(f);f.mBinding.getRoot().setTag(R.id.ui_account_modules,state);state.render();
 }
 static final class State {
  final AccountFragment f;final NestedScrollView scroll;final LinearLayout body;final MenuItem back,privacy;boolean original;
  State(AccountFragment f){this.f=f;scroll=new NestedScrollView(f.requireContext());body=new LinearLayout(f.requireContext());body.setOrientation(1);body.setPadding(dp(12),dp(8),dp(12),dp(16));scroll.addView(body);ViewGroup parent=(ViewGroup)f.mBinding.rvList.getParent();parent.addView(scroll,parent.indexOfChild(f.mBinding.rvList),f.mBinding.rvList.getLayoutParams());f.mBinding.rvList.setVisibility(View.GONE);back=f.mBinding.toolbar.getMenu().add("返回主题布局");back.setVisible(false);back.setOnMenuItemClickListener(item->{original=false;scroll.setVisibility(View.VISIBLE);f.mBinding.rvList.setVisibility(View.GONE);back.setVisible(false);return true;});privacy=f.mBinding.toolbar.getMenu().add("隐藏金额");privacy.setOnMenuItemClickListener(item->{f.mHeaderBinding.imgShowAmount.performClick();return true;});}
  int dp(int n){return UiThemes.dp(f.requireContext(),n);}
  void render(){
   ThemePackage theme=UiThemes.imported(f.requireContext());if(theme==null)return;AccountFragmentViewModel vm=(AccountFragmentViewModel)f.getViewModel();boolean hidden=UiPackagePages.hidden()||vm.isHideAmount();privacy.setTitle(hidden?"显示金额":"隐藏金额");int position=scroll.getScrollY();body.removeAllViews();body.setBackgroundColor(UiThemes.palette(f.requireContext()).bg);
   List<ThemeModules.Row> assets=new ArrayList<>(),debts=new ArrayList<>();List<com.ledger.jz.account.vm.j> groups=vm.getAccountGroupModelLiveData().getValue();
   int assetLimit=ThemeModules.config(theme,"accounts","accounts").get("limit").getAsInt(),debtLimit=ThemeModules.config(theme,"accounts","liabilities").get("limit").getAsInt();
   if(groups!=null)for(com.ledger.jz.account.vm.j group:groups)if(group.f1093a!=null)for(Object raw:group.f1093a){AccountEntity entity=(AccountEntity)raw;boolean liability=(entity.type==2||entity.type==7)&&entity.balance<0;List<ThemeModules.Row> target=liability?debts:assets;if(target.size()>=(liability?debtLimit:assetLimit))continue;AccountManageListItemBinding b=AccountManageListItemBinding.inflate(f.getLayoutInflater());new com.ledger.jz.account.adapter.b(f.requireContext(),b).a(entity,hidden,false,vm.getMaskId(),1,0);ThemeModules.Row row=new ThemeModules.Row().put("name",b.tvName.getText()).put("balance",b.tvAmount.getText()).put("currency",com.ledger.jz.setting.currency.c.d(entity.currency).code).put("remark",entity.remark).put("detail",b.tvSubName.getText().toString()+" "+b.tvAccount.getText());row.icon=b.imgIcon;row.action=()->AccountDetailActivity.start(f.requireContext(),entity);target.add(row);}
   ThemeModules.Row totals=new ThemeModules.Row().put("netWorth",f.mHeaderBinding.tvBalance1.getText().toString()+f.mHeaderBinding.tvBalance2.getText()).put("assets",f.mHeaderBinding.tvSum.getText()).put("liabilities",f.mHeaderBinding.tvBorrow.getText());
   for(JsonElement element:theme.page("accounts").getAsJsonArray("sections")){String key=element.getAsString();body.addView(ThemeModules.render(f.requireContext(),theme,"accounts",key,"netWorth".equals(key)?Collections.singletonList(totals):"accounts".equals(key)?assets:debts,hidden));}
   TextView all=UiThemes.text(f.requireContext(),"完整账户管理 ›",13,UiThemes.palette(f.requireContext()).accent);all.setPadding(dp(8),dp(12),dp(8),dp(12));all.setMinHeight(dp(44));all.setOnClickListener(v->{original=true;scroll.setVisibility(View.GONE);f.mBinding.rvList.setVisibility(View.VISIBLE);back.setVisible(true);});body.addView(all);scroll.post(()->scroll.scrollTo(0,position));
  }
 }
}
