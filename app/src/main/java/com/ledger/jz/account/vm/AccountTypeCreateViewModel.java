package com.ledger.jz.account.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AccountGroupEntity;
import com.ledger.jz.entity.AccountGroupEntity_;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class AccountTypeCreateViewModel extends BaseViewModel {
    public AccountGroupEntity mEditEntity;

    public void addTag(String str, String str2) {
        AccountGroupEntity accountGroupEntity = this.mEditEntity;
        if (accountGroupEntity == null) {
            AccountGroupEntity accountGroupEntity2 = new AccountGroupEntity();
            QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountGroupEntity.class).l();
            Property<AccountGroupEntity> property = AccountGroupEntity_.id;
            queryBuilderL.order(property, 1);
            Query queryD = queryBuilderL.build();
            long jMax = Math.max(100L, queryD.property(property).max()) + 1;
            accountGroupEntity2.id = jMax;
            accountGroupEntity2.name = str;
            accountGroupEntity2.remark = str2;
            accountGroupEntity2.order = (int) jMax;
            queryD.close();
            com.ledger.jz.core.db.h.n(AccountGroupEntity.class).j(accountGroupEntity2);
        } else {
            accountGroupEntity.name = str;
            accountGroupEntity.remark = str2;
            com.ledger.jz.core.db.h.n(AccountGroupEntity.class).j(this.mEditEntity);
            da.e eVarB = da.e.b();
            AccountGroupEntity accountGroupEntity3 = this.mEditEntity;
            int i10 = (int) accountGroupEntity3.id;
            String str3 = accountGroupEntity3.name;
            z2.c cVar = new z2.c();
            cVar.f9568a = i10;
            cVar.f9569b = str3;
            eVarB.e(cVar);
        }
        da.e.b().e(new z2.d());
    }

    public AccountGroupEntity getEditEntity() {
        return this.mEditEntity;
    }

    public boolean isEditMode() {
        return this.mEditEntity != null;
    }
    public void loadData() {
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        if (j3 > 0) {
            this.mEditEntity = (AccountGroupEntity) com.ledger.jz.core.db.h.n(AccountGroupEntity.class).d(j3);
        }
    }

    public boolean verifyTagName(String str) {
        for (String str2 : BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.account_type_name)) {
            if (str.equals(str2)) {
                return false;
            }
        }
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountGroupEntity.class).l();
        queryBuilderL.equal(AccountGroupEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        AccountGroupEntity accountGroupEntity = this.mEditEntity;
        if (accountGroupEntity != null) {
            queryBuilderL.notEqual(AccountGroupEntity_.id, accountGroupEntity.id);
        }
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() == 0;
        queryD.close();
        return z4;
    }
}
