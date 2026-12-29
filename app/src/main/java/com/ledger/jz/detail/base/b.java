package com.ledger.jz.detail.base;

import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.hjq.toast.Toaster;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.ledger.jz.core.db.a {
    public final /* synthetic */ HashSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f1315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f1316f;
    public final /* synthetic */ Runnable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseBatchEditViewModel f1317h;

    public b(BaseBatchEditViewModel baseBatchEditViewModel, HashSet hashSet, boolean z4, XXBaseActivity xXBaseActivity, Runnable runnable) {
        this.f1317h = baseBatchEditViewModel;
        this.d = hashSet;
        this.f1315e = z4;
        this.f1316f = xXBaseActivity;
        this.g = runnable;
    }
    public final Object d(Object[] objArr) {
        HashSet<DetailEntity> hashSet = this.d;
        for (DetailEntity detailEntity : hashSet) {
            if (detailEntity != null) {
                detailEntity.refundAccountId = this.f1315e ? -100L : 0L;
            }
        }
        com.ledger.jz.core.db.h.n(DetailEntity.class).k(hashSet);
        ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
        int i10 = configEntityS.rc + 1;
        configEntityS.rc = i10;
        if (i10 > s5.a.i()) {
            return null;
        }
        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
        return null;
    }
    public final void m(Object obj) {
        this.f1316f.dismissLoadingDialog();
        Toaster.show(com.ledger.jz.R.string.save_success);
        this.f1317h.onBatchComplete(this.d);
        this.g.run();
    }
}
