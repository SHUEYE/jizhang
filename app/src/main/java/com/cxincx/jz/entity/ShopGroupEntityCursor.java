package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class ShopGroupEntityCursor extends Cursor<ShopGroupEntity> {
    public static final t0 g = ShopGroupEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1914h = ShopGroupEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1915i = ShopGroupEntity_.isDelete.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1916j = ShopGroupEntity_.bookId.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1917k = ShopGroupEntity_.order.id;

    public ShopGroupEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ShopGroupEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ShopGroupEntity obj) {
        g.getClass();
        return ((ShopGroupEntity) obj).id;
    }
    public final long put(ShopGroupEntity obj) {
        ShopGroupEntity shopGroupEntity = (ShopGroupEntity) obj;
        String str = shopGroupEntity.name;
        long jCollect313311 = Cursor.collect313311(this.cursor, shopGroupEntity.id, 3, str != null ? f1914h : 0, str, 0, null, 0, null, 0, null, f1916j, shopGroupEntity.bookId, f1917k, shopGroupEntity.order, f1915i, shopGroupEntity.isDelete ? 1L : 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        shopGroupEntity.id = jCollect313311;
        return jCollect313311;
    }
}
