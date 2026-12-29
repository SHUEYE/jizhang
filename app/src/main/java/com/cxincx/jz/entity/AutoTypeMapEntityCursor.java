package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoTypeMapEntityCursor extends Cursor<AutoTypeMapEntity> {
    public static final n g = AutoTypeMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1745h = AutoTypeMapEntity_.text.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1746i = AutoTypeMapEntity_.itemTypeId.id;

    public AutoTypeMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoTypeMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AutoTypeMapEntity obj) {
        g.getClass();
        return ((AutoTypeMapEntity) obj).id;
    }
    public final long put(AutoTypeMapEntity obj) {
        AutoTypeMapEntity autoTypeMapEntity = (AutoTypeMapEntity) obj;
        ToOne<ItemTypeEntity> toOne = autoTypeMapEntity.itemType;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<ItemTypeEntity> cursorD = getRelationTargetCursor(ItemTypeEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        String str = autoTypeMapEntity.text;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoTypeMapEntity.id, 3, str != null ? f1745h : 0, str, 0, null, 0, null, 0, null, f1746i, autoTypeMapEntity.itemType.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoTypeMapEntity.id = jCollect313311;
        autoTypeMapEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
