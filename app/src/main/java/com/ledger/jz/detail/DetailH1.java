package com.ledger.jz.detail;

import com.ledger.jz.entity.ItemTypeEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailH1 implements com.ledger.jz.detail.selector.base.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.detail.vm.k f1371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1372b;
    public final /* synthetic */ i1 c;

    public DetailH1(i1 i1Var, com.ledger.jz.detail.vm.k kVar, int i10) {
        this.c = i1Var;
        this.f1371a = kVar;
        this.f1372b = i10;
    }
    public final void j(long j3, Object obj) {
        com.ledger.jz.detail.vm.k kVar = this.f1371a;
        kVar.f1603e = true;
        kVar.c = (ItemTypeEntity) obj;
        this.c._outer().mAdapter.notifyItemChanged(this.f1372b);
    }
}
