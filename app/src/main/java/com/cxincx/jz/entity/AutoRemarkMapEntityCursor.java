package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoRemarkMapEntityCursor extends Cursor<AutoRemarkMapEntity> {
    public static final k g = AutoRemarkMapEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1739h = AutoRemarkMapEntity_.text.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1740i = AutoRemarkMapEntity_.remark.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1741j = AutoRemarkMapEntity_.useTime.id;

    public AutoRemarkMapEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoRemarkMapEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AutoRemarkMapEntity obj) {
        g.getClass();
        return ((AutoRemarkMapEntity) obj).id;
    }
    public final long put(AutoRemarkMapEntity obj) {
        AutoRemarkMapEntity autoRemarkMapEntity = (AutoRemarkMapEntity) obj;
        String str = autoRemarkMapEntity.text;
        int i10 = str != null ? f1739h : 0;
        String str2 = autoRemarkMapEntity.remark;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoRemarkMapEntity.id, 3, i10, str, str2 != null ? f1740i : 0, str2, 0, null, 0, null, f1741j, autoRemarkMapEntity.useTime, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoRemarkMapEntity.id = jCollect313311;
        return jCollect313311;
    }
}
