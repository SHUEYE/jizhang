package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToMany;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class DetailLinkEntity {
    transient BoxStore __boxStore;
    public long id;
    public ToMany<DetailEntity> list = new ToMany<>(this, DetailLinkEntity_.list);
    public String name;

    public final double a() {
        double d;
        double d7 = 0.0d;
        if ("退款关联".equals(this.name)) {
            d = 0.0d;
            for (DetailEntity detailEntity : this.list) {
                if (!detailEntity.isDelete) {
                    double d10 = detailEntity.refundAmount;
                    d = d10 > 0.0d ? d + d10 : d + detailEntity.amount;
                }
            }
        } else {
            for (DetailEntity detailEntity2 : this.list) {
                if (!detailEntity2.isDelete) {
                    d7 += detailEntity2.amount;
                }
            }
            d = d7;
        }
        return com.cxincx.jz.core.util.d.A(d);
    }

    public final int b() {
        int i10 = 0;
        if (k0.a.C(this.list)) {
            Iterator<DetailEntity> it = this.list.iterator();
            while (it.hasNext()) {
                if (!it.next().isDelete) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public final boolean c() {
        return b() >= 2;
    }
}
