package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeShopMapEntityCursor extends Cursor<ItemTypeShopMapEntity> {
    public static final n0 g = ItemTypeShopMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1889h = ItemTypeShopMapEntity_.shopId.id;

    public ItemTypeShopMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ItemTypeShopMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ItemTypeShopMapEntity obj) {
        g.getClass();
        return ((ItemTypeShopMapEntity) obj).id;
    }
    public final long put(ItemTypeShopMapEntity obj) {
        ItemTypeShopMapEntity itemTypeShopMapEntity = (ItemTypeShopMapEntity) obj;
        ToOne<ShopEntity> toOne = itemTypeShopMapEntity.shop;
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
        long jCollect313311 = Cursor.collect313311(this.cursor, itemTypeShopMapEntity.id, 3, 0, null, 0, null, 0, null, 0, null, f1889h, itemTypeShopMapEntity.shop.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        itemTypeShopMapEntity.id = jCollect313311;
        itemTypeShopMapEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
