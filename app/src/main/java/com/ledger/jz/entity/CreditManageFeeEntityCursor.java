package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class CreditManageFeeEntityCursor extends Cursor<CreditManageFeeEntity> {
    public static final w g = CreditManageFeeEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1811h = CreditManageFeeEntity_.accountId.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1812i = CreditManageFeeEntity_.type.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1813j = CreditManageFeeEntity_.startTime.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1814k = CreditManageFeeEntity_.value.id;

    public CreditManageFeeEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, CreditManageFeeEntity_.__INSTANCE, boxStore);
    }
    public final long getId(CreditManageFeeEntity obj) {
        g.getClass();
        return ((CreditManageFeeEntity) obj).id;
    }
    public final long put(CreditManageFeeEntity obj) {
        CreditManageFeeEntity creditManageFeeEntity = (CreditManageFeeEntity) obj;
        Date date = creditManageFeeEntity.startTime;
        int i10 = date != null ? f1813j : 0;
        long jCollect313311 = Cursor.collect313311(this.cursor, creditManageFeeEntity.id, 3, 0, null, 0, null, 0, null, 0, null, f1811h, creditManageFeeEntity.accountId, i10, i10 != 0 ? date.getTime() : 0L, f1812i, creditManageFeeEntity.type, 0, 0, 0, 0, 0, 0, 0, 0.0f, f1814k, creditManageFeeEntity.value);
        creditManageFeeEntity.id = jCollect313311;
        return jCollect313311;
    }
}
