package com.cxincx.jz.detail;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 implements l5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.cxincx.jz.detail.vm.k f1382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1383b;
    public final /* synthetic */ l1 c;

    public j1(l1 l1Var, com.cxincx.jz.detail.vm.k kVar, int i10) {
        this.c = l1Var;
        this.f1382a = kVar;
        this.f1383b = i10;
    }
    public final void c(String str) {
        this.f1382a.f1601a = str;
        this.c._outer().mAdapter.notifyItemChanged(this.f1383b);
    }
}
