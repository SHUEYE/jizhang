package com.cxincx.jz.account.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.CreditManageFeeEntity;
import com.cxincx.jz.entity.CreditManageFeeEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class CreditManageFeeViewModel extends BaseViewModel {
    public boolean mEditMode;
    public CreditManageFeeEntity mEntity;

    public boolean canFreeUse() {
        if (this.mEditMode) {
            return true;
        }
        Query queryD = com.cxincx.jz.core.db.h.n(CreditManageFeeEntity.class).l().build();
        boolean z4 = queryD.count() < ((long) s5.a.q(1, -1));
        queryD.close();
        return z4;
    }

    public void delete() {
        if (this.mEditMode) {
            com.cxincx.jz.core.db.h.n(CreditManageFeeEntity.class).p(this.mEntity);
            da.e.b().e(new z2.f());
        }
    }

    public CreditManageFeeEntity getEntity() {
        return this.mEntity;
    }

    public String getValue() {
        CreditManageFeeEntity creditManageFeeEntity = this.mEntity;
        int i10 = creditManageFeeEntity.type;
        if (i10 == 0) {
            return getString(com.cxincx.jz.R.string.credit_fee_sum_count_value, Integer.valueOf((int) creditManageFeeEntity.value));
        }
        return i10 == 2 ? getString(com.cxincx.jz.R.string.credit_fee_sum_month_value, Integer.valueOf((int) creditManageFeeEntity.value)) : com.cxincx.jz.utils.b.e(creditManageFeeEntity.value);
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }
    public void loadData() {
    }

    public void save() {
        com.cxincx.jz.core.db.h.n(CreditManageFeeEntity.class).j(this.mEntity);
        da.e.b().e(new z2.f());
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(CreditManageFeeEntity.class).l();
        queryBuilderL.equal(CreditManageFeeEntity_.accountId, j3);
        Query queryD = queryBuilderL.build();
        CreditManageFeeEntity creditManageFeeEntity = (CreditManageFeeEntity) queryD.findFirst();
        queryD.close();
        this.mEntity = creditManageFeeEntity;
        if (creditManageFeeEntity != null) {
            this.mEditMode = true;
            return;
        }
        CreditManageFeeEntity creditManageFeeEntity2 = new CreditManageFeeEntity();
        this.mEntity = creditManageFeeEntity2;
        creditManageFeeEntity2.accountId = j3;
        creditManageFeeEntity2.startTime = new Date();
        CreditManageFeeEntity creditManageFeeEntity3 = this.mEntity;
        creditManageFeeEntity3.type = 0;
        creditManageFeeEntity3.value = 6.0d;
    }

    public void setType(int i10) {
        CreditManageFeeEntity creditManageFeeEntity = this.mEntity;
        creditManageFeeEntity.type = i10;
        creditManageFeeEntity.value = i10 == 1 ? 3000.0d : 6.0d;
    }
}
