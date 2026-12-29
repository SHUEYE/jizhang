package com.ledger.jz.account;

import com.ledger.jz.account.vm.AccountChartViewModel;
import com.google.android.material.button.MaterialButtonToggleGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountChartActivity f1157b;

    public /* synthetic */ h(AccountChartActivity accountChartActivity, int i10) {
        this.f1156a = i10;
        this.f1157b = accountChartActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z4) {
        switch (this.f1156a) {
            case 0:
                if (z4) {
                    AccountChartActivity accountChartActivity = this.f1157b;
                    accountChartActivity.mHeaderBinding.toggleGroup3.setEnabled(false);
                    accountChartActivity.mHeaderBinding.progressBar.setVisibility(0);
                    new g(i10, 0, this).f(new Void[0]);
                }
                break;
            case 1:
                if (z4) {
                    AccountChartActivity accountChartActivity2 = this.f1157b;
                    ((AccountChartViewModel) accountChartActivity2.getViewModel()).setAssetsByType(i10 == com.ledger.jz.R.id.btnType1);
                    ((AccountChartViewModel) accountChartActivity2.getViewModel()).loadPie();
                }
                break;
            default:
                if (z4) {
                    AccountChartActivity accountChartActivity3 = this.f1157b;
                    ((AccountChartViewModel) accountChartActivity3.getViewModel()).setDebtByType(i10 == com.ledger.jz.R.id.btnType2);
                    ((AccountChartViewModel) accountChartActivity3.getViewModel()).loadPie();
                }
                break;
        }
    }
}
