package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class MemberEntityCursor extends Cursor<MemberEntity> {
    public static final p0 g = MemberEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1894h = MemberEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1895i = MemberEntity_.isDelete.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1896j = MemberEntity_.isDefault.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1897k = MemberEntity_.order.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1898l = MemberEntity_.icon.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1899m = MemberEntity_.bookId.id;

    public MemberEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, MemberEntity_.__INSTANCE, boxStore);
    }
    public final long getId(MemberEntity obj) {
        g.getClass();
        return ((MemberEntity) obj).id;
    }
    public final long put(MemberEntity obj) {
        MemberEntity memberEntity = (MemberEntity) obj;
        String str = memberEntity.name;
        int i10 = str != null ? f1894h : 0;
        String str2 = memberEntity.icon;
        long jCollect313311 = Cursor.collect313311(this.cursor, memberEntity.id, 3, i10, str, str2 != null ? f1898l : 0, str2, 0, null, 0, null, f1897k, memberEntity.order, f1899m, memberEntity.bookId, f1895i, memberEntity.isDelete ? 1L : 0L, f1896j, memberEntity.isDefault ? 1 : 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        memberEntity.id = jCollect313311;
        return jCollect313311;
    }
}
