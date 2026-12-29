package com.ledger.jz.setting.cycle.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.CycleEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Date;
import java.util.List;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class InstallmentCreateViewModel extends CycleEditViewModel {
    public AccountEntity mAccountEntity;
    public double mAmount;
    public long mInitDetailId = -1;
    public boolean mRepay;

    public int getLastCycleCount() {
        QueryBuilder queryBuilderL = h.n(CycleEntity.class).l();
        queryBuilderL.equal(CycleEntity_.cycleType, this.mRepay ? 2L : 1L);
        queryBuilderL.order(CycleEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        CycleEntity cycleEntity = (CycleEntity) queryD.findFirst();
        queryD.close();
        if (cycleEntity == null) {
            return 12;
        }
        return cycleEntity.executeCount;
    }

    public void updateRepayEntity() {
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
        detailEntity.itemType.setTarget(h.t(d.s().a().id, "账单分期"));
        detailEntity.type.setTarget(h.u(d.s().a().id));
        cycleDetailModel.k(detailEntity, 0.0d, false, 0.0d);
        this.mCycleEntity.k(cycleDetailModel);
    }

    public void deleteInitDetailEntity() {
        if (this.mInitDetailId > 0) {
            h.n(DetailEntity.class).o(this.mInitDetailId);
            m.h();
        }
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
    public CycleEntity getCycleEntity() {
        if (this.mCycleEntity == null) {
            CycleEntity cycleEntity = new CycleEntity();
            this.mCycleEntity = cycleEntity;
            cycleEntity.executeCount = getLastCycleCount();
            CycleEntity cycleEntity2 = this.mCycleEntity;
            cycleEntity2.endMode = 2;
            cycleEntity2.cycleType = this.mRepay ? 2 : 1;
        }
        return this.mCycleEntity;
    }
    public void save() {
        if (this.mEditMode) {
            QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
            queryBuilderL.equal(DetailEntity_.from, 3L);
            queryBuilderL.equal(DetailEntity_.cycleId, this.mCycleEntity.id);
            queryBuilderL.greater(DetailEntity_.installment, this.mCycleEntity.addCount);
            Query queryD = queryBuilderL.build();
            List listR = queryD.find();
            queryD.close();
            if (k0.a.C(listR)) {
                h.n(DetailEntity.class).q(listR);
            }
            CycleEntity cycleEntity = this.mCycleEntity;
            cycleEntity.nextCreateTime = cycleEntity.startTime;
        }
        super.save();
        m.h();
    }

    public void setAccountEntity(AccountEntity accountEntity) {
        this.mAccountEntity = accountEntity;
        updateRepayEntity();
    }

    public void setAmount(double d) {
        this.mAmount = d;
        updateRepayEntity();
    }
    public void setArguments(@NonNull Bundle bundle) {
        DetailEntity detailEntity;
        DetailEntity detailEntity2;
        super.setArguments(bundle);
        this.mRepay = bundle.getBoolean("init4");
        if (this.mEditMode) {
            CycleEntity cycleEntity = this.mCycleEntity;
            if (cycleEntity != null && (detailEntity = cycleEntity.detailEntity) != null) {
                this.mAccountEntity = detailEntity.account.getTarget();
            }
        } else {
            this.mCycleEntity.executeCount = getLastCycleCount();
            CycleEntity cycleEntity2 = this.mCycleEntity;
            cycleEntity2.endMode = 2;
            cycleEntity2.cycleType = this.mRepay ? 2 : 1;
            long j3 = bundle.getLong("init2", -1L);
            if (j3 > 0) {
                this.mAccountEntity = (AccountEntity) h.n(AccountEntity.class).d(j3);
            }
        }
        long j4 = bundle.getLong("init3", -1L);
        this.mInitDetailId = j4;
        if (j4 <= 0 || (detailEntity2 = (DetailEntity) h.n(DetailEntity.class).d(this.mInitDetailId)) == null) {
            return;
        }
        CycleDetailModel cycleDetailModel = new CycleDetailModel();
        cycleDetailModel.k(detailEntity2, 0.0d, false, 0.0d);
        this.mCycleEntity.k(cycleDetailModel);
    }
}
