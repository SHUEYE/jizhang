package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountGroupEntityCursor extends Cursor<AccountGroupEntity> {
    public static final e g = AccountGroupEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1723h = AccountGroupEntity_.order.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1724i = AccountGroupEntity_.close.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1725j = AccountGroupEntity_.name.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1726k = AccountGroupEntity_.remark.id;

    public AccountGroupEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AccountGroupEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AccountGroupEntity obj) {
        g.getClass();
        return ((AccountGroupEntity) obj).id;
    }
    public final long put(AccountGroupEntity obj) {
        AccountGroupEntity accountGroupEntity = (AccountGroupEntity) obj;
        String str = accountGroupEntity.name;
        int i10 = str != null ? f1725j : 0;
        String str2 = accountGroupEntity.remark;
        long jCollect313311 = Cursor.collect313311(this.cursor, accountGroupEntity.id, 3, i10, str, str2 != null ? f1726k : 0, str2, 0, null, 0, null, f1723h, accountGroupEntity.order, f1724i, accountGroupEntity.close ? 1L : 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        accountGroupEntity.id = jCollect313311;
        return jCollect313311;
    }
}
