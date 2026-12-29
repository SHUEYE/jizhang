package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class AppConfigEntityCursor extends Cursor<AppConfigEntity> {
    public static final f g = AppConfigEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1727h = AppConfigEntity_.key.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1728i = AppConfigEntity_.value.id;

    public AppConfigEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AppConfigEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AppConfigEntity obj) {
        g.getClass();
        return ((AppConfigEntity) obj).id;
    }
    public final long put(AppConfigEntity obj) {
        AppConfigEntity appConfigEntity = (AppConfigEntity) obj;
        String str = appConfigEntity.key;
        int i10 = str != null ? f1727h : 0;
        String str2 = appConfigEntity.value;
        int i11 = str2 != null ? f1728i : 0;
        long jCollect313311 = Cursor.collect313311(this.cursor, appConfigEntity.id, 3, i10, str, i11, str2, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        appConfigEntity.id = jCollect313311;
        return jCollect313311;
    }
}
