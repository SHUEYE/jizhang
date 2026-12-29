package com.cxincx.jz.core.util;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8643b;
    public final /* synthetic */ com.cxincx.jz.core.db.a c;

    public a(com.cxincx.jz.core.db.a aVar, int i10, int i11) {
        this.c = aVar;
        this.f8642a = i10;
        this.f8643b = i11;
    }
    public final void run() {
        this.c.n(this.f8642a, this.f8643b);
    }
}
