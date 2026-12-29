package com.ledger.jz.setting.export;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.book.d f2257b;

    public /* synthetic */ l(com.ledger.jz.book.d dVar, int i10) {
        this.f2256a = i10;
        this.f2257b = dVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2256a) {
            case 0:
                ((k) this.f2257b.f1250e).f2255b.performBackPressed();
                break;
            default:
                ((k) this.f2257b.f1250e).f2255b.performBackPressed();
                break;
        }
    }
}
