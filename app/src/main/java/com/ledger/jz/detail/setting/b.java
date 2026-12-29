package com.ledger.jz.detail.setting;

import com.ledger.jz.core.db.h;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.entity.CommonRemarkEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.ledger.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCommonRemarkManageActivity f1515a;

    public b(DetailCommonRemarkManageActivity detailCommonRemarkManageActivity) {
        this.f1515a = detailCommonRemarkManageActivity;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        return this.f1515a.mAdapter;
    }
    public final void d(List list) {
        h.n(CommonRemarkEntity.class).k(list);
    }
}
