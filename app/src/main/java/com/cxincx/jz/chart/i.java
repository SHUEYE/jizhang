package com.cxincx.jz.chart;

import com.cxincx.jz.chart.vm.ChartViewModel;
import com.cxincx.jz.detail.widget.w;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements v2.b, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChartFragment f1279a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.chart.ChartFragment.initView(android.view.View, com.cxincx.jz.chart.vm.ChartViewModel):void, com.cxincx.jz.chart.ChartFragment.showSummaryDialog():void] */
    public /* synthetic */ i(ChartFragment chartFragment) {
        this.f1279a = chartFragment;
    }
    public void c() {
        ChartFragment chartFragment = this.f1279a;
        if (chartFragment.mBinding.layoutTitle.imgLeft.getVisibility() == 0) {
            chartFragment.mBinding.layoutTitle.imgLeft.performClick();
        }
    }
    public void e() {
        ChartFragment chartFragment = this.f1279a;
        if (chartFragment.mBinding.layoutTitle.imgRight.getVisibility() == 0) {
            chartFragment.mBinding.layoutTitle.imgRight.performClick();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void i(Object obj) {
        ((ChartViewModel) this.f1279a.getViewModel()).loadChartSummaryAsync();
    }
}
