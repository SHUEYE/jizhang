package com.ledger.jz.setting;

import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailActionConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailActionConfig.Item f2395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2396b;
    public final /* synthetic */ x c;

    public w(x xVar, DetailActionConfig.Item item, int i10) {
        this.c = xVar;
        this.f2395a = item;
        this.f2396b = i10;
    }
    public final void run() {
        this.f2395a.hide = true;
        this.c.f2399a.mAdapter.notifyItemChanged(this.f2396b);
        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(com.ledger.jz.core.state.d.s());
    }
}
