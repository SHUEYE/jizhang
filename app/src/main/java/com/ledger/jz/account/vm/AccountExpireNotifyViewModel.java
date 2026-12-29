package com.ledger.jz.account.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class AccountExpireNotifyViewModel extends BaseViewModel {
    public AccountEntity mEntity;

    public boolean canFreeUse() {
        if (this.mEntity.expireDate == null) {
            return true;
        }
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.notEqual(AccountEntity_.id, this.mEntity.id);
        queryBuilderL.notEqual(AccountEntity_.deleteState, 2L);
        queryBuilderL.greater(AccountEntity_.expireDate, new Date(0L));
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() < ((long) s5.a.q(1, -1));
        queryD.close();
        return z4;
    }

    public AccountEntity getEntity() {
        return this.mEntity;
    }

    public int getExpireTextIndex() {
        return this.mEntity.expireShowOnly ? 1 : 0;
    }
    public void loadData() {
    }

    public void save() {
        com.ledger.jz.core.db.h.n(AccountEntity.class).j(this.mEntity);
        da.e.b().e(new z2.e());
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        if (j3 <= 0) {
            return;
        }
        this.mEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(j3);
    }
}
