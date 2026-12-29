package com.ledger.jz.setting.auto;

import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.ItemTypeEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.ledger.jz.detail.selector.base.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountBookEntity f2035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2036b;
    public final /* synthetic */ AutoDefaultTypeActivity c;

    public h(int i10, AccountBookEntity accountBookEntity, AutoDefaultTypeActivity autoDefaultTypeActivity) {
        this.c = autoDefaultTypeActivity;
        this.f2035a = accountBookEntity;
        this.f2036b = i10;
    }
    public final void j(long j3, Object obj) {
        AccountBookEntity accountBookEntity = this.f2035a;
        accountBookEntity.defIncome.setTarget((ItemTypeEntity) obj);
        AutoDefaultTypeActivity autoDefaultTypeActivity = this.c;
        autoDefaultTypeActivity.save(accountBookEntity);
        autoDefaultTypeActivity.mAdapter.notifyItemChanged(this.f2036b);
    }
}
