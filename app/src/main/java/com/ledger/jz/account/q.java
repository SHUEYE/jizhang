package com.ledger.jz.account;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements DialogInterface.OnMultiChoiceClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f1183a;

    public q(boolean[] zArr) {
        this.f1183a = zArr;
    }
    public final void onClick(DialogInterface dialogInterface, int i10, boolean z4) {
        this.f1183a[0] = z4;
    }
}
