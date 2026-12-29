package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ImportTypeMapEntityCursor extends Cursor<ImportTypeMapEntity> {
    public static final i0 g = ImportTypeMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1874h = ImportTypeMapEntity_.text.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1875i = ImportTypeMapEntity_.bookId.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1876j = ImportTypeMapEntity_.detailType.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1877k = ImportTypeMapEntity_.itemTypeId.id;

    public ImportTypeMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ImportTypeMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ImportTypeMapEntity obj) {
        g.getClass();
        return ((ImportTypeMapEntity) obj).id;
    }
    public final long put(ImportTypeMapEntity obj) {
        ImportTypeMapEntity importTypeMapEntity = (ImportTypeMapEntity) obj;
        ToOne<ItemTypeEntity> toOne = importTypeMapEntity.itemType;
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
        String str = importTypeMapEntity.text;
        long jCollect313311 = Cursor.collect313311(this.cursor, importTypeMapEntity.id, 3, str != null ? f1874h : 0, str, 0, null, 0, null, 0, null, f1875i, importTypeMapEntity.bookId, f1877k, importTypeMapEntity.itemType.getTargetId(), f1876j, importTypeMapEntity.detailType, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        importTypeMapEntity.id = jCollect313311;
        importTypeMapEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
