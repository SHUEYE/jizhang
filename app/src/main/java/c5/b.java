package c5;

import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.LocationEntity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashSet f337b;

    public /* synthetic */ b(HashSet hashSet, int i10) {
        this.f336a = i10;
        this.f337b = hashSet;
    }
    public final void run() {
        switch (this.f336a) {
            case 0:
                HashSet<DetailEntity> hashSet = this.f337b;
                for (DetailEntity detailEntity : hashSet) {
                    if (DetailEntity.y(detailEntity.detailType) && detailEntity.refundAmount > 0.0d) {
                        List listA = q.A(detailEntity.id, true);
                        if (k0.a.C(listA)) {
                            h.n(DetailEntity.class).q(listA);
                        }
                    }
                    if (detailEntity.location.getTarget() != null) {
                        h.n(LocationEntity.class).p(detailEntity.location.getTarget());
                    }
                }
                h.n(DetailEntity.class).q(hashSet);
                break;
            default:
                HashSet<DetailEntity> hashSet2 = this.f337b;
                for (DetailEntity detailEntity2 : hashSet2) {
                    detailEntity2.isDelete = false;
                    if (DetailEntity.y(detailEntity2.detailType) && detailEntity2.refundAmount > 0.0d) {
                        List listA2 = q.A(detailEntity2.id, true);
                        if (k0.a.C(listA2)) {
                            Iterator it = listA2.iterator();
                            while (it.hasNext()) {
                                ((DetailEntity) it.next()).isDelete = false;
                            }
                            h.n(DetailEntity.class).k(listA2);
                        }
                    }
                }
                h.n(DetailEntity.class).k(hashSet2);
                break;
        }
    }
}
