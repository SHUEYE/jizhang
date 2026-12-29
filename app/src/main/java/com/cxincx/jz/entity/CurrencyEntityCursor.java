package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class CurrencyEntityCursor extends Cursor<CurrencyEntity> {
    public static final x g = CurrencyEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1815h = CurrencyEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1816i = CurrencyEntity_.code.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1817j = CurrencyEntity_.rate.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1818k = CurrencyEntity_.auto.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1819l = CurrencyEntity_.custom.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1820m = CurrencyEntity_.use.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1821n = CurrencyEntity_.order.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1822o = CurrencyEntity_.isDelete.id;

    public CurrencyEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, CurrencyEntity_.__INSTANCE, boxStore);
    }
    public final long getId(CurrencyEntity obj) {
        g.getClass();
        return ((CurrencyEntity) obj).id;
    }
    public final long put(CurrencyEntity obj) {
        CurrencyEntity currencyEntity = (CurrencyEntity) obj;
        String str = currencyEntity.name;
        int i10 = str != null ? f1815h : 0;
        String str2 = currencyEntity.code;
        int i11 = str2 != null ? f1816i : 0;
        long j3 = currencyEntity.id;
        long j4 = currencyEntity.order;
        long j9 = currencyEntity.auto ? 1L : 0L;
        long j10 = currencyEntity.custom ? 1L : 0L;
        boolean z4 = currencyEntity.use;
        boolean z7 = currencyEntity.isDelete;
        long jCollect313311 = Cursor.collect313311(this.cursor, j3, 3, i10, str, i11, str2, 0, null, 0, null, f1821n, j4, f1818k, j9, f1819l, j10, f1820m, z4 ? 1 : 0, f1822o, z7 ? 1 : 0, 0, 0, f1817j, currencyEntity.rate, 0, 0.0d);
        currencyEntity.id = jCollect313311;
        return jCollect313311;
    }
}
