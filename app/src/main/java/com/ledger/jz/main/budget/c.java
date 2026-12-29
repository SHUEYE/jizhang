package com.ledger.jz.main.budget;

import android.content.Context;
import android.view.View;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.chart.ChartListActivity;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.setting.cycle.m;
import com.hjq.toast.Toaster;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BudgetDetailActivity f1972b;

    public /* synthetic */ c(BudgetDetailActivity budgetDetailActivity, int i10) {
        this.f1971a = i10;
        this.f1972b = budgetDetailActivity;
    }
    public final void onClick(View view) {
        int i10;
        boolean z4;
        boolean z7;
        switch (this.f1971a) {
            case 0:
                BudgetDetailActivity budgetDetailActivity = this.f1972b;
                XXBaseActivity<?> activity = budgetDetailActivity.getActivity();
                BudgetItemEntity budgetItemEntity = budgetDetailActivity.vm.f8960a;
                DetailFilterModel detailFilterModel = new DetailFilterModel();
                detailFilterModel.f1459h = k0.a.H(budgetItemEntity.itemTypes);
                detailFilterModel.f1460i = k0.a.H(budgetItemEntity.accounts);
                detailFilterModel.f1462k = k0.a.H(budgetItemEntity.members);
                detailFilterModel.f1461j = k0.a.H(budgetItemEntity.tags);
                detailFilterModel.f1463l = k0.a.H(budgetItemEntity.shops);
                detailFilterModel.f1468q = new int[]{1};
                int i11 = budgetItemEntity.detailType;
                if (i11 == 0) {
                    i10 = com.ledger.jz.R.string.chart_type_speeding_item;
                } else if (i11 == 1) {
                    i10 = com.ledger.jz.R.string.chart_type_income;
                } else {
                    i10 = m.j(budgetItemEntity.startDate, budgetItemEntity.endDate) / 365 > 0 ? com.ledger.jz.R.string.chart_type_balance : com.ledger.jz.R.string.chart_type_balance_day;
                }
                int i12 = budgetItemEntity.type;
                if (i12 == 1) {
                    z7 = false;
                    z4 = true;
                } else {
                    z4 = false;
                    z7 = false;
                }
                Date date = budgetItemEntity.startDate;
                Date date2 = budgetItemEntity.endDate;
                boolean z10 = budgetItemEntity.isRepeat;
                if (!z10 || i12 == 2) {
                    z7 = true;
                }
                ChartListActivity.start(activity, i10, z4, null, date, date2, z7, z10, detailFilterModel, 1, -1L, null);
                break;
            case 1:
                BudgetDetailActivity budgetDetailActivity2 = this.f1972b;
                BudgetItemEntity budgetItemEntity2 = budgetDetailActivity2.vm.f8960a;
                if (budgetItemEntity2.speeding < budgetItemEntity2.d()) {
                    budgetDetailActivity2.startActivity(BudgetTransferActivity.create(budgetDetailActivity2.getActivity(), budgetItemEntity2.id));
                } else {
                    Toaster.show(com.ledger.jz.R.string.budget_transfer_tip_none);
                }
                break;
            case 2:
                BudgetDetailActivity budgetDetailActivity3 = this.f1972b;
                BudgetItemEntity budgetItemEntity3 = budgetDetailActivity3.vm.f8960a;
                budgetDetailActivity3.startActivity(BudgetEditActivity.create(budgetDetailActivity3.getActivity(), budgetItemEntity3.id, budgetItemEntity3.detailType));
                break;
            default:
                BudgetDetailActivity budgetDetailActivity4 = this.f1972b;
                int i13 = budgetDetailActivity4.vm.f8960a.detailType;
                if (i13 == 2) {
                    i13 = -1;
                }
                DetailCreateStarter.startToCreateNew((Context) budgetDetailActivity4.getActivity(), i13);
                break;
        }
    }
}
