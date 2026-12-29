package com.ledger.jz.setting;

import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends com.ledger.jz.core.db.a {
    public final /* synthetic */ m d;

    public l(m mVar) {
        this.d = mVar;
    }
    public final Object d(Object[] objArr) {
        ConfigEntity.DataConfig dataConfig = this.d.f2297a.f2235b.mDataConfig;
        return Double.valueOf(com.ledger.jz.core.db.q.o(dataConfig.f1789a1, dataConfig.getBook()));
    }
    public final void m(Object obj) {
        String strG = com.ledger.jz.utils.b.g(((Double) obj).doubleValue());
        e eVar = this.d.f2297a;
        eVar.f2235b.mBinding.tvLeftValue.setText(strG);
        eVar.f2235b.updateStyle();
    }
}
