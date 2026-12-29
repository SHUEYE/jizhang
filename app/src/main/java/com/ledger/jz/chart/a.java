package com.ledger.jz.chart;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartActionDialog f1268b;

    public /* synthetic */ a(ChartActionDialog chartActionDialog, int i10) {
        this.f1267a = i10;
        this.f1268b = chartActionDialog;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.chart.ChartActionDialog.b(com.ledger.jz.chart.ChartActionDialog):com.ledger.jz.chart.b */
    public final void onClick(View view) {
        switch (this.f1267a) {
            case 0:
                ChartActionDialog chartActionDialog = this.f1268b;
                chartActionDialog.mCallback.d(1);
                chartActionDialog.dismiss();
                break;
            case 1:
                ChartActionDialog chartActionDialog2 = this.f1268b;
                chartActionDialog2.mCallback.d(2);
                chartActionDialog2.dismiss();
                break;
            case 2:
                ChartActionDialog chartActionDialog3 = this.f1268b;
                chartActionDialog3.mCallback.d(chartActionDialog3.mType);
                chartActionDialog3.dismiss();
                break;
            case 3:
                ChartActionDialog chartActionDialog4 = this.f1268b;
                chartActionDialog4.mCallback.a();
                chartActionDialog4.dismiss();
                break;
            default:
                this.f1268b.dismiss();
                break;
        }
    }
}
