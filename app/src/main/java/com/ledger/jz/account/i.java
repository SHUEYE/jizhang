package com.ledger.jz.account;

import android.view.View;
import com.ledger.jz.account.vm.AccountChartViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountChartActivity f1160b;

    public /* synthetic */ i(AccountChartActivity accountChartActivity, int i10) {
        this.f1159a = i10;
        this.f1160b = accountChartActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.AccountChartActivity.j(com.ledger.jz.account.AccountChartActivity, com.ledger.jz.account.vm.AccountChartViewModel):void */
    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1159a) {
            case 0:
                AccountChartActivity accountChartActivity = this.f1160b;
                ((AccountChartViewModel) accountChartActivity.getViewModel()).setAssetsPie(!((AccountChartViewModel) accountChartActivity.getViewModel()).isAssetsPieNotPercent());
                accountChartActivity.updateAssetsPie((AccountChartViewModel) accountChartActivity.getViewModel());
                break;
            default:
                AccountChartActivity accountChartActivity2 = this.f1160b;
                ((AccountChartViewModel) accountChartActivity2.getViewModel()).setDebtPie(!((AccountChartViewModel) accountChartActivity2.getViewModel()).isDebtPieNotPercent());
                accountChartActivity2.updateDebtPie((AccountChartViewModel) accountChartActivity2.getViewModel());
                break;
        }
    }
}
