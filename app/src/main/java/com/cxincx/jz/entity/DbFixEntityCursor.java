package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class DbFixEntityCursor extends Cursor<DbFixEntity> {
    public static final b0 g = DbFixEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1841h = DbFixEntity_.key.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1842i = DbFixEntity_.fix.id;

    public DbFixEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, DbFixEntity_.__INSTANCE, boxStore);
    }
    public final long getId(DbFixEntity obj) {
        g.getClass();
        return ((DbFixEntity) obj).id;
    }
    public final long put(DbFixEntity obj) {
        DbFixEntity dbFixEntity = (DbFixEntity) obj;
        String str = dbFixEntity.key;
        long jCollect313311 = Cursor.collect313311(this.cursor, dbFixEntity.id, 3, str != null ? f1841h : 0, str, 0, null, 0, null, 0, null, f1842i, dbFixEntity.fix ? 1L : 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        dbFixEntity.id = jCollect313311;
        return jCollect313311;
    }
}
