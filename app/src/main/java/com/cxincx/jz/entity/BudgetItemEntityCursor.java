package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class BudgetItemEntityCursor extends Cursor<BudgetItemEntity> {
    public final IdListConvert g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IdListConvert f1772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IdListConvert f1773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IdListConvert f1774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IdListConvert f1775k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final r f1758l = BudgetItemEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1759m = BudgetItemEntity_.name.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1760n = BudgetItemEntity_.icon.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1761o = BudgetItemEntity_.amount.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1762p = BudgetItemEntity_.itemTypes.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1763q = BudgetItemEntity_.accounts.id;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1764r = BudgetItemEntity_.members.id;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1765s = BudgetItemEntity_.shops.id;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1766t = BudgetItemEntity_.tags.id;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1767u = BudgetItemEntity_.startDate.id;
    public static final int v = BudgetItemEntity_.endDate.id;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1768w = BudgetItemEntity_.isRepeat.id;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1769x = BudgetItemEntity_.type.id;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1770y = BudgetItemEntity_.isCarryOver.id;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1771z = BudgetItemEntity_.nextCarryOverTime.id;
    public static final int A = BudgetItemEntity_.carryOverAmount.id;
    public static final int B = BudgetItemEntity_.order.id;
    public static final int C = BudgetItemEntity_.bookId.id;
    public static final int D = BudgetItemEntity_.detailType.id;
    public static final int E = BudgetItemEntity_.showHome.id;
    public static final int F = BudgetItemEntity_.isDefault.id;
    public static final int G = BudgetItemEntity_.transferAmount.id;
    public static final int H = BudgetItemEntity_.transferValidTime.id;
    public static final int I = BudgetItemEntity_.isHide.id;
    public static final int J = BudgetItemEntity_.groupId.id;

    public BudgetItemEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, BudgetItemEntity_.__INSTANCE, boxStore);
        this.g = new IdListConvert();
        this.f1772h = new IdListConvert();
        this.f1773i = new IdListConvert();
        this.f1774j = new IdListConvert();
        this.f1775k = new IdListConvert();
    }
    public final long getId(BudgetItemEntity obj) {
        f1758l.getClass();
        return ((BudgetItemEntity) obj).id;
    }
    public final long put(BudgetItemEntity obj) {
        BudgetItemEntity budgetItemEntity = (BudgetItemEntity) obj;
        ToOne<BudgetGroupEntity> toOne = budgetItemEntity.group;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<BudgetGroupEntity> cursorD = getRelationTargetCursor(BudgetGroupEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        String str = budgetItemEntity.name;
        int i10 = str != null ? f1759m : 0;
        String str2 = budgetItemEntity.icon;
        int i11 = str2 != null ? f1760n : 0;
        List<Long> list = budgetItemEntity.itemTypes;
        int i12 = list != null ? f1762p : 0;
        List<Long> list2 = budgetItemEntity.accounts;
        int i13 = list2 != null ? f1763q : 0;
        Cursor.collect400000(this.cursor, 0L, 1, i10, str, i11, str2, i12, i12 != 0 ? this.g.convertToDatabaseValue(list) : null, i13, i13 != 0 ? this.f1772h.convertToDatabaseValue(list2) : null);
        List<Long> list3 = budgetItemEntity.members;
        int i14 = list3 != null ? f1764r : 0;
        List<Long> list4 = budgetItemEntity.shops;
        int i15 = list4 != null ? f1765s : 0;
        List<Long> list5 = budgetItemEntity.tags;
        int i16 = list5 != null ? f1766t : 0;
        String strConvertToDatabaseValue = i14 != 0 ? this.f1773i.convertToDatabaseValue(list3) : null;
        String strConvertToDatabaseValue2 = i15 != 0 ? this.f1774j.convertToDatabaseValue(list4) : null;
        String strConvertToDatabaseValue3 = i16 != 0 ? this.f1775k.convertToDatabaseValue(list5) : null;
        Cursor.collect313311(this.cursor, 0L, 0, i14, strConvertToDatabaseValue, i15, strConvertToDatabaseValue2, i16, strConvertToDatabaseValue3, 0, null, f1771z, budgetItemEntity.nextCarryOverTime, B, budgetItemEntity.order, C, budgetItemEntity.bookId, f1769x, budgetItemEntity.type, D, budgetItemEntity.detailType, f1768w, budgetItemEntity.isRepeat ? 1 : 0, 0, 0.0f, f1761o, budgetItemEntity.amount);
        Date date = budgetItemEntity.startDate;
        int i17 = date != null ? f1767u : 0;
        long j3 = budgetItemEntity.transferValidTime;
        long targetId = budgetItemEntity.group.getTargetId();
        long time = i17 != 0 ? date.getTime() : 0L;
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, H, j3, J, targetId, i17, time, f1770y, budgetItemEntity.isCarryOver ? 1 : 0, E, budgetItemEntity.showHome ? 1 : 0, F, budgetItemEntity.isDefault ? 1 : 0, 0, 0.0f, A, budgetItemEntity.carryOverAmount);
        Date date2 = budgetItemEntity.endDate;
        int i18 = date2 != null ? v : 0;
        long jCollect313311 = Cursor.collect313311(this.cursor, budgetItemEntity.id, 2, 0, null, 0, null, 0, null, 0, null, i18, i18 != 0 ? date2.getTime() : 0L, I, budgetItemEntity.isHide ? 1L : 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, G, budgetItemEntity.transferAmount);
        budgetItemEntity.id = jCollect313311;
        budgetItemEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
