package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoBookMapEntityCursor extends Cursor<AutoBookMapEntity> {
    public static final h g = AutoBookMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1731h = AutoBookMapEntity_.text.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1732i = AutoBookMapEntity_.bookId.id;

    public AutoBookMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoBookMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AutoBookMapEntity obj) {
        g.getClass();
        return ((AutoBookMapEntity) obj).id;
    }
    public final long put(AutoBookMapEntity obj) {
        AutoBookMapEntity autoBookMapEntity = (AutoBookMapEntity) obj;
        ToOne<AccountBookEntity> toOne = autoBookMapEntity.book;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<AccountBookEntity> cursorD = getRelationTargetCursor(AccountBookEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        String str = autoBookMapEntity.text;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoBookMapEntity.id, 3, str != null ? f1731h : 0, str, 0, null, 0, null, 0, null, f1732i, autoBookMapEntity.book.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoBookMapEntity.id = jCollect313311;
        autoBookMapEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
