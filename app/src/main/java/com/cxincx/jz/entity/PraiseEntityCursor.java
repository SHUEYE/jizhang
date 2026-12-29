package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class PraiseEntityCursor extends Cursor<PraiseEntity> {
    public static final q0 g = PraiseEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1900h = PraiseEntity_.device.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1901i = PraiseEntity_.praise.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1902j = PraiseEntity_.date.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1903k = PraiseEntity_.count.id;

    public PraiseEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, PraiseEntity_.__INSTANCE, boxStore);
    }
    public final long getId(PraiseEntity obj) {
        g.getClass();
        return ((PraiseEntity) obj).id;
    }
    public final long put(PraiseEntity obj) {
        PraiseEntity praiseEntity = (PraiseEntity) obj;
        String str = praiseEntity.device;
        int i10 = str != null ? f1900h : 0;
        Date date = praiseEntity.date;
        int i11 = date != null ? f1902j : 0;
        long jCollect313311 = Cursor.collect313311(this.cursor, praiseEntity.id, 3, i10, str, 0, null, 0, null, 0, null, i11, i11 != 0 ? date.getTime() : 0L, f1903k, praiseEntity.count, f1901i, praiseEntity.praise ? 1L : 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        praiseEntity.id = jCollect313311;
        return jCollect313311;
    }
}
