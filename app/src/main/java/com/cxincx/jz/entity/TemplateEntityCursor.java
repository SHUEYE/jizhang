package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class TemplateEntityCursor extends Cursor<TemplateEntity> {
    public static final x0 g = TemplateEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1933h = TemplateEntity_.isAuto.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1934i = TemplateEntity_.name.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1935j = TemplateEntity_.bookId.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1936k = TemplateEntity_.order.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1937l = TemplateEntity_.detailType.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1938m = TemplateEntity_.currency.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1939n = TemplateEntity_.currencyAmount.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1940o = TemplateEntity_.isReimbursement.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1941p = TemplateEntity_.bx.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1942q = TemplateEntity_.remark.id;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1943r = TemplateEntity_.isPre.id;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1944s = TemplateEntity_.handingFeeAmount.id;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1945t = TemplateEntity_.outIncludeHandlingFee.id;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1946u = TemplateEntity_.interest.id;
    public static final int v = TemplateEntity_.isNotInclude.id;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1947w = TemplateEntity_.preferentialAmount.id;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1948x = TemplateEntity_.itemTypeId.id;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1949y = TemplateEntity_.accountId.id;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1950z = TemplateEntity_.account2Id.id;
    public static final int A = TemplateEntity_.shopId.id;

    public TemplateEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, TemplateEntity_.__INSTANCE, boxStore);
    }
    public final long getId(TemplateEntity obj) {
        g.getClass();
        return ((TemplateEntity) obj).id;
    }
    public final long put(TemplateEntity obj) {
        TemplateEntity templateEntity = (TemplateEntity) obj;
        ToOne<ItemTypeEntity> toOne = templateEntity.itemType;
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
        ToOne<AccountEntity> toOne2 = templateEntity.account;
        if (toOne2 != null && toOne2.internalRequiresPutTarget()) {
            Cursor<AccountEntity> cursorD2 = getRelationTargetCursor(AccountEntity.class);
            try {
                toOne2.internalPutTarget(cursorD2);
                cursorD2.close();
            } catch (Throwable th2) {
                cursorD2.close();
                throw th2;
            }
        }
        ToOne<AccountEntity> toOne3 = templateEntity.account2;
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
        ToOne<ShopEntity> toOne4 = templateEntity.shop;
        if (toOne4 != null && toOne4.internalRequiresPutTarget()) {
            Cursor<ShopEntity> cursorD4 = getRelationTargetCursor(ShopEntity.class);
            try {
                toOne4.internalPutTarget(cursorD4);
                cursorD4.close();
            } catch (Throwable th4) {
                cursorD4.close();
                throw th4;
            }
        }
        String str = templateEntity.name;
        int i10 = str != null ? f1934i : 0;
        String str2 = templateEntity.remark;
        Cursor.collect313311(this.cursor, 0L, 1, i10, str, str2 != null ? f1942q : 0, str2, 0, null, 0, null, f1935j, templateEntity.bookId, f1936k, templateEntity.order, f1948x, templateEntity.itemType.getTargetId(), f1937l, templateEntity.detailType, f1938m, templateEntity.currency, f1941p, templateEntity.bx, 0, 0.0f, f1939n, templateEntity.currencyAmount);
        long targetId = templateEntity.account.getTargetId();
        long targetId2 = templateEntity.account2.getTargetId();
        long targetId3 = templateEntity.shop.getTargetId();
        boolean z4 = templateEntity.isAuto;
        boolean z7 = templateEntity.isReimbursement;
        boolean z10 = templateEntity.isPre;
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, f1949y, targetId, f1950z, targetId2, A, targetId3, f1933h, z4 ? 1 : 0, f1940o, z7 ? 1 : 0, f1943r, z10 ? 1 : 0, 0, 0.0f, f1944s, templateEntity.handingFeeAmount);
        long jCollect002033 = Cursor.collect002033(this.cursor, templateEntity.id, 2, f1945t, templateEntity.outIncludeHandlingFee ? 1L : 0L, v, templateEntity.isNotInclude ? 1L : 0L, 0, 0.0f, 0, 0.0f, 0, 0.0f, f1946u, templateEntity.interest, f1947w, templateEntity.preferentialAmount, 0, 0.0d);
        templateEntity.id = jCollect002033;
        templateEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(templateEntity.members, MemberEntity.class);
        checkApplyToManyToDb(templateEntity.tags, TagEntity.class);
        return jCollect002033;
    }
}
