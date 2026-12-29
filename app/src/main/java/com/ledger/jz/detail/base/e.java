package com.ledger.jz.detail.base;

import com.ledger.jz.entity.DetailEntity;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseDetailListViewModel f1322a;

    public e(BaseDetailListViewModel baseDetailListViewModel) {
        this.f1322a = baseDetailListViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public final int compare(Object obj, Object obj2) {
        int iCompare;
        int iCompare2;
        DetailEntity detailEntity = (DetailEntity) obj;
        DetailEntity detailEntity2 = (DetailEntity) obj2;
        int i10 = this.f1322a.mSortType;
        if (i10 == 2) {
            double d = detailEntity.memberSumAmount;
            if (d != -1.0d) {
                double d7 = detailEntity2.memberSumAmount;
                if (d7 != -1.0d) {
                    iCompare2 = Double.compare(d7, d);
                } else {
                    iCompare2 = Double.compare(detailEntity2.amount - detailEntity2.refundAmount, detailEntity.amount - detailEntity.refundAmount);
                }
            } else {
                iCompare2 = Double.compare(detailEntity2.amount - detailEntity2.refundAmount, detailEntity.amount - detailEntity.refundAmount);
            }
            return (iCompare2 == 0 && (iCompare2 = Long.compare(detailEntity2.time.getTime(), detailEntity.time.getTime())) == 0) ? Long.compare(detailEntity2.id, detailEntity.id) : iCompare2;
        }
        if (i10 != 3) {
            if (i10 == 1) {
                return detailEntity.time.getTime() == detailEntity2.time.getTime() ? Long.compare(detailEntity.id, detailEntity2.id) : Long.compare(detailEntity.time.getTime(), detailEntity2.time.getTime());
            }
            return detailEntity.time.getTime() == detailEntity2.time.getTime() ? Long.compare(detailEntity2.id, detailEntity.id) : Long.compare(detailEntity2.time.getTime(), detailEntity.time.getTime());
        }
        double d10 = detailEntity.memberSumAmount;
        if (d10 != -1.0d) {
            double d11 = detailEntity2.memberSumAmount;
            if (d11 != -1.0d) {
                iCompare = Double.compare(d10, d11);
            } else {
                iCompare = Double.compare(detailEntity.amount - detailEntity.refundAmount, detailEntity2.amount - detailEntity2.refundAmount);
            }
        } else {
            iCompare = Double.compare(detailEntity.amount - detailEntity.refundAmount, detailEntity2.amount - detailEntity2.refundAmount);
        }
        return (iCompare == 0 && (iCompare = Long.compare(detailEntity2.time.getTime(), detailEntity.time.getTime())) == 0) ? Long.compare(detailEntity2.id, detailEntity.id) : iCompare;
    }
}
