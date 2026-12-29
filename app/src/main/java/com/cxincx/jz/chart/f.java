package com.cxincx.jz.chart;

import com.cxincx.jz.chart.vm.ChartViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.google.android.material.tabs.TabLayout.OnTabSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartViewModel f1274b;
    public final /* synthetic */ ChartFragment c;

    public /* synthetic */ f(ChartFragment chartFragment, ChartViewModel chartViewModel, int i10) {
        this.f1273a = i10;
        this.c = chartFragment;
        this.f1274b = chartViewModel;
    }

    @Override
    public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab tab) {
        a(tab);
    }

    @Override
    public void onTabUnselected(com.google.android.material.tabs.TabLayout.Tab tab) {
    }

    @Override
    public void onTabReselected(com.google.android.material.tabs.TabLayout.Tab tab) {
    }
    public final void a(com.google.android.material.tabs.TabLayout.Tab gVar) {
        switch (this.f1273a) {
            case 0:
                ChartFragment chartFragment = this.c;
                if (!chartFragment.mSpeedingBinding.speedingLoading.isShown()) {
                    chartFragment.mSpeedingBinding.speedingLoading.show();
                    int i10 = gVar.getPosition();
                    ChartViewModel chartViewModel = this.f1274b;
                    chartViewModel.setSpeedingTypePosition(i10);
                    chartViewModel.loadSpeedingPieChartAsync();
                    break;
                }
                break;
            default:
                ChartFragment chartFragment2 = this.c;
                if (!chartFragment2.mIncomeBinding.incomeLoading.isShown()) {
                    chartFragment2.mIncomeBinding.incomeLoading.show();
                    int i11 = gVar.getPosition();
                    ChartViewModel chartViewModel2 = this.f1274b;
                    chartViewModel2.setIncomeTypePosition(i11);
                    chartViewModel2.loadIncomePieChartAsync();
                    break;
                }
                break;
        }
    }
}
