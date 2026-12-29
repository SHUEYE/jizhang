package com.ledger.jz.detail;

import com.ledger.jz.detail.vm.DetailSplitViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 implements l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f1388a;

    public k1(l1 l1Var) {
        this.f1388a = l1Var;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z4, boolean z7) {
        DetailSplitActivity.ViewHolder viewHolder = this.f1388a.f1392a;
        ((DetailSplitViewModel) this.f1388a._outer().getViewModel()).autoUpdateAmount();
        this.f1388a._outer().mAdapter.notifyDataSetChanged();
    }
}
