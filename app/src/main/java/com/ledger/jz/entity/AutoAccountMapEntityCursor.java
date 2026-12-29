package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoAccountMapEntityCursor extends Cursor<AutoAccountMapEntity> {
    public static final g g = AutoAccountMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1729h = AutoAccountMapEntity_.text.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1730i = AutoAccountMapEntity_.accountId.id;

    public AutoAccountMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoAccountMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AutoAccountMapEntity obj) {
        g.getClass();
        return ((AutoAccountMapEntity) obj).id;
    }
    public final long put(AutoAccountMapEntity obj) {
        AutoAccountMapEntity autoAccountMapEntity = (AutoAccountMapEntity) obj;
        ToOne<AccountEntity> toOne = autoAccountMapEntity.account;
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
        String str = autoAccountMapEntity.text;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoAccountMapEntity.id, 3, str != null ? f1729h : 0, str, 0, null, 0, null, 0, null, f1730i, autoAccountMapEntity.account.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoAccountMapEntity.id = jCollect313311;
        autoAccountMapEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
