package com.cxincx.jz.chart;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements com.cxincx.base.widget.e, com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChartListActivity f1286a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.chart.ChartListActivity.initView(com.cxincx.jz.chart.vm.ChartListViewModel):void, com.cxincx.jz.chart.ChartListActivity.updateListView(java.util.List<i3.a>):void] */
    public /* synthetic */ m(ChartListActivity chartListActivity) {
        this.f1286a = chartListActivity;
    }
    public void a(boolean z4) {
        LottieAnimationView lottieAnimationView;
        if (!z4 || (lottieAnimationView = this.f1286a.mBinding.emptyView.f2425b) == null) {
            return;
        }
        lottieAnimationView.setProgress(0.0f);
    }
    public void k(View view, int i10, Object obj, int i11) {
        i3.a aVar = (i3.a) obj;
        if (aVar == null) {
            return;
        }
        this.f1286a.clickItem(aVar);
    }
}
