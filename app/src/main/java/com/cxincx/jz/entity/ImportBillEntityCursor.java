package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class ImportBillEntityCursor extends Cursor<ImportBillEntity> {
    public static final g0 g = ImportBillEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1872h = ImportBillEntity_.type.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1873i = ImportBillEntity_.remark.id;

    public ImportBillEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ImportBillEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ImportBillEntity obj) {
        g.getClass();
        return ((ImportBillEntity) obj).id;
    }
    public final long put(ImportBillEntity obj) {
        ImportBillEntity importBillEntity = (ImportBillEntity) obj;
        String str = importBillEntity.remark;
        long jCollect313311 = Cursor.collect313311(this.cursor, importBillEntity.id, 3, str != null ? f1873i : 0, str, 0, null, 0, null, 0, null, f1872h, importBillEntity.type, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        importBillEntity.id = jCollect313311;
        return jCollect313311;
    }
}
