package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailRestartConfigCursor extends Cursor<DetailRestartConfig> {
    public static final e0 g = DetailRestartConfig_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1862h = DetailRestartConfig_.clearAmount.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1863i = DetailRestartConfig_.clearImage.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1864j = DetailRestartConfig_.clearRemark.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1865k = DetailRestartConfig_.clearDate.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1866l = DetailRestartConfig_.clearTag.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1867m = DetailRestartConfig_.clearShop.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1868n = DetailRestartConfig_.clearMember.id;

    public DetailRestartConfigCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, DetailRestartConfig_.__INSTANCE, boxStore);
    }
    public final long getId(DetailRestartConfig obj) {
        g.getClass();
        return ((DetailRestartConfig) obj).id;
    }
    public final long put(DetailRestartConfig obj) {
        DetailRestartConfig detailRestartConfig = (DetailRestartConfig) obj;
        Cursor.collect004000(this.cursor, 0L, 1, f1862h, detailRestartConfig.clearAmount ? 1L : 0L, f1863i, detailRestartConfig.clearImage ? 1L : 0L, f1864j, detailRestartConfig.clearRemark ? 1L : 0L, f1865k, detailRestartConfig.clearDate ? 1L : 0L);
        long jCollect004000 = Cursor.collect004000(this.cursor, detailRestartConfig.id, 2, f1866l, detailRestartConfig.clearTag ? 1L : 0L, f1867m, detailRestartConfig.clearShop ? 1L : 0L, f1868n, detailRestartConfig.clearMember ? 1L : 0L, 0, 0L);
        detailRestartConfig.id = jCollect004000;
        return jCollect004000;
    }
}
