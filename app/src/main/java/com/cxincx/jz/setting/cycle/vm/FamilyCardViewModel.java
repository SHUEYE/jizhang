package com.cxincx.jz.setting.cycle.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.cycle.m;
import java.util.Calendar;
import java.util.Date;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class FamilyCardViewModel extends CycleEditViewModel {
    public AccountEntity mAccountEntity;
    public double mAmount;

    public void updateCycleEntity() {
        CycleDetailModel cycleDetailModel = new CycleDetailModel();
        DetailEntity detailEntity = new DetailEntity();
        detailEntity.time = new Date();
        detailEntity.from = 3;
        detailEntity.accountBook.setTarget(d.s().a());
        detailEntity.account.setTarget(this.mAccountEntity);
        AccountEntity accountEntity = this.mAccountEntity;
        int i10 = accountEntity == null ? d.s().a().currency : accountEntity.currency;
        detailEntity.currency = i10;
        detailEntity.C(this.mAmount, i10);
        detailEntity.detailType = 4;
        detailEntity.itemType.setTarget(h.t(d.s().a().id, "余额变更"));
        detailEntity.type.setTarget(h.u(d.s().a().id));
        cycleDetailModel.k(detailEntity, 0.0d, false, 0.0d);
        this.mCycleEntity.k(cycleDetailModel);
    }
    public CycleEntity createDefaultCycleEntity() {
        CycleEntity cycleEntity = new CycleEntity();
        cycleEntity.cycleType = 3;
        cycleEntity.type = 2;
        cycleEntity.bookId = d.c();
        long time = getTime(1);
        cycleEntity.startTime = time;
        cycleEntity.nextCreateTime = time;
        return cycleEntity;
    }

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }

    public long getAccountId() {
        AccountEntity accountEntity = this.mAccountEntity;
        if (accountEntity == null) {
            return -1L;
        }
        return accountEntity.id;
    }

    public double getAmount() {
        return this.mAmount;
    }

    public int getDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(getCycleEntity().startTime);
        return calendar.get(5);
    }

    public long getTime(int i10) {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(5) >= i10) {
            calendar.add(2, 1);
        }
        calendar.set(5, i10);
        return m.o(calendar.getTime()).getTime();
    }

    public long getTimeEveryDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        return m.o(calendar.getTime()).getTime();
    }

    public void setAccountEntity(AccountEntity accountEntity) {
        this.mAccountEntity = accountEntity;
        updateCycleEntity();
    }

    public void setAmount(double d) {
        this.mAmount = d;
        updateCycleEntity();
    }
    public void setArguments(@NonNull Bundle bundle) {
        CycleEntity cycleEntity;
        DetailEntity detailEntity;
        super.setArguments(bundle);
        if (!this.mEditMode || (cycleEntity = this.mCycleEntity) == null || (detailEntity = cycleEntity.detailEntity) == null) {
            return;
        }
        this.mAccountEntity = detailEntity.account.getTarget();
    }
}
