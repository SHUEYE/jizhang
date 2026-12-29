package com.cxincx.jz.account.vm;

import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.AccountBalanceNotifyEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import kotlin.collections.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1205b;
    public final /* synthetic */ AccountBalanceNotifyEntity c;

    public a(boolean z4, long j3, AccountBalanceNotifyEntity accountBalanceNotifyEntity) {
        this.f1204a = z4;
        this.f1205b = j3;
        this.c = accountBalanceNotifyEntity;
    }
    public final void run() {
        AccountBalanceNotifyEntity accountBalanceNotifyEntity = this.c;
        try {
            if (this.f1204a) {
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException unused) {
                    return;
                }
            }
            AccountEntity accountEntity = (AccountEntity) com.cxincx.jz.core.db.h.n(AccountEntity.class).d(this.f1205b);
            if (accountEntity == null) {
                return;
            }
            accountEntity.f(com.cxincx.jz.core.db.h.n(DetailEntity.class), null, null, false);
            double dA = com.cxincx.jz.core.util.d.A(accountEntity.balanceCurrency);
            if (accountEntity.type == 2) {
                dA = com.cxincx.jz.core.util.d.A(dA * (-1.0d));
            }
            if (accountBalanceNotifyEntity.isGreater) {
                if (dA > accountBalanceNotifyEntity.amount) {
                    c0.n(accountEntity.id, BaseApplication.f1092a.getString(accountEntity.type == 2 ? com.cxincx.jz.R.string.account_balance_notify_content_create : com.cxincx.jz.R.string.account_balance_notify_content, accountEntity.name, com.cxincx.jz.utils.b.f(dA, accountEntity.currency), BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_balance_greater), com.cxincx.jz.utils.b.f(accountBalanceNotifyEntity.amount, accountEntity.currency)));
                }
            } else if (dA < accountBalanceNotifyEntity.amount) {
                c0.n(accountEntity.id, BaseApplication.f1092a.getString(accountEntity.type == 2 ? com.cxincx.jz.R.string.account_balance_notify_content_create : com.cxincx.jz.R.string.account_balance_notify_content, accountEntity.name, com.cxincx.jz.utils.b.f(dA, accountEntity.currency), BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_balance_less), com.cxincx.jz.utils.b.f(accountBalanceNotifyEntity.amount, accountEntity.currency)));
            }
        } catch (Exception e2) {
            d3.b.f(e2);
        }
    }
}
