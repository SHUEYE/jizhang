package com.ledger.jz.detail;

import com.ledger.jz.detail.vm.DetailRefundViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ double f1681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f1682b;
    public final /* synthetic */ x0 c;

    public y0(x0 x0Var, double d, double d7) {
        this.c = x0Var;
        this.f1681a = d;
        this.f1682b = d7;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        DetailRefundActivity detailRefundActivity = this.c.f1677b;
        detailRefundActivity.save((DetailRefundViewModel) detailRefundActivity.getViewModel(), this.f1681a, this.f1682b);
    }
}
