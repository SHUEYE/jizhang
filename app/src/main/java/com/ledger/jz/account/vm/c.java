package com.ledger.jz.account.vm;

import com.ledger.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountChartViewModel f1208b;

    public /* synthetic */ c(AccountChartViewModel accountChartViewModel, int i10) {
        this.f1207a = i10;
        this.f1208b = accountChartViewModel;
    }
    public final void run() {
        switch (this.f1207a) {
            case 0:
                int iMin = Math.min(10, AppConfigEntity.b("account_pie_item_count", 6)) - 1;
                AccountChartViewModel accountChartViewModel = this.f1208b;
                accountChartViewModel.mPieItemCount = iMin;
                accountChartViewModel.mShowAssets = AppConfigEntity.a("account_chart_show1", true);
                accountChartViewModel.mShowDebt = AppConfigEntity.a("account_chart_show2", true);
                com.ledger.jz.core.db.h.H(new a8.c(16, this));
                accountChartViewModel.mLiveData.postValue(accountChartViewModel);
                break;
            default:
                int iMin2 = Math.min(10, AppConfigEntity.b("account_pie_item_count", 6)) - 1;
                AccountChartViewModel accountChartViewModel2 = this.f1208b;
                accountChartViewModel2.mPieItemCount = iMin2;
                com.ledger.jz.core.db.h.H(new a8.c(17, this));
                accountChartViewModel2.mLiveData.postValue(accountChartViewModel2);
                break;
        }
    }
}
