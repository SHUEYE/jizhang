package com.cxincx.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ o0 d;

    public n0(o0 o0Var) {
        this.d = o0Var;
    }
    public final Object d(Object[] objArr) {
        return Double.valueOf(com.cxincx.jz.core.db.q.n(this.d.f2304a.f2299b.mDataConfig.f1791h1));
    }
    public final void m(Object obj) {
        String strE = com.cxincx.jz.utils.b.e(((Double) obj).doubleValue());
        int iIndexOf = strE.indexOf(".");
        o0 o0Var = this.d;
        if (iIndexOf != -1) {
            o0Var.f2304a.f2299b.mBinding.tvMonthBalance1.setText(strE.substring(0, strE.indexOf(".")));
            o0Var.f2304a.f2299b.mBinding.tvMonthBalance2.setText(strE.substring(strE.indexOf(".")));
        } else {
            o0Var.f2304a.f2299b.mBinding.tvMonthBalance1.setText(strE);
            o0Var.f2304a.f2299b.mBinding.tvMonthBalance2.setText("");
        }
    }
}
