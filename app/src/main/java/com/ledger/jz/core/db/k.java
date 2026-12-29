package com.ledger.jz.core.db;

import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.widget.appwidget.AppWidget;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CycleEntity f317b;

    public /* synthetic */ k(CycleEntity cycleEntity, int i10) {
        this.f316a = i10;
        this.f317b = cycleEntity;
    }
    public final void run() {
        switch (this.f316a) {
            case 0:
                QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
                queryBuilderL.equal(DetailEntity_.from, 3L);
                queryBuilderL.equal(DetailEntity_.cycleId, this.f317b.id);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                queryD.close();
                if (k0.a.C(listR)) {
                    h.I(new b(listR, 1));
                    da.e.b().e(new k3.g());
                    AppWidget.b();
                }
                break;
            case 1:
                QueryBuilder queryBuilderL2 = h.n(DetailEntity.class).l();
                queryBuilderL2.equal(DetailEntity_.from, 3L);
                queryBuilderL2.equal(DetailEntity_.cycleId, this.f317b.id);
                Query queryD2 = queryBuilderL2.build();
                List listR2 = queryD2.find();
                queryD2.close();
                if (k0.a.C(listR2)) {
                    Iterator it = listR2.iterator();
                    while (it.hasNext()) {
                        ((DetailEntity) it.next()).installment = 0;
                    }
                    h.n(DetailEntity.class).k(listR2);
                }
                da.e.b().e(new k3.g());
                AppWidget.b();
                break;
            case 2:
                CycleEntity cycleEntity = this.f317b;
                o1.a.t();
                try {
                    com.ledger.jz.setting.cycle.m.k(cycleEntity, false, true);
                } catch (Exception e2) {
                    d3.b.f(e2);
                }
                o1.a.c = false;
                break;
            default:
                o1.a.t();
                try {
                    com.ledger.jz.setting.cycle.m.k(this.f317b, true, true);
                } catch (Exception e5) {
                    d3.b.f(e5);
                }
                o1.a.c = false;
                break;
        }
    }
}
