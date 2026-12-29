package com.ledger.jz.setting;

import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends com.ledger.jz.core.db.a {
    public final /* synthetic */ o d;

    public n(o oVar) {
        this.d = oVar;
    }
    public final Object d(Object[] objArr) {
        ConfigEntity.DataConfig dataConfig = this.d.f2303a.f2235b.mDataConfig;
        return Double.valueOf(com.ledger.jz.core.db.q.o(dataConfig.f1790a2, dataConfig.getBook()));
    }
    public final void m(Object obj) {
        e eVar = this.d.f2303a;
        eVar.f2235b.mBinding.tvCenterValue.setText(com.ledger.jz.utils.b.g(((Double) obj).doubleValue()));
        eVar.f2235b.updateStyle();
    }
}
