package com.ledger.jz.chart;

import android.view.View;
import com.ledger.jz.chart.vm.ChartListViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartListViewModel f1283b;
    public final /* synthetic */ ChartListActivity c;

    public /* synthetic */ k(ChartListActivity chartListActivity, ChartListViewModel chartListViewModel, int i10) {
        this.f1282a = i10;
        this.c = chartListActivity;
        this.f1283b = chartListViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1282a) {
            case 0:
                this.c.showTypePicker(this.f1283b);
                break;
            case 1:
                ChartListViewModel chartListViewModel = this.f1283b;
                chartListViewModel.updateDate(-1);
                ChartListActivity chartListActivity = this.c;
                chartListActivity.mBinding.layoutTime.tvTitle.setText(chartListViewModel.getDate());
                chartListActivity.showContentLoading();
                break;
            default:
                ChartListViewModel chartListViewModel2 = this.f1283b;
                chartListViewModel2.updateDate(1);
                ChartListActivity chartListActivity2 = this.c;
                chartListActivity2.mBinding.layoutTime.tvTitle.setText(chartListViewModel2.getDate());
                chartListActivity2.showContentLoading();
                break;
        }
    }
}
