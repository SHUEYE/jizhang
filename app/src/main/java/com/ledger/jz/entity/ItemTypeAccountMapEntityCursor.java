package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeAccountMapEntityCursor extends Cursor<ItemTypeAccountMapEntity> {
    public static final Entity_K0 g = ItemTypeAccountMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1878h = ItemTypeAccountMapEntity_.accountId.id;

    public ItemTypeAccountMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ItemTypeAccountMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ItemTypeAccountMapEntity obj) {
        g.getClass();
        return ((ItemTypeAccountMapEntity) obj).id;
    }
    public final long put(ItemTypeAccountMapEntity obj) {
        ItemTypeAccountMapEntity itemTypeAccountMapEntity = (ItemTypeAccountMapEntity) obj;
        ToOne<AccountEntity> toOne = itemTypeAccountMapEntity.account;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<AccountEntity> cursorD = getRelationTargetCursor(AccountEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        long jCollect313311 = Cursor.collect313311(this.cursor, itemTypeAccountMapEntity.id, 3, 0, null, 0, null, 0, null, 0, null, f1878h, itemTypeAccountMapEntity.account.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        itemTypeAccountMapEntity.id = jCollect313311;
        itemTypeAccountMapEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
