package com.ledger.jz.chart;

import com.ledger.jz.chart.vm.ChartViewModel;
import com.ledger.jz.detail.search.SearchFilterSelectActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartFragment f1278b;

    public /* synthetic */ h(ChartFragment chartFragment, int i10) {
        this.f1277a = i10;
        this.f1278b = chartFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f1277a) {
            case 0:
                ChartFragment chartFragment = this.f1278b;
                chartFragment.onEventHideTagChanged(null);
                chartFragment.onEventHideShopChanged(null);
                chartFragment.onEventHideMemberChanged(null);
                chartFragment.onEventHideIncomeBigTypeChanged(null);
                break;
            default:
                ChartFragment chartFragment2 = this.f1278b;
                if (!chartFragment2.isActivityFinishing()) {
                    chartFragment2.startActivityForResult(SearchFilterSelectActivity.create(chartFragment2.getActivity(), ((ChartViewModel) chartFragment2.getViewModel()).getBook(), com.ledger.jz.R.string.book, (long[]) null, 0), 0);
                    break;
                }
                break;
        }
    }
}
