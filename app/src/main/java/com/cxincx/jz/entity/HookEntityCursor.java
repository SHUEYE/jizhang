package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class HookEntityCursor extends Cursor<HookEntity> {
    public static final f0 g = HookEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1869h = HookEntity_.time.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1870i = HookEntity_.device.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1871j = HookEntity_.uid.id;

    public HookEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, HookEntity_.__INSTANCE, boxStore);
    }
    public final long getId(HookEntity obj) {
        g.getClass();
        return ((HookEntity) obj).id;
    }
    public final long put(HookEntity obj) {
        HookEntity hookEntity = (HookEntity) obj;
        String str = hookEntity.device;
        int i10 = str != null ? f1870i : 0;
        String str2 = hookEntity.uid;
        long jCollect313311 = Cursor.collect313311(this.cursor, hookEntity.id, 3, i10, str, str2 != null ? f1871j : 0, str2, 0, null, 0, null, f1869h, hookEntity.time, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        hookEntity.id = jCollect313311;
        return jCollect313311;
    }
}
