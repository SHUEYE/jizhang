package com.cxincx.jz.setting.cycle;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c4.a f2162b;

    public /* synthetic */ b(c4.a aVar, int i10) {
        this.f2161a = i10;
        this.f2162b = aVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2161a) {
            case 0:
                CycleActivity cycleActivity = (CycleActivity) this.f2162b.c;
                if (i10 == 0) {
                    cycleActivity.startCreateInstallment(false);
                } else if (i10 == 1) {
                    cycleActivity.startCreateInstallment(true);
                }
                break;
            default:
                CycleActivity cycleActivity2 = (CycleActivity) this.f2162b.c;
                if (i10 == 1) {
                    cycleActivity2.startCreateInstallment(false);
                } else if (i10 == 2) {
                    cycleActivity2.startCreateInstallment(true);
                } else if (i10 != 3) {
                    cycleActivity2.startCreateCycle();
                } else {
                    cycleActivity2.startFamilyCycle();
                }
                break;
        }
    }
}
