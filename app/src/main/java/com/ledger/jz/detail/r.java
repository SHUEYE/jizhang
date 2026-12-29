package com.ledger.jz.detail;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1416b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ DetailCreateActivity d;

    public r(DetailCreateActivity detailCreateActivity, boolean z4, boolean z7, boolean z10) {
        this.d = detailCreateActivity;
        this.f1415a = z4;
        this.f1416b = z7;
        this.c = z10;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.d.doSave(this.f1415a, this.f1416b, this.c);
    }
}
