package com.ledger.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends com.ledger.jz.core.db.a {
    public final /* synthetic */ s0 d;

    public r0(s0 s0Var) {
        this.d = s0Var;
    }
    public final Object d(Object[] objArr) {
        return Double.valueOf(com.ledger.jz.core.db.q.n(this.d.f2332a.f2299b.mDataConfig.f1792h3));
    }
    public final void m(Object obj) {
        this.d.f2332a.f2299b.mBinding.tvMonthSpeeding.setText(com.ledger.jz.utils.b.e(((Double) obj).doubleValue()));
    }
}
