package com.cxincx.jz.setting;

import com.cxincx.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ q d;

    public p(q qVar) {
        this.d = qVar;
    }
    public final Object d(Object[] objArr) {
        ConfigEntity.DataConfig dataConfig = this.d.f2305a.f2235b.mDataConfig;
        return Double.valueOf(com.cxincx.jz.core.db.q.o(dataConfig.a3, dataConfig.getBook()));
    }
    public final void m(Object obj) {
        e eVar = this.d.f2305a;
        eVar.f2235b.mBinding.tvRightValue.setText(com.cxincx.jz.utils.b.g(((Double) obj).doubleValue()));
        eVar.f2235b.updateStyle();
    }
}
