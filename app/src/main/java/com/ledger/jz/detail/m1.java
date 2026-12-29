package com.ledger.jz.detail;

import com.ledger.jz.detail.vm.DetailSplitViewModel;
import com.ledger.jz.entity.ItemTypeEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 extends com.ledger.jz.detail.widget.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.detail.vm.k f1396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1397b;
    public final /* synthetic */ n1 c;

    public m1(n1 n1Var, com.ledger.jz.detail.vm.k kVar, int i10) {
        this.c = n1Var;
        this.f1396a = kVar;
        this.f1397b = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(String str) {
        ItemTypeEntity itemTypeEntityT;
        com.ledger.jz.detail.vm.k kVar = this.f1396a;
        kVar.d = str;
        boolean z4 = kVar.f1603e;
        DetailSplitActivity.ViewHolder viewHolder = this.c.f1400a;
        if (!z4 && (itemTypeEntityT = com.ledger.jz.core.db.q.t(str, ((DetailSplitViewModel) this.c._outer().getViewModel()).getDetailEntity().detailType, ((DetailSplitViewModel) this.c._outer().getViewModel()).getDetailEntity().accountBook.getTargetId(), ((DetailSplitViewModel) this.c._outer().getViewModel()).getDetailEntity().time)) != null) {
            kVar.c = itemTypeEntityT;
        }
        this.c._outer().mAdapter.notifyItemChanged(this.f1397b);
    }
}
