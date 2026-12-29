package com.ledger.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.detail.search.vm.RefundParams;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.AutoWidget;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRefundViewModel extends BaseViewModel {
    public double mAccountAmount;
    public AccountEntity mAccountEntity;
    public Date mDate;
    public long mDetailEntityId;
    public DetailRefundModel mDetailRefundModel;
    public boolean mEditMode;
    public RefundParams mRefundParams;
    public boolean mRememberAccount;
    public boolean mSaveDb;
    public int mType;

    public double getAccountAmount() {
        return this.mAccountAmount;
    }

    public int getAccountCurrency() {
        AccountEntity accountEntity = this.mAccountEntity;
        return accountEntity == null ? getCurrency() : accountEntity.currency;
    }

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }

    public double getAmount() {
        RefundParams refundParams = this.mRefundParams;
        if (refundParams != null) {
            return refundParams.f1476b;
        }
        DetailRefundModel detailRefundModel = this.mDetailRefundModel;
        if (detailRefundModel == null) {
            return 0.0d;
        }
        return detailRefundModel.f1567b;
    }

    public int getCurrency() {
        DetailRefundModel detailRefundModel = this.mDetailRefundModel;
        if (detailRefundModel == null) {
            return 0;
        }
        return detailRefundModel.f1569f;
    }

    public Date getDate() {
        if (this.mDate == null) {
            this.mDate = new Date();
        }
        return this.mDate;
    }

    public int getDetailType() {
        return this.mType;
    }

    public double getMaxAmount() {
        DetailRefundModel detailRefundModel = this.mDetailRefundModel;
        if (detailRefundModel == null) {
            return 0.0d;
        }
        return detailRefundModel.f1566a;
    }

    public RefundParams getRefundParams() {
        return this.mRefundParams;
    }

    public String getRemark() {
        RefundParams refundParams = this.mRefundParams;
        if (refundParams != null) {
            return refundParams.d;
        }
        DetailRefundModel detailRefundModel = this.mDetailRefundModel;
        if (detailRefundModel == null) {
            return null;
        }
        return detailRefundModel.f1568e;
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }

    public boolean isIncomeType() {
        return this.mType == 1;
    }

    public boolean isRememberAccount() {
        return this.mRememberAccount;
    }

    public boolean isSaveDb() {
        return this.mSaveDb;
    }
    public void loadData() {
    }

    public void save(DetailRefundModel detailRefundModel) {
        DetailEntity detailEntity;
        if (this.mDetailEntityId <= 0 || (detailEntity = (DetailEntity) com.ledger.jz.core.db.h.n(DetailEntity.class).d(this.mDetailEntityId)) == null) {
            return;
        }
        detailEntity.refundCurrencyAmount = com.ledger.jz.core.util.d.A(detailRefundModel.f1567b);
        detailEntity.refundAmount = detailRefundModel.f1572j;
        ArrayList arrayList = new ArrayList(1);
        detailEntity.refundList = arrayList;
        arrayList.add(detailRefundModel);
        detailEntity.memberAmount = null;
        com.ledger.jz.core.db.m.j(detailEntity, 0.0d, false, 0.0d, true);
    }

    public void setAccountAmount(double d) {
        this.mAccountAmount = d;
    }

    public void setAccountEntity(AccountEntity accountEntity) {
        this.mAccountEntity = accountEntity;
    }
    public void setArguments(@NonNull Bundle bundle) {
        RefundParams refundParams;
        List<Long> list;
        this.mRefundParams = (RefundParams) bundle.getParcelable(AutoWidget.INIT_AUTO_DATA);
        this.mDetailRefundModel = (DetailRefundModel) bundle.getParcelable("init");
        this.mEditMode = bundle.getBoolean("init2");
        this.mType = bundle.getInt("init3");
        boolean z4 = bundle.getBoolean("init4");
        this.mSaveDb = z4;
        if (z4) {
            this.mDetailEntityId = bundle.getLong("init5", -1L);
        }
        if (this.mDetailRefundModel == null) {
            return;
        }
        if (!this.mEditMode) {
            long j3 = Long.parseLong(AppConfigEntity.c(isIncomeType() ? "refund_account_income" : "refund_account_speeding", String.valueOf(0L)));
            if (j3 > 0) {
                AccountEntity accountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(j3);
                this.mAccountEntity = accountEntity;
                this.mRememberAccount = true;
                if (accountEntity != null && (accountEntity.isDelete || ((list = accountEntity.books) != null && !list.contains(Long.valueOf(com.ledger.jz.core.state.d.s().a().id))))) {
                    this.mAccountEntity = null;
                    this.mRememberAccount = false;
                }
            }
        }
        if (this.mAccountEntity == null && (refundParams = this.mRefundParams) != null && refundParams.f1477e > 0) {
            this.mAccountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(this.mRefundParams.f1477e);
        }
        if (this.mAccountEntity == null && this.mDetailRefundModel.d > 0) {
            this.mAccountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(this.mDetailRefundModel.d);
        }
        RefundParams refundParams2 = this.mRefundParams;
        if (refundParams2 != null) {
            this.mDate = refundParams2.c;
        } else {
            this.mDate = new Date(this.mDetailRefundModel.c);
        }
        double d = this.mDetailRefundModel.f1571i;
        this.mAccountAmount = d;
        if (d == 0.0d) {
            updateAccountAmount(getAmount());
        }
    }

    public void setDate(Date date) {
        this.mDate = date;
    }

    public void updateAccountAmount(double d) {
        AccountEntity accountEntity = this.mAccountEntity;
        if (accountEntity == null || accountEntity.currency == getCurrency()) {
            this.mAccountAmount = 0.0d;
        } else {
            this.mAccountAmount = com.ledger.jz.setting.currency.c.b(d, getCurrency(), this.mAccountEntity.currency);
        }
    }
}
