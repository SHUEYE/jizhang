package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountBalanceNotifyEntityCursor extends Cursor<AccountBalanceNotifyEntity> {
    public static final b g = AccountBalanceNotifyEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1689h = AccountBalanceNotifyEntity_.amount.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1690i = AccountBalanceNotifyEntity_.isGreater.id;

    public AccountBalanceNotifyEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AccountBalanceNotifyEntity_.__INSTANCE, boxStore);
    }
    public final long getId(AccountBalanceNotifyEntity obj) {
        g.getClass();
        return ((AccountBalanceNotifyEntity) obj).id;
    }
    public final long put(AccountBalanceNotifyEntity obj) {
        AccountBalanceNotifyEntity accountBalanceNotifyEntity = (AccountBalanceNotifyEntity) obj;
        long jCollect313311 = Cursor.collect313311(this.cursor, accountBalanceNotifyEntity.id, 3, 0, null, 0, null, 0, null, 0, null, f1690i, accountBalanceNotifyEntity.isGreater ? 1L : 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, f1689h, accountBalanceNotifyEntity.amount);
        accountBalanceNotifyEntity.id = jCollect313311;
        return jCollect313311;
    }
}
