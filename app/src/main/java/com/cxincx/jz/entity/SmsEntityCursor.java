package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class SmsEntityCursor extends Cursor<SmsEntity> {
    public static final u0 g = SmsEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1918h = SmsEntity_.content.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1919i = SmsEntity_.read.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1920j = SmsEntity_.time.id;

    public SmsEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, SmsEntity_.__INSTANCE, boxStore);
    }
    public final long getId(SmsEntity obj) {
        g.getClass();
        return ((SmsEntity) obj).id;
    }
    public final long put(SmsEntity obj) {
        SmsEntity smsEntity = (SmsEntity) obj;
        String str = smsEntity.content;
        long jCollect313311 = Cursor.collect313311(this.cursor, smsEntity.id, 3, str != null ? f1918h : 0, str, 0, null, 0, null, 0, null, f1920j, smsEntity.time, f1919i, smsEntity.read ? 1L : 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        smsEntity.id = jCollect313311;
        return jCollect313311;
    }
}
