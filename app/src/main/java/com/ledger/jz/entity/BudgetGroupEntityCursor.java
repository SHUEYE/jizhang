package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class BudgetGroupEntityCursor extends Cursor<BudgetGroupEntity> {
    public static final q g = BudgetGroupEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1754h = BudgetGroupEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1755i = BudgetGroupEntity_.isDelete.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1756j = BudgetGroupEntity_.bookId.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1757k = BudgetGroupEntity_.order.id;

    public BudgetGroupEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, BudgetGroupEntity_.__INSTANCE, boxStore);
    }
    public final long getId(BudgetGroupEntity obj) {
        g.getClass();
        return ((BudgetGroupEntity) obj).id;
    }
    public final long put(BudgetGroupEntity obj) {
        BudgetGroupEntity budgetGroupEntity = (BudgetGroupEntity) obj;
        String str = budgetGroupEntity.name;
        long jCollect313311 = Cursor.collect313311(this.cursor, budgetGroupEntity.id, 3, str != null ? f1754h : 0, str, 0, null, 0, null, 0, null, f1756j, budgetGroupEntity.bookId, f1757k, budgetGroupEntity.order, f1755i, budgetGroupEntity.isDelete ? 1L : 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        budgetGroupEntity.id = jCollect313311;
        return jCollect313311;
    }
}
