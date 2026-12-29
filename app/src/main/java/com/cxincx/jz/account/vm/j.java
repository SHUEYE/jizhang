package com.cxincx.jz.account.vm;

import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.AccountGroupEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.cxincx.base.adapter.a implements Comparable {
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f1227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1228f;

    public j(int i10) {
        this.d = i10;
        if (i10 < 0) {
            if (i10 == -1) {
                this.c = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_hidden);
                return;
            }
            return;
        }
        AccountGroupEntity accountGroupEntity = (AccountGroupEntity) com.cxincx.jz.core.db.h.n(AccountGroupEntity.class).d(a());
        if (accountGroupEntity == null) {
            if (i10 == 2) {
                this.f1228f = 0;
            } else {
                this.f1228f = i10 + 1;
            }
            this.f1094b = true;
        } else {
            this.f1228f = accountGroupEntity.order;
            this.c = accountGroupEntity.name;
            this.f1094b = !accountGroupEntity.close;
        }
        if (this.c != null || i10 > 7) {
            return;
        }
        this.c = BaseApplication.f1092a.getResources().getStringArray(com.cxincx.jz.R.array.account_type_name)[i10];
    }

    public j(AccountGroupEntity accountGroupEntity) {
        this.d = (int) accountGroupEntity.id;
        this.f1228f = accountGroupEntity.order;
        this.c = accountGroupEntity.name;
        this.f1094b = !accountGroupEntity.close;
    }

    public final long a() {
        int i10 = this.d;
        return i10 <= 7 ? i10 + 1 : i10;
    }

    public final void b() {
        long jA = a();
        AccountGroupEntity accountGroupEntity = (AccountGroupEntity) com.cxincx.jz.core.db.h.n(AccountGroupEntity.class).d(jA);
        if (accountGroupEntity == null) {
            accountGroupEntity = new AccountGroupEntity(jA, this.f1228f, this.c);
        } else {
            accountGroupEntity.order = this.f1228f;
        }
        accountGroupEntity.close = !this.f1094b;
        com.cxincx.jz.core.db.h.n(AccountGroupEntity.class).j(accountGroupEntity);
    }
    public final int compareTo(Object obj) {
        j jVar = (j) obj;
        if (this.d == -1) {
            return 1;
        }
        if (jVar.d == -1) {
            return -1;
        }
        return this.f1228f - jVar.f1228f;
    }
}
