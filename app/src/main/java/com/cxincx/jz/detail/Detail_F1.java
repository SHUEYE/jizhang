package com.cxincx.jz.detail;

import com.cxincx.jz.entity.AccountEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class Detail_F1 implements com.cxincx.jz.detail.selector.base.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.cxincx.jz.detail.vm.k f1359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1360b;
    public final /* synthetic */ g1 c;

    public Detail_F1(g1 g1Var, com.cxincx.jz.detail.vm.k kVar, int i10) {
        this.c = g1Var;
        this.f1359a = kVar;
        this.f1360b = i10;
    }
    public final void j(long j3, Object obj) {
        this.f1359a.f1602b = (AccountEntity) obj;
        this.c._outer().mAdapter.notifyItemChanged(this.f1360b);
    }
}
