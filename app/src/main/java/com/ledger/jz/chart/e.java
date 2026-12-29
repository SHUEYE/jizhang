package com.ledger.jz.chart;

import android.content.Context;
import android.view.View;
import com.ledger.jz.chart.vm.ChartViewModel;
import com.ledger.jz.widget.datepicker.DetailDatePickerDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartViewModel f1272b;
    public final /* synthetic */ ChartFragment c;

    public /* synthetic */ e(ChartFragment chartFragment, ChartViewModel chartViewModel, int i10) {
        this.f1271a = i10;
        this.c = chartFragment;
        this.f1272b = chartViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1271a) {
            case 0:
                Context context = this.c.getContext();
                ChartViewModel chartViewModel = this.f1272b;
                DetailDatePickerDialog.show(context, chartViewModel.getDateType(), chartViewModel.getStartDate(), chartViewModel.getEndDate());
                break;
            case 1:
                ChartViewModel chartViewModel2 = this.f1272b;
                chartViewModel2.updateDate(-1);
                String title = chartViewModel2.getTitle();
                ChartFragment chartFragment = this.c;
                chartFragment.updateTitle(title);
                chartFragment.showContentLoading();
                break;
            case 2:
                ChartViewModel chartViewModel3 = this.f1272b;
                chartViewModel3.updateDate(1);
                String title2 = chartViewModel3.getTitle();
                ChartFragment chartFragment2 = this.c;
                chartFragment2.updateTitle(title2);
                chartFragment2.showContentLoading();
                break;
            default:
                boolean zCanFreeUseSummary = this.f1272b.canFreeUseSummary();
                ChartFragment chartFragment3 = this.c;
                if (!zCanFreeUseSummary) {
                    o1.a.w(chartFragment3.getXxActivity(), 46, new g(0, this), null, true);
                } else {
                    chartFragment3.showSummaryDialog();
                }
                break;
        }
    }
}
