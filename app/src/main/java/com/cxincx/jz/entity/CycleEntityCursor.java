package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class CycleEntityCursor extends Cursor<CycleEntity> {
    public final CycleCustomDataConvert g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0 f1823h = CycleEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1824i = CycleEntity_.cycleType.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1825j = CycleEntity_.data.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1826k = CycleEntity_.startTime.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1827l = CycleEntity_.endTime.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1828m = CycleEntity_.num.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1829n = CycleEntity_.type.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1830o = CycleEntity_.isPause.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1831p = CycleEntity_.nextCreateTime.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1832q = CycleEntity_.endMode.id;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1833r = CycleEntity_.executeCount.id;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1834s = CycleEntity_.addCount.id;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1835t = CycleEntity_.error.id;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1836u = CycleEntity_.errorMsg.id;
    public static final int v = CycleEntity_.accountId.id;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1837w = CycleEntity_.bookId.id;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1838x = CycleEntity_.order.id;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1839y = CycleEntity_.handleFee.id;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1840z = CycleEntity_.handleFeeType.id;
    public static final int A = CycleEntity_.recentType.id;
    public static final int B = CycleEntity_.handleFeeInLimit.id;
    public static final int C = CycleEntity_.notIncludeSum.id;
    public static final int D = CycleEntity_.customList.id;

    public CycleEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, CycleEntity_.__INSTANCE, boxStore);
        this.g = new CycleCustomDataConvert();
    }
    public final long getId(CycleEntity obj) {
        f1823h.getClass();
        return ((CycleEntity) obj).id;
    }
    public final long put(CycleEntity obj) {
        CycleEntity cycleEntity = (CycleEntity) obj;
        String str = cycleEntity.data;
        int i10 = str != null ? f1825j : 0;
        String str2 = cycleEntity.errorMsg;
        int i11 = str2 != null ? f1836u : 0;
        CycleEntity.CustomData customData = cycleEntity.customList;
        int i12 = customData != null ? D : 0;
        Cursor.collect313311(this.cursor, 0L, 1, i10, str, i11, str2, i12, i12 != 0 ? this.g.convertToDatabaseValue(customData) : null, 0, null, f1826k, cycleEntity.startTime, f1827l, cycleEntity.endTime, f1831p, cycleEntity.nextCreateTime, f1824i, cycleEntity.cycleType, f1828m, cycleEntity.num, f1829n, cycleEntity.type, 0, 0.0f, f1839y, cycleEntity.handleFee);
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, v, cycleEntity.accountId, f1837w, cycleEntity.bookId, f1838x, cycleEntity.order, f1832q, cycleEntity.endMode, f1833r, cycleEntity.executeCount, f1834s, cycleEntity.addCount, 0, 0.0f, 0, 0.0d);
        long jCollect313311 = Cursor.collect313311(this.cursor, cycleEntity.id, 2, 0, null, 0, null, 0, null, 0, null, f1840z, cycleEntity.handleFeeType, A, cycleEntity.recentType, f1830o, cycleEntity.isPause ? 1L : 0L, f1835t, cycleEntity.error ? 1 : 0, B, cycleEntity.handleFeeInLimit ? 1 : 0, C, cycleEntity.notIncludeSum ? 1 : 0, 0, 0.0f, 0, 0.0d);
        cycleEntity.id = jCollect313311;
        return jCollect313311;
    }
}
