package com.cxincx.jz.setting.base;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DialogInterface.OnMultiChoiceClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f2121b;

    public /* synthetic */ b(boolean[] zArr, int i10) {
        this.f2120a = i10;
        this.f2121b = zArr;
    }
    public final void onClick(DialogInterface dialogInterface, int i10, boolean z4) {
        switch (this.f2120a) {
            case 0:
                this.f2121b[0] = z4;
                break;
            case 1:
                this.f2121b[0] = z4;
                break;
            default:
                this.f2121b[0] = z4;
                break;
        }
    }
}
