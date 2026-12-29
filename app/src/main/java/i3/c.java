package i3;

import com.ledger.jz.chart.vm.ChartViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartViewModel f6488b;

    public /* synthetic */ c(ChartViewModel chartViewModel, int i10) {
        this.f6487a = i10;
        this.f6488b = chartViewModel;
    }
    public final void run() {
        switch (this.f6487a) {
            case 0:
                ChartViewModel chartViewModel = this.f6488b;
                chartViewModel.loadChartSummary();
                chartViewModel.loadSpeedingPieChart();
                chartViewModel.loadIncomePieChart();
                chartViewModel.loadBalanceBarChart();
                chartViewModel.loadBalanceEveryMonth(chartViewModel.loadEveryMonth(0), chartViewModel.loadEveryMonth(1));
                break;
            case 1:
                this.f6488b.loadChartSummary();
                break;
            case 2:
                this.f6488b.loadSpeedingPieChart();
                break;
            default:
                this.f6488b.loadIncomePieChart();
                break;
        }
    }
}
