package com.ledger.jz.setting.auto.billparser;

import com.ledger.jz.core.db.m;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntity;
import io.objectbox.relation.ToOne;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f31b;

    public /* synthetic */ b(int i10, long j3) {
        this.f30a = i10;
        this.f31b = j3;
    }
    public final void run() {
        switch (this.f30a) {
            case 0:
                DetailEntity detailEntity = (DetailEntity) com.ledger.jz.core.db.h.n(DetailEntity.class).d(this.f31b);
                if (detailEntity != null) {
                    j7.c.a("[auto]delete replace id:" + detailEntity.id);
                    ToOne<DetailLinkEntity> toOne = detailEntity.link;
                    if (toOne == null || toOne.getTarget() == null || !detailEntity.link.getTarget().c()) {
                        m.g(detailEntity, false);
                    } else {
                        Iterator<DetailEntity> it = detailEntity.link.getTarget().list.iterator();
                        while (it.hasNext()) {
                            m.g(it.next(), false);
                        }
                    }
                    m.h();
                }
                break;
            default:
                long j3 = this.f31b;
                com.ledger.jz.core.db.h.E(j3);
                com.ledger.jz.core.db.h.D(j3, false);
                com.ledger.jz.core.db.h.A(j3, false);
                com.ledger.jz.core.db.h.G(j3, false);
                com.ledger.jz.core.db.h.y(j3, false);
                break;
        }
    }
}
