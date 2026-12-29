package com.cxincx.jz.setting.currency;

import com.cxincx.jz.chart.g;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f2153b;

    public /* synthetic */ b(g gVar, int i10) {
        this.f2152a = i10;
        this.f2153b = gVar;
    }
    public final void run() {
        switch (this.f2152a) {
            case 0:
                g gVar = this.f2153b;
                ((d) gVar.f1276b).i(Boolean.TRUE);
                break;
            default:
                g gVar2 = this.f2153b;
                ((d) gVar2.f1276b).i(Boolean.FALSE);
                break;
        }
    }
}
