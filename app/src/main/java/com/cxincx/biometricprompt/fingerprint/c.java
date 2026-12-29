package com.cxincx.biometricprompt.fingerprint;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2.a f1122b;

    public /* synthetic */ c(a2.a aVar, int i10) {
        this.f1121a = i10;
        this.f1122b = aVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        b bVar;
        switch (this.f1121a) {
            case 0:
                a2.a aVar = this.f1122b;
                if (aVar != null && (bVar = ((a) aVar.f9b).c) != null) {
                    bVar.onCancel();
                    break;
                }
                break;
            default:
                b bVar2 = ((a) this.f1122b.f9b).c;
                if (bVar2 != null) {
                    bVar2.m();
                }
                break;
        }
    }
}
