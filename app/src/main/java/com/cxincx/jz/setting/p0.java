package com.cxincx.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ q0 d;

    public p0(q0 q0Var) {
        this.d = q0Var;
    }
    public final Object d(Object[] objArr) {
        return Double.valueOf(com.cxincx.jz.core.db.q.n(this.d.f2306a.f2299b.mDataConfig.h2));
    }
    public final void m(Object obj) {
        this.d.f2306a.f2299b.mBinding.tvMonthIncome.setText(com.cxincx.jz.utils.b.e(((Double) obj).doubleValue()));
    }
}
