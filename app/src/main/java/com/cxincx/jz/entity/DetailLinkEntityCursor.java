package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailLinkEntityCursor extends Cursor<DetailLinkEntity> {
    public static final d0 g = DetailLinkEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1861h = DetailLinkEntity_.name.id;

    public DetailLinkEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, DetailLinkEntity_.__INSTANCE, boxStore);
    }
    public final long getId(DetailLinkEntity obj) {
        g.getClass();
        return ((DetailLinkEntity) obj).id;
    }
    public final long put(DetailLinkEntity obj) {
        DetailLinkEntity detailLinkEntity = (DetailLinkEntity) obj;
        String str = detailLinkEntity.name;
        long jCollect313311 = Cursor.collect313311(this.cursor, detailLinkEntity.id, 3, str != null ? f1861h : 0, str, 0, null, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        detailLinkEntity.id = jCollect313311;
        detailLinkEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(detailLinkEntity.list, DetailEntity.class);
        return jCollect313311;
    }
}
