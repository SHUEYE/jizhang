package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoMemberMapEntityCursor extends Cursor<AutoMemberMapEntity> {
    public static final j g = AutoMemberMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1738h = AutoMemberMapEntity_.text.id;

    public AutoMemberMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoMemberMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AutoMemberMapEntity obj) {
        g.getClass();
        return ((AutoMemberMapEntity) obj).id;
    }
    public final long put(AutoMemberMapEntity obj) {
        AutoMemberMapEntity autoMemberMapEntity = (AutoMemberMapEntity) obj;
        String str = autoMemberMapEntity.text;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoMemberMapEntity.id, 3, str != null ? f1738h : 0, str, 0, null, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoMemberMapEntity.id = jCollect313311;
        autoMemberMapEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(autoMemberMapEntity.members, MemberEntity.class);
        return jCollect313311;
    }
}
