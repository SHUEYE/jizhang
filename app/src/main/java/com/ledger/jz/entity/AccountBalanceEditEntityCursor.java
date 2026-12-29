package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountBalanceEditEntityCursor extends Cursor<AccountBalanceEditEntity> {
    public static final a g = AccountBalanceEditEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1688h = AccountBalanceEditEntity_.isCheck.id;

    public AccountBalanceEditEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AccountBalanceEditEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AccountBalanceEditEntity obj) {
        g.getClass();
        return ((AccountBalanceEditEntity) obj).id;
    }
    public final long put(AccountBalanceEditEntity obj) {
        AccountBalanceEditEntity accountBalanceEditEntity = (AccountBalanceEditEntity) obj;
        long jCollect004000 = Cursor.collect004000(this.cursor, accountBalanceEditEntity.id, 3, f1688h, accountBalanceEditEntity.isCheck ? 1L : 0L, 0, 0L, 0, 0L, 0, 0L);
        accountBalanceEditEntity.id = jCollect004000;
        return jCollect004000;
    }
}
