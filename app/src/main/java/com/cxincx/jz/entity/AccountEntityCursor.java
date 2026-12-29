package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountEntityCursor extends Cursor<AccountEntity> {
    public final IdListConvert g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f1705h = AccountEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1706i = AccountEntity_.name.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1707j = AccountEntity_.type.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1708k = AccountEntity_.iconRes.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1709l = AccountEntity_.icon.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1710m = AccountEntity_.isRecordNetAssets.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1711n = AccountEntity_.isHide.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1712o = AccountEntity_.hideType.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1713p = AccountEntity_.remark.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1714q = AccountEntity_.cardNum.id;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1715r = AccountEntity_.otherInfo.id;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1716s = AccountEntity_.limit.id;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1717t = AccountEntity_.billingDate.id;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1718u = AccountEntity_.repayDate.id;
    public static final int v = AccountEntity_.repayDayType.id;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1719w = AccountEntity_.isInclude.id;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1720x = AccountEntity_.isDelete.id;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1721y = AccountEntity_.deleteState.id;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1722z = AccountEntity_.recentUseData.id;
    public static final int A = AccountEntity_.order.id;
    public static final int B = AccountEntity_.canDelete.id;
    public static final int C = AccountEntity_.notifyType.id;
    public static final int D = AccountEntity_.bookId.id;
    public static final int E = AccountEntity_.repayMark.id;
    public static final int F = AccountEntity_.isNotRanking.id;
    public static final int G = AccountEntity_.shareId.id;
    public static final int H = AccountEntity_.currency.id;
    public static final int I = AccountEntity_.books.id;
    public static final int J = AccountEntity_.expireDate.id;
    public static final int K = AccountEntity_.expireShowOnly.id;

    public AccountEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AccountEntity_.__INSTANCE, boxStore);
        this.g = new IdListConvert();
    }
    public final long getId(AccountEntity obj) {
        f1705h.getClass();
        return ((AccountEntity) obj).id;
    }
    public final long put(AccountEntity obj) {
        AccountEntity accountEntity = (AccountEntity) obj;
        String str = accountEntity.name;
        int i10 = str != null ? f1706i : 0;
        String str2 = accountEntity.icon;
        int i11 = str2 != null ? f1709l : 0;
        String str3 = accountEntity.remark;
        int i12 = str3 != null ? f1713p : 0;
        String str4 = accountEntity.cardNum;
        Cursor.collect400000(this.cursor, 0L, 1, i10, str, i11, str2, i12, str3, str4 != null ? f1714q : 0, str4);
        String str5 = accountEntity.otherInfo;
        int i13 = str5 != null ? f1715r : 0;
        List<Long> list = accountEntity.books;
        int i14 = list != null ? I : 0;
        Cursor.collect313311(this.cursor, 0L, 0, i13, str5, i14, i14 != 0 ? this.g.convertToDatabaseValue(list) : null, 0, null, 0, null, A, accountEntity.order, D, accountEntity.bookId, E, accountEntity.repayMark, f1707j, accountEntity.type, f1708k, accountEntity.iconRes, f1712o, accountEntity.hideType, 0, 0.0f, f1716s, accountEntity.limit);
        Date date = accountEntity.recentUseData;
        int i15 = date != null ? f1722z : 0;
        Date date2 = accountEntity.expireDate;
        int i16 = date2 != null ? J : 0;
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, G, accountEntity.shareId, i15, i15 != 0 ? date.getTime() : 0L, i16, i16 != 0 ? date2.getTime() : 0L, f1717t, accountEntity.billingDate, f1718u, accountEntity.repayDate, v, accountEntity.repayDayType, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, f1721y, accountEntity.deleteState, C, accountEntity.notifyType, H, accountEntity.currency, f1710m, accountEntity.isRecordNetAssets ? 1 : 0, f1711n, accountEntity.isHide ? 1 : 0, f1719w, accountEntity.isInclude ? 1 : 0, 0, 0.0f, 0, 0.0d);
        long jCollect004000 = Cursor.collect004000(this.cursor, accountEntity.id, 2, f1720x, accountEntity.isDelete ? 1L : 0L, B, accountEntity.canDelete ? 1L : 0L, F, accountEntity.isNotRanking ? 1L : 0L, K, accountEntity.expireShowOnly ? 1L : 0L);
        accountEntity.id = jCollect004000;
        return jCollect004000;
    }
}
