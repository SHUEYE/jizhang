package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoTagMapEntityCursor extends Cursor<AutoTagMapEntity> {
    public static final m g = AutoTagMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1744h = AutoTagMapEntity_.text.id;

    public AutoTagMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoTagMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AutoTagMapEntity obj) {
        g.getClass();
        return ((AutoTagMapEntity) obj).id;
    }
    public final long put(AutoTagMapEntity obj) {
        AutoTagMapEntity autoTagMapEntity = (AutoTagMapEntity) obj;
        String str = autoTagMapEntity.text;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoTagMapEntity.id, 3, str != null ? f1744h : 0, str, 0, null, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoTagMapEntity.id = jCollect313311;
        autoTagMapEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(autoTagMapEntity.tags, TagEntity.class);
        return jCollect313311;
    }
}
