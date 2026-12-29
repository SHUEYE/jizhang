package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailEntityCursor extends Cursor<DetailEntity> {
    public final MemberAmountEntity$DataConvert g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c0 f1843h = DetailEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1844i = DetailEntity_.time.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1845j = DetailEntity_.detailType.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1846k = DetailEntity_.amount.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1847l = DetailEntity_.baseCurrency.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1848m = DetailEntity_.currency.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1849n = DetailEntity_.currencyAmount.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1850o = DetailEntity_.accountAmount.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1851p = DetailEntity_.accountAmount2.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1852q = DetailEntity_.baseCurrencyAmount.id;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1853r = DetailEntity_.currencyRate.id;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1854s = DetailEntity_.isReimbursement.id;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1855t = DetailEntity_.bx.id;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1856u = DetailEntity_.remark.id;
    public static final int v = DetailEntity_.isDelete.id;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1857w = DetailEntity_.amountDisplay.id;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1858x = DetailEntity_.amountRawDisplay.id;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1859y = DetailEntity_.itemTypeName.id;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1860z = DetailEntity_.typeName.id;
    public static final int A = DetailEntity_.tagName.id;
    public static final int B = DetailEntity_.shopName.id;
    public static final int C = DetailEntity_.from.id;
    public static final int D = DetailEntity_.cycleId.id;
    public static final int E = DetailEntity_.refundAmount.id;
    public static final int F = DetailEntity_.refundCurrencyAmount.id;
    public static final int G = DetailEntity_.refundAccountId.id;
    public static final int H = DetailEntity_.img.id;
    public static final int I = DetailEntity_.installment.id;
    public static final int J = DetailEntity_.isPre.id;
    public static final int K = DetailEntity_.isNotInclude.id;
    public static final int L = DetailEntity_.preferentialAmount.id;
    public static final int M = DetailEntity_.bxAmount.id;
    public static final int N = DetailEntity_.bxCurrencyAmount.id;
    public static final int O = DetailEntity_.borrowDate.id;
    public static final int P = DetailEntity_.lastUpdateTime.id;
    public static final int Q = DetailEntity_.memberAmount.id;
    public static final int R = DetailEntity_.typeId.id;
    public static final int S = DetailEntity_.itemTypeId.id;
    public static final int T = DetailEntity_.accountId.id;
    public static final int U = DetailEntity_.account2Id.id;
    public static final int V = DetailEntity_.accountBookId.id;
    public static final int W = DetailEntity_.shopId.id;
    public static final int X = DetailEntity_.linkId.id;
    public static final int Y = DetailEntity_.locationId.id;

    public DetailEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, DetailEntity_.__INSTANCE, boxStore);
        this.g = new MemberAmountEntity$DataConvert();
    }
    public final long getId(DetailEntity obj) {
        f1843h.getClass();
        return ((DetailEntity) obj).id;
    }
    public final long put(DetailEntity obj) {
        DetailEntity detailEntity = (DetailEntity) obj;
        ToOne<TypeEntity> toOne = detailEntity.type;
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
        ToOne<ItemTypeEntity> toOne2 = detailEntity.itemType;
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
        ToOne<AccountEntity> toOne3 = detailEntity.account;
        if (toOne3 != null && toOne3.internalRequiresPutTarget()) {
            Cursor<AccountEntity> cursorD3 = getRelationTargetCursor(AccountEntity.class);
            try {
                toOne3.internalPutTarget(cursorD3);
                cursorD3.close();
            } catch (Throwable th3) {
                cursorD3.close();
                throw th3;
            }
        }
        ToOne<AccountEntity> toOne4 = detailEntity.account2;
        if (toOne4 != null && toOne4.internalRequiresPutTarget()) {
            Cursor<AccountEntity> cursorD4 = getRelationTargetCursor(AccountEntity.class);
            try {
                toOne4.internalPutTarget(cursorD4);
                cursorD4.close();
            } catch (Throwable th4) {
                cursorD4.close();
                throw th4;
            }
        }
        ToOne<AccountBookEntity> toOne5 = detailEntity.accountBook;
        if (toOne5 != null && toOne5.internalRequiresPutTarget()) {
            Cursor<AccountBookEntity> cursorD5 = getRelationTargetCursor(AccountBookEntity.class);
            try {
                toOne5.internalPutTarget(cursorD5);
                cursorD5.close();
            } catch (Throwable th5) {
                cursorD5.close();
                throw th5;
            }
        }
        ToOne<ShopEntity> toOne6 = detailEntity.shop;
        if (toOne6 != null && toOne6.internalRequiresPutTarget()) {
            Cursor<ShopEntity> cursorD6 = getRelationTargetCursor(ShopEntity.class);
            try {
                toOne6.internalPutTarget(cursorD6);
                cursorD6.close();
            } catch (Throwable th6) {
                cursorD6.close();
                throw th6;
            }
        }
        ToOne<DetailLinkEntity> toOne7 = detailEntity.link;
        if (toOne7 != null && toOne7.internalRequiresPutTarget()) {
            Cursor<DetailLinkEntity> cursorD7 = getRelationTargetCursor(DetailLinkEntity.class);
            try {
                toOne7.internalPutTarget(cursorD7);
                cursorD7.close();
            } catch (Throwable th7) {
                cursorD7.close();
                throw th7;
            }
        }
        ToOne<LocationEntity> toOne8 = detailEntity.location;
        if (toOne8 != null && toOne8.internalRequiresPutTarget()) {
            Cursor<LocationEntity> cursorD8 = getRelationTargetCursor(LocationEntity.class);
            try {
                toOne8.internalPutTarget(cursorD8);
                cursorD8.close();
            } catch (Throwable th8) {
                cursorD8.close();
                throw th8;
            }
        }
        String str = detailEntity.remark;
        int i10 = str != null ? f1856u : 0;
        String str2 = detailEntity.amountDisplay;
        int i11 = str2 != null ? f1857w : 0;
        String str3 = detailEntity.amountRawDisplay;
        int i12 = str3 != null ? f1858x : 0;
        String str4 = detailEntity.itemTypeName;
        Cursor.collect400000(this.cursor, 0L, 1, i10, str, i11, str2, i12, str3, str4 != null ? f1859y : 0, str4);
        String str5 = detailEntity.typeName;
        int i13 = str5 != null ? f1860z : 0;
        String str6 = detailEntity.tagName;
        int i14 = str6 != null ? A : 0;
        String str7 = detailEntity.shopName;
        int i15 = str7 != null ? B : 0;
        String str8 = detailEntity.img;
        Cursor.collect400000(this.cursor, 0L, 0, i13, str5, i14, str6, i15, str7, str8 != null ? H : 0, str8);
        MemberAmountEntity$Data memberAmountEntity$Data = detailEntity.memberAmount;
        int i16 = memberAmountEntity$Data != null ? Q : 0;
        String strConvertToDatabaseValue = i16 != 0 ? this.g.convertToDatabaseValue(memberAmountEntity$Data) : null;
        Cursor.collect313311(this.cursor, 0L, 0, i16, strConvertToDatabaseValue, 0, null, 0, null, 0, null, D, detailEntity.cycleId, G, detailEntity.refundAccountId, P, detailEntity.lastUpdateTime, f1845j, detailEntity.detailType, f1847l, detailEntity.baseCurrency, f1848m, detailEntity.currency, f1853r, detailEntity.currencyRate, f1846k, detailEntity.amount);
        Cursor.collect002033(this.cursor, 0L, 0, R, detailEntity.type.getTargetId(), S, detailEntity.itemType.getTargetId(), 0, 0.0f, 0, 0.0f, 0, 0.0f, f1849n, detailEntity.currencyAmount, f1850o, detailEntity.accountAmount, f1851p, detailEntity.accountAmount2);
        Cursor.collect002033(this.cursor, 0L, 0, T, detailEntity.account.getTargetId(), U, detailEntity.account2.getTargetId(), 0, 0.0f, 0, 0.0f, 0, 0.0f, f1852q, detailEntity.baseCurrencyAmount, E, detailEntity.refundAmount, F, detailEntity.refundCurrencyAmount);
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, V, detailEntity.accountBook.getTargetId(), W, detailEntity.shop.getTargetId(), X, detailEntity.link.getTargetId(), f1855t, detailEntity.bx, C, detailEntity.from, I, detailEntity.installment, 0, 0.0f, L, detailEntity.preferentialAmount);
        Date date = detailEntity.time;
        int i17 = date != null ? f1844i : 0;
        Date date2 = detailEntity.borrowDate;
        int i18 = date2 != null ? O : 0;
        long targetId = detailEntity.location.getTargetId();
        long time = i17 != 0 ? date.getTime() : 0L;
        long time2 = i18 != 0 ? date2.getTime() : 0L;
        boolean z4 = detailEntity.isReimbursement;
        boolean z7 = detailEntity.isDelete;
        boolean z10 = detailEntity.isPre;
        double d = detailEntity.bxAmount;
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, Y, targetId, i17, time, i18, time2, f1854s, z4 ? 1 : 0, v, z7 ? 1 : 0, J, z10 ? 1 : 0, 0, 0.0f, M, d);
        long j3 = detailEntity.id;
        long j4 = detailEntity.isNotInclude ? 1L : 0L;
        double d7 = detailEntity.bxCurrencyAmount;
        long jCollect313311 = Cursor.collect313311(this.cursor, j3, 2, 0, null, 0, null, 0, null, 0, null, K, j4, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, N, d7);
        detailEntity.id = jCollect313311;
        detailEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(detailEntity.members, MemberEntity.class);
        checkApplyToManyToDb(detailEntity.tags, TagEntity.class);
        return jCollect313311;
    }
}
