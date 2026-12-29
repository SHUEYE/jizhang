package com.ledger.jz.detail.vm;

import com.ledger.jz.entity.DetailEntity;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarViewModel f1574a;

    public b(DetailCalendarViewModel detailCalendarViewModel) {
        this.f1574a = detailCalendarViewModel;
    }
    public final int compare(Object obj, Object obj2) {
        DetailEntity detailEntity = (DetailEntity) obj;
        DetailEntity detailEntity2 = (DetailEntity) obj2;
        if (!this.f1574a.isSortByAmount()) {
            return detailEntity2.time.getTime() == detailEntity.time.getTime() ? Long.compare(detailEntity2.id, detailEntity.id) : Long.compare(detailEntity2.time.getTime(), detailEntity.time.getTime());
        }
        int iCompare = Double.compare(detailEntity2.amount - detailEntity2.refundAmount, detailEntity.amount - detailEntity.refundAmount);
        return (iCompare == 0 && (iCompare = Long.compare(detailEntity2.time.getTime(), detailEntity.time.getTime())) == 0) ? Long.compare(detailEntity2.id, detailEntity.id) : iCompare;
    }
}
