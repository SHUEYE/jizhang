package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoShopMapEntityCursor extends Cursor<AutoShopMapEntity> {
    public static final l g = AutoShopMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1742h = AutoShopMapEntity_.text.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1743i = AutoShopMapEntity_.shopId.id;

    public AutoShopMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoShopMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AutoShopMapEntity obj) {
        g.getClass();
        return ((AutoShopMapEntity) obj).id;
    }
    public final long put(AutoShopMapEntity obj) {
        AutoShopMapEntity autoShopMapEntity = (AutoShopMapEntity) obj;
        ToOne<ShopEntity> toOne = autoShopMapEntity.shop;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<ShopEntity> cursorD = getRelationTargetCursor(ShopEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        String str = autoShopMapEntity.text;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoShopMapEntity.id, 3, str != null ? f1742h : 0, str, 0, null, 0, null, 0, null, f1743i, autoShopMapEntity.shop.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoShopMapEntity.id = jCollect313311;
        autoShopMapEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
