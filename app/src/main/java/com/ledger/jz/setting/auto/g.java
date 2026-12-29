package com.ledger.jz.setting.auto;

import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.ItemTypeEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.ledger.jz.detail.selector.base.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountBookEntity f2031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2032b;
    public final /* synthetic */ AutoDefaultTypeActivity c;

    public g(int i10, AccountBookEntity accountBookEntity, AutoDefaultTypeActivity autoDefaultTypeActivity) {
        this.c = autoDefaultTypeActivity;
        this.f2031a = accountBookEntity;
        this.f2032b = i10;
    }
    public final void j(long j3, Object obj) {
        AccountBookEntity accountBookEntity = this.f2031a;
        accountBookEntity.defSpeeding.setTarget((ItemTypeEntity) obj);
        AutoDefaultTypeActivity autoDefaultTypeActivity = this.c;
        autoDefaultTypeActivity.save(accountBookEntity);
        autoDefaultTypeActivity.mAdapter.notifyItemChanged(this.f2032b);
    }
}
