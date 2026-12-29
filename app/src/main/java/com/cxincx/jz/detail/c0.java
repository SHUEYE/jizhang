package com.cxincx.jz.detail;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailLinkActivity f1335b;

    public /* synthetic */ c0(DetailLinkActivity detailLinkActivity, int i10) {
        this.f1334a = i10;
        this.f1335b = detailLinkActivity;
    }
    public final void onClick(View view) {
        switch (this.f1334a) {
            case 0:
                this.f1335b.mBatchUiHelper.d(null);
                break;
            case 1:
                this.f1335b.linkOff();
                break;
            case 2:
                this.f1335b.copyAll();
                break;
            case 3:
                this.f1335b.showRenameDialog();
                break;
            default:
                this.f1335b.showRenameDialog();
                break;
        }
    }
}
