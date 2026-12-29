package com.cxincx.jz.detail.widget;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailRemarkDialog f1673b;

    public /* synthetic */ t(DetailRemarkDialog detailRemarkDialog, int i10) {
        this.f1672a = i10;
        this.f1673b = detailRemarkDialog;
    }
    public final void onClick(View view) {
        switch (this.f1672a) {
            case 0:
                this.f1673b.dismiss();
                break;
            default:
                this.f1673b.dismiss();
                break;
        }
    }
}
