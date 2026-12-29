package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeMemberMapEntityCursor extends Cursor<ItemTypeMemberMapEntity> {
    public static final m0 g = ItemTypeMemberMapEntity_.__ID_GETTER;

    public ItemTypeMemberMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ItemTypeMemberMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ItemTypeMemberMapEntity obj) {
        g.getClass();
        return ((ItemTypeMemberMapEntity) obj).id;
    }
    public final long put(ItemTypeMemberMapEntity obj) {
        ItemTypeMemberMapEntity itemTypeMemberMapEntity = (ItemTypeMemberMapEntity) obj;
        long jCollect004000 = Cursor.collect004000(this.cursor, itemTypeMemberMapEntity.id, 3, 0, 0L, 0, 0L, 0, 0L, 0, 0L);
        itemTypeMemberMapEntity.id = jCollect004000;
        itemTypeMemberMapEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(itemTypeMemberMapEntity.members, MemberEntity.class);
        return jCollect004000;
    }
}
