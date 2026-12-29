package com.cxincx.jz.detail;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ double f1686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f1687b;

    public z0(g gVar, double d) {
        this.f1687b = gVar;
        this.f1686a = d;
    }
    public final void run() {
        ((DetailRefundListActivity) this.f1687b.f1363b).add(this.f1686a);
    }
}
