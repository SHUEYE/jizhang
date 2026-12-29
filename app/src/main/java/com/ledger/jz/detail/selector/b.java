package com.ledger.jz.detail.selector;

import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.entity.AccountEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.ledger.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountSelectDialog f1479a;

    public b(AccountSelectDialog accountSelectDialog) {
        this.f1479a = accountSelectDialog;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        return this.f1479a.mItemAdapter;
    }
    public final void d(List list) {
        com.ledger.jz.core.db.h.n(AccountEntity.class).k(list);
        da.e.b().e(new z2.e());
    }
}
