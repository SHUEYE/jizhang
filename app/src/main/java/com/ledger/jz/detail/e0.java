package com.ledger.jz.detail;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailListActivity f1351b;

    public /* synthetic */ e0(DetailListActivity detailListActivity, int i10) {
        this.f1350a = i10;
        this.f1351b = detailListActivity;
    }
    public final void onClick(View view) {
        switch (this.f1350a) {
            case 0:
                this.f1351b.startChart(1);
                break;
            case 1:
                this.f1351b.startChart(0);
                break;
            case 2:
                this.f1351b.startChart(2);
                break;
            case 3:
                this.f1351b.onClickTimePicker();
                break;
            default:
                DetailCreateStarter.startToCreateNew(this.f1351b.getActivity());
                break;
        }
    }
}
