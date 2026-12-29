package com.cxincx.jz.core.db;

import com.cxincx.jz.entity.DetailEntity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f306b;

    public /* synthetic */ b(List list, int i10) {
        this.f305a = i10;
        this.f306b = list;
    }
    public final void run() {
        switch (this.f305a) {
            case 0:
                for (Object _o : this.f306b) {
                    DetailEntity detailEntity = (DetailEntity) _o;
                    detailEntity.accountAmount2 = 0.0d;
                    detailEntity.accountAmount = 0.0d;
                    detailEntity.A();
                }
                break;
            case 1:
                for (Object _o2 : this.f306b) {
                    DetailEntity detailEntity2 = (DetailEntity) _o2;
                    detailEntity2.installment = 0;
                    m.g(detailEntity2, false);
                }
                break;
            case 2:
                h.I(new a8.c(21, this));
                break;
            case 3:
                Iterator it = this.f306b.iterator();
                while (it.hasNext()) {
                    ((com.cxincx.jz.account.vm.j) it.next()).b();
                }
                break;
            case 4:
                break;
            default:
                Iterator it2 = this.f306b.iterator();
                while (it2.hasNext()) {
                    m.g((DetailEntity) it2.next(), false);
                }
                break;
        }
    }
}
