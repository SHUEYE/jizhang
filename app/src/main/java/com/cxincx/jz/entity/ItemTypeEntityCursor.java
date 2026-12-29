package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeEntityCursor extends Cursor<ItemTypeEntity> {
    public static final l0 g = ItemTypeEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1879h = ItemTypeEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1880i = ItemTypeEntity_.useCount.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1881j = ItemTypeEntity_.detailType.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1882k = ItemTypeEntity_.isDelete.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1883l = ItemTypeEntity_.order.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1884m = ItemTypeEntity_.bookId.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1885n = ItemTypeEntity_.icon.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1886o = ItemTypeEntity_.tint.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1887p = ItemTypeEntity_.commonlyOrder.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1888q = ItemTypeEntity_.typeId.id;

    public ItemTypeEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ItemTypeEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ItemTypeEntity obj) {
        g.getClass();
        return ((ItemTypeEntity) obj).id;
    }
    public final long put(ItemTypeEntity obj) {
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
        ToOne<TypeEntity> toOne = itemTypeEntity.type;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<TypeEntity> cursorD = getRelationTargetCursor(TypeEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        String str = itemTypeEntity.name;
        int i10 = str != null ? f1879h : 0;
        String str2 = itemTypeEntity.icon;
        Cursor.collect313311(this.cursor, 0L, 1, i10, str, str2 != null ? f1885n : 0, str2, 0, null, 0, null, f1880i, itemTypeEntity.useCount, f1883l, itemTypeEntity.order, f1884m, itemTypeEntity.bookId, f1881j, itemTypeEntity.detailType, f1886o, itemTypeEntity.tint, f1882k, itemTypeEntity.isDelete ? 1 : 0, 0, 0.0f, 0, 0.0d);
        long jCollect313311 = Cursor.collect313311(this.cursor, itemTypeEntity.id, 2, 0, null, 0, null, 0, null, 0, null, f1887p, itemTypeEntity.commonlyOrder, f1888q, itemTypeEntity.type.getTargetId(), 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        itemTypeEntity.id = jCollect313311;
        itemTypeEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
