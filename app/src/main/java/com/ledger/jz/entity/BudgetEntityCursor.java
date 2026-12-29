package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class BudgetEntityCursor extends Cursor<BudgetEntity> {
    public static final p g = BudgetEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1747h = BudgetEntity_.date.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1748i = BudgetEntity_.limit.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1749j = BudgetEntity_.type.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1750k = BudgetEntity_.order.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1751l = BudgetEntity_.bookId.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1752m = BudgetEntity_.classTypeId.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1753n = BudgetEntity_.classItemTypeId.id;

    public BudgetEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, BudgetEntity_.__INSTANCE, boxStore);
    }
    public final long getId(BudgetEntity obj) {
        g.getClass();
        return ((BudgetEntity) obj).id;
    }
    public final long put(BudgetEntity obj) {
        BudgetEntity budgetEntity = (BudgetEntity) obj;
        ToOne<TypeEntity> toOne = budgetEntity.classType;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<TypeEntity> cursorD = getRelationTargetCursor(TypeEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        ToOne<ItemTypeEntity> toOne2 = budgetEntity.classItemType;
        if (toOne2 != null && toOne2.internalRequiresPutTarget()) {
            Cursor<ItemTypeEntity> cursorD2 = getRelationTargetCursor(ItemTypeEntity.class);
            try {
                toOne2.internalPutTarget(cursorD2);
                cursorD2.close();
            } catch (Throwable th2) {
                cursorD2.close();
                throw th2;
            }
        }
        String str = budgetEntity.date;
        int i10 = str != null ? f1747h : 0;
        Cursor.collect313311(this.cursor, 0L, 1, i10, str, 0, null, 0, null, 0, null, f1750k, budgetEntity.order, f1751l, budgetEntity.bookId, f1752m, budgetEntity.classType.getTargetId(), f1749j, budgetEntity.type, 0, 0, 0, 0, 0, 0.0f, f1748i, budgetEntity.limit);
        long jCollect313311 = Cursor.collect313311(this.cursor, budgetEntity.id, 2, 0, null, 0, null, 0, null, 0, null, f1753n, budgetEntity.classItemType.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        budgetEntity.id = jCollect313311;
        budgetEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
