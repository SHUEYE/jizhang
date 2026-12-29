package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ShopEntityCursor extends Cursor<ShopEntity> {
    public static final s0 g = ShopEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1908h = ShopEntity_.bookId.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1909i = ShopEntity_.name.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1910j = ShopEntity_.isDelete.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1911k = ShopEntity_.order.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1912l = ShopEntity_.icon.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1913m = ShopEntity_.groupId.id;

    public ShopEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ShopEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ShopEntity obj) {
        g.getClass();
        return ((ShopEntity) obj).id;
    }
    public final long put(ShopEntity obj) {
        ShopEntity shopEntity = (ShopEntity) obj;
        ToOne<ShopGroupEntity> toOne = shopEntity.group;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<ShopGroupEntity> cursorD = getRelationTargetCursor(ShopGroupEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        String str = shopEntity.name;
        int i10 = str != null ? f1909i : 0;
        String str2 = shopEntity.icon;
        long jCollect313311 = Cursor.collect313311(this.cursor, shopEntity.id, 3, i10, str, str2 != null ? f1912l : 0, str2, 0, null, 0, null, f1908h, shopEntity.bookId, f1911k, shopEntity.order, f1913m, shopEntity.group.getTargetId(), f1910j, shopEntity.isDelete ? 1 : 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        shopEntity.id = jCollect313311;
        shopEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
