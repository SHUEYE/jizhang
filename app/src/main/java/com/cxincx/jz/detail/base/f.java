package com.cxincx.jz.detail.base;

import android.content.DialogInterface;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashSet f1324b;
    public final /* synthetic */ l c;

    public /* synthetic */ f(l lVar, HashSet hashSet, int i10) {
        this.f1323a = i10;
        this.c = lVar;
        this.f1324b = hashSet;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1323a) {
            case 0:
                l lVar = this.c;
                lVar.c.check(lVar.f1330a, this.f1324b, i10 == 0, new c(1, this));
                break;
            case 1:
                l lVar2 = this.c;
                lVar2.c.link(lVar2.f1330a, this.f1324b, new c(2, this));
                break;
            default:
                l lVar3 = this.c;
                lVar3.c.delete(lVar3.f1330a, this.f1324b);
                break;
        }
    }
}
