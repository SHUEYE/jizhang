package com.ledger.jz.main.budget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.ledger.base.widget.EmptySwipeRecyclerView;
import com.ledger.jz.databinding.BudgetDetailHeaderBinding;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.detail.vm.DetailListViewModel;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.setting.cycle.m;
import com.ledger.jz.widget.BudgetProgressBar;
import java.util.Date;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetDetailActivity extends DetailListActivity {
    public static final String KEY = "init_budget";
    public BudgetDetailHeaderBinding mBudgetBinding;
    public s3.a vm;

    public static void startForBudget(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) BudgetDetailActivity.class);
        intent.putExtra(KEY, j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(DetailListViewModel detailListViewModel) {
        s3.a aVar = this.vm;
        if (aVar.f8960a == null) {
            return false;
        }
        detailListViewModel.setSearchModel(aVar.a());
        return true;
    }
    public void initListHeader(EmptySwipeRecyclerView emptySwipeRecyclerView) {
        this.mBinding.emptyLayout.setVisibility(8);
        emptySwipeRecyclerView.setEmptyListener(null);
        emptySwipeRecyclerView.setEmptyView(null);
        BudgetDetailHeaderBinding budgetDetailHeaderBindingInflate = BudgetDetailHeaderBinding.inflate(getLayoutInflater(), emptySwipeRecyclerView, false);
        this.mBudgetBinding = budgetDetailHeaderBindingInflate;
        BudgetProgressBar budgetProgressBar = budgetDetailHeaderBindingInflate.progressBar;
        Context context = budgetProgressBar.getContext();
        com.ledger.jz.core.util.j.m(f1.b.j(context, 24), budgetProgressBar.f2415a);
        com.ledger.jz.core.util.j.m(f1.b.j(context, 32), budgetProgressBar.c);
        budgetProgressBar.c.setBackgroundColor(com.ledger.jz.core.util.c.f(context));
        TextView textView = new TextView(context);
        budgetProgressBar.f2416b = textView;
        textView.setTextSize(11.0f);
        budgetProgressBar.f2416b.setTextColor(com.ledger.jz.core.util.c.e(context));
        budgetProgressBar.f2416b.setText("今天");
        budgetProgressBar.f2416b.setMaxLines(1);
        budgetProgressBar.addView(budgetProgressBar.f2416b, new FrameLayout.LayoutParams(-2, -2));
        TextView textView2 = budgetProgressBar.f2416b;
        int iJ = f1.b.j(context, 34);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView2.getLayoutParams();
        if (marginLayoutParams.topMargin != iJ) {
            marginLayoutParams.topMargin = iJ;
            textView2.setLayoutParams(marginLayoutParams);
        }
        budgetProgressBar.f2416b.setVisibility(8);
        this.mBudgetBinding.progressBar.setType(this.vm.f8960a.detailType);
        this.mBudgetBinding.btnChart.setOnClickListener(new c(this, 0));
        this.mBudgetBinding.btnTransfer.setOnClickListener(new c(this, 1));
        this.mBudgetBinding.btnEdit.setOnClickListener(new c(this, 2));
        emptySwipeRecyclerView.addHeaderView(this.mBudgetBinding.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(DetailListViewModel detailListViewModel) {
        super.initView(detailListViewModel);
        this.mBinding.fab.setOnClickListener(new c(this, 3));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public DetailListViewModel initViewModel(Bundle bundle) {
        long longExtra = getIntent().getLongExtra(KEY, -1L);
        s3.a aVar = new s3.a();
        if (longExtra > 0) {
            BudgetItemEntity budgetItemEntity = (BudgetItemEntity) com.ledger.jz.core.db.h.n(BudgetItemEntity.class).d(longExtra);
            aVar.f8960a = budgetItemEntity;
            if (budgetItemEntity != null) {
                budgetItemEntity.e();
            }
        }
        this.vm = aVar;
        return super.initViewModel(bundle);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (this.vm.f8960a == null) {
            return true;
        }
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_delete, menu);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBudgetUpdate(r3.a aVar) {
        this.vm.b();
        ((DetailListViewModel) getViewModel()).setSearchModel(this.vm.a());
        ((DetailListViewModel) getViewModel()).loadData();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateChangedEvent(com.ledger.jz.utils.f fVar) {
        onEventBudgetUpdate(null);
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_delete) {
            return super.onOptionsItemSelected(menuItem);
        }
        BudgetItemEntity budgetItemEntity = this.vm.f8960a;
        if (budgetItemEntity.isDefault) {
            com.ledger.jz.widget.dialog.d.u(this, com.ledger.jz.R.string.budget_delete_default_msg);
        } else {
            com.ledger.jz.widget.dialog.d.e(this, getString(com.ledger.jz.R.string.budget_delete_msg, budgetItemEntity.name), new com.ledger.jz.book.f(4, this));
        }
        return true;
    }
    public boolean showSearchAll() {
        return false;
    }
    public void updateListView(List<com.ledger.jz.detail.vm.f> list) {
        double d;
        double d7;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        super.updateListView(list);
        if (k0.a.B(list)) {
            this.mHeaderBinding.getRoot().setVisibility(8);
        } else {
            this.mHeaderBinding.getRoot().setVisibility(0);
        }
        BudgetItemEntity budgetItemEntityB = this.vm.b();
        double d15 = budgetItemEntityB.d();
        if (budgetItemEntityB.detailType != 2) {
            d = d15;
            double dA = com.ledger.jz.core.util.d.A(d - budgetItemEntityB.speeding);
            d7 = budgetItemEntityB.todaySpeeding;
            if (dA >= 0.0d) {
                this.mBudgetBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA));
                this.mBudgetBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.j(this));
                if (budgetItemEntityB.detailType == 0) {
                    this.mBudgetBinding.tvBudgetBalanceTitle.setText("预算剩余");
                } else {
                    this.mBudgetBinding.tvBudgetBalanceTitle.setText("目标剩余");
                }
            } else {
                this.mBudgetBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA * (-1.0d)));
                if (budgetItemEntityB.detailType == 0) {
                    this.mBudgetBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.b(this));
                    this.mBudgetBinding.tvBudgetBalanceTitle.setText("预算超支");
                } else {
                    this.mBudgetBinding.tvBudgetBalanceTitle.setTextColor(getColor(com.ledger.jz.R.color.amount_green));
                    this.mBudgetBinding.tvBudgetBalanceTitle.setText("目标超额");
                }
            }
            if (d > 0.0d) {
                d10 = 100.0d;
                d11 = (budgetItemEntityB.speeding / d) * 100.0d;
            } else {
                d10 = 100.0d;
                d11 = 100.0d;
            }
            this.mBudgetBinding.progressBar.setProgress((int) Math.ceil(d11));
            StringBuilder sb = new StringBuilder("剩余");
            d12 = dA;
            sb.append(com.ledger.jz.utils.b.a(Math.min(Math.max(0.0d, d10 - d11), d10)));
            sb.append("%");
            this.mBudgetBinding.tvProgress.setText(sb.toString());
        } else if (d15 >= 0.0d) {
            double dA2 = com.ledger.jz.core.util.d.A(d15 - budgetItemEntityB.speeding);
            d7 = budgetItemEntityB.todaySpeeding;
            if (dA2 >= 0.0d) {
                this.mBudgetBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA2));
                this.mBudgetBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.j(this));
                this.mBudgetBinding.tvBudgetBalanceTitle.setText("目标剩余");
            } else {
                this.mBudgetBinding.tvBudget.setText(com.ledger.jz.utils.b.g((-1.0d) * dA2));
                this.mBudgetBinding.tvBudgetBalanceTitle.setTextColor(getColor(com.ledger.jz.R.color.amount_green));
                this.mBudgetBinding.tvBudgetBalanceTitle.setText("目标超额");
            }
            double d16 = budgetItemEntityB.speeding;
            if (d15 == 0.0d) {
                d14 = d16 >= 0.0d ? 100 : 0;
            } else {
                d14 = (d16 / d15) * 100.0d;
            }
            this.mBudgetBinding.progressBar.setProgress((int) Math.ceil(d14));
            this.mBudgetBinding.tvProgress.setText("剩余" + com.ledger.jz.utils.b.a(Math.min(Math.max(0.0d, 100.0d - d14), 100.0d)) + "%");
            d12 = dA2;
            d = d15;
        } else {
            d = d15;
            double d17 = -d;
            double dA3 = com.ledger.jz.core.util.d.A(budgetItemEntityB.speeding + d17);
            d7 = -budgetItemEntityB.todaySpeeding;
            if (dA3 >= 0.0d) {
                this.mBudgetBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA3));
                this.mBudgetBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.j(this));
                this.mBudgetBinding.tvBudgetBalanceTitle.setText("预算剩余");
            } else {
                this.mBudgetBinding.tvBudget.setText(com.ledger.jz.utils.b.g((-1.0d) * dA3));
                this.mBudgetBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.b(this));
                this.mBudgetBinding.tvBudgetBalanceTitle.setText("预算超支");
            }
            double d18 = ((-budgetItemEntityB.speeding) / d17) * 100.0d;
            this.mBudgetBinding.progressBar.setProgress((int) Math.ceil(d18));
            this.mBudgetBinding.tvProgress.setText("剩余" + com.ledger.jz.utils.b.a(Math.min(Math.max(0.0d, 100.0d - d18), 100.0d)) + "%");
            d12 = dA3;
        }
        int i10 = budgetItemEntityB.detailType;
        String str = "今日额度";
        if (i10 == 2) {
            str = d >= 0.0d ? "今日目标" : "今日额度";
            this.mBudgetBinding.tvLimitTitle.setText("总目标");
            this.mBudgetBinding.tvSpeedingTitle.setText("已结余");
        } else if (i10 == 1) {
            this.mBudgetBinding.tvLimitTitle.setText("总目标");
            this.mBudgetBinding.tvSpeedingTitle.setText("已收入");
            str = "今日目标";
        } else {
            this.mBudgetBinding.tvLimitTitle.setText("总预算");
            this.mBudgetBinding.tvSpeedingTitle.setText("已支出");
        }
        this.mBudgetBinding.tvDate.setText(o1.h.i(budgetItemEntityB.startDate, budgetItemEntityB.endDate));
        this.mBudgetBinding.tvLimitValue.setText(com.ledger.jz.utils.b.e(d));
        this.mBudgetBinding.tvLimitAvg.setText("日均 " + com.ledger.jz.utils.b.e(d / ((double) m.j(budgetItemEntityB.startDate, budgetItemEntityB.endDate))));
        this.mBudgetBinding.tvSpeedingValue.setText(com.ledger.jz.utils.b.e(budgetItemEntityB.speeding));
        Date dateN = m.n(new Date());
        int iJ = m.j(budgetItemEntityB.startDate, budgetItemEntityB.endDate.getTime() > dateN.getTime() ? dateN : budgetItemEntityB.endDate);
        this.mBudgetBinding.tvSpeedingAvg.setText("日均 " + com.ledger.jz.utils.b.e(budgetItemEntityB.speeding / ((double) iJ)));
        if (budgetItemEntityB.isRepeat || !budgetItemEntityB.f(dateN)) {
            int iJ2 = m.j(new Date(), budgetItemEntityB.endDate);
            if (budgetItemEntityB.detailType == 2) {
                d13 = 0.0d;
                if (d < 0.0d) {
                    d = -d;
                }
            } else {
                d13 = 0.0d;
            }
            double dMax = Math.max(d13, (d12 + d7) / ((double) iJ2));
            StringBuilder sbW = androidx.appcompat.app.f.w(str, " ");
            sbW.append(com.ledger.jz.utils.b.e(dMax));
            sbW.append("，剩余 ");
            sbW.append(com.ledger.jz.utils.b.e(Math.max(d13, dMax - d7)));
            this.mBudgetBinding.tvValue.setText(sbW.toString());
            this.mBudgetBinding.progressBar.setSecondaryProgress(d > d13 ? (int) Math.ceil((((d / ((double) m.j(budgetItemEntityB.startDate, budgetItemEntityB.endDate))) * ((double) m.j(budgetItemEntityB.startDate, new Date()))) / d) * 100.0d) : 0);
        } else {
            this.mBudgetBinding.progressBar.setSecondaryProgress(0);
            this.mBudgetBinding.tvValue.setText("");
        }
        setTitle(this.vm.f8960a.name);
    }
}
