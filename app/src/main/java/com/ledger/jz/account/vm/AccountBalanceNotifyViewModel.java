package com.ledger.jz.account.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AccountBalanceNotifyEntity;
import com.ledger.jz.entity.AccountEntity;

/* JADX INFO: loaded from: classes3.dex */
public class AccountBalanceNotifyViewModel extends BaseViewModel {
    public String mAccountName;
    public int mCurrency;
    public boolean mEditMode;
    public AccountBalanceNotifyEntity mEntity;
    public boolean mIsCredit;

    public boolean canFreeUse() {
        return this.mEditMode || com.ledger.jz.core.db.h.n(AccountBalanceNotifyEntity.class).c(0L) < ((long) s5.a.q(1, -1));
    }

    public void delete() {
        if (this.mEditMode) {
            com.ledger.jz.core.db.h.n(AccountBalanceNotifyEntity.class).p(this.mEntity);
        }
    }

    public String getAccountName() {
        return this.mAccountName;
    }

    public int getCurrency() {
        return this.mCurrency;
    }

    public AccountBalanceNotifyEntity getEntity() {
        return this.mEntity;
    }

    public boolean isCredit() {
        return this.mIsCredit;
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }
    public void loadData() {
    }

    public void save() {
        com.ledger.jz.core.db.h.n(AccountBalanceNotifyEntity.class).j(this.mEntity);
    }
    public void setArguments(@NonNull Bundle bundle) {
        AccountEntity accountEntity;
        long j3 = bundle.getLong("init", -1L);
        if (j3 > 0 && (accountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(j3)) != null) {
            this.mAccountName = accountEntity.name;
            this.mIsCredit = accountEntity.type == 2;
            this.mCurrency = accountEntity.currency;
            AccountBalanceNotifyEntity accountBalanceNotifyEntity = (AccountBalanceNotifyEntity) com.ledger.jz.core.db.h.n(AccountBalanceNotifyEntity.class).d(j3);
            this.mEntity = accountBalanceNotifyEntity;
            if (accountBalanceNotifyEntity != null) {
                this.mEditMode = true;
                return;
            }
            AccountBalanceNotifyEntity accountBalanceNotifyEntity2 = new AccountBalanceNotifyEntity();
            this.mEntity = accountBalanceNotifyEntity2;
            accountBalanceNotifyEntity2.id = j3;
            accountBalanceNotifyEntity2.isGreater = this.mIsCredit;
        }
    }
}
