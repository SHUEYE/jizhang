package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountBookEntityCursor extends Cursor<AccountBookEntity> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f1691i = AccountBookEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1692j = AccountBookEntity_.name.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1693k = AccountBookEntity_.icon.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1694l = AccountBookEntity_.useCount.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1695m = AccountBookEntity_.isDelete.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1696n = AccountBookEntity_.theme.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1697o = AccountBookEntity_.currency.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1698p = AccountBookEntity_.monthStart.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1699q = AccountBookEntity_.order.id;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1700r = AccountBookEntity_.isHide.id;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1701s = AccountBookEntity_.chartBooks.id;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1702t = AccountBookEntity_.dataConfig.id;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1703u = AccountBookEntity_.defSpeedingId.id;
    public static final int v = AccountBookEntity_.defIncomeId.id;
    public final IdListConvert g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DataConfigConvert f1704h;

    public AccountBookEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AccountBookEntity_.__INSTANCE, boxStore);
        this.g = new IdListConvert();
        this.f1704h = new DataConfigConvert();
    }
    public final long getId(AccountBookEntity obj) {
        f1691i.getClass();
        return ((AccountBookEntity) obj).id;
    }
    public final long put(AccountBookEntity obj) {
        AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
        ToOne<ItemTypeEntity> toOne = accountBookEntity.defSpeeding;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<ItemTypeEntity> cursorD = getRelationTargetCursor(ItemTypeEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        ToOne<ItemTypeEntity> toOne2 = accountBookEntity.defIncome;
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
        String str = accountBookEntity.name;
        int i10 = str != null ? f1692j : 0;
        String str2 = accountBookEntity.icon;
        int i11 = str2 != null ? f1693k : 0;
        List<Long> list = accountBookEntity.chartBooks;
        int i12 = list != null ? f1701s : 0;
        ConfigEntity.DataConfig dataConfig = accountBookEntity.dataConfig;
        int i13 = dataConfig != null ? f1702t : 0;
        Cursor.collect400000(this.cursor, 0L, 1, i10, str, i11, str2, i12, i12 != 0 ? this.g.convertToDatabaseValue(list) : null, i13, i13 != 0 ? this.f1704h.convertToDatabaseValue(dataConfig) : null);
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, f1694l, accountBookEntity.useCount, f1699q, accountBookEntity.order, f1703u, accountBookEntity.defSpeeding.getTargetId(), f1696n, accountBookEntity.theme, f1697o, accountBookEntity.currency, f1698p, accountBookEntity.monthStart, 0, 0.0f, 0, 0.0d);
        long jCollect313311 = Cursor.collect313311(this.cursor, accountBookEntity.id, 2, 0, null, 0, null, 0, null, 0, null, v, accountBookEntity.defIncome.getTargetId(), f1695m, accountBookEntity.isDelete ? 1L : 0L, f1700r, accountBookEntity.isHide ? 1L : 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        accountBookEntity.id = jCollect313311;
        accountBookEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
