package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class ChartSummaryEntityCursor extends Cursor<ChartSummaryEntity> {
    public static final s g = ChartSummaryEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1776h = ChartSummaryEntity_.key.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1777i = ChartSummaryEntity_.value.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1778j = ChartSummaryEntity_.time.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1779k = ChartSummaryEntity_.bookId.id;

    public ChartSummaryEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ChartSummaryEntity_.__INSTANCE, boxStore);
    }
    public final long getId(ChartSummaryEntity obj) {
        g.getClass();
        return ((ChartSummaryEntity) obj).id;
    }
    public final long put(ChartSummaryEntity obj) {
        ChartSummaryEntity chartSummaryEntity = (ChartSummaryEntity) obj;
        String str = chartSummaryEntity.key;
        int i10 = str != null ? f1776h : 0;
        String str2 = chartSummaryEntity.value;
        long jCollect313311 = Cursor.collect313311(this.cursor, chartSummaryEntity.id, 3, i10, str, str2 != null ? f1777i : 0, str2, 0, null, 0, null, f1778j, chartSummaryEntity.time, f1779k, chartSummaryEntity.bookId, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        chartSummaryEntity.id = jCollect313311;
        return jCollect313311;
    }
}
