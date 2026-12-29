package com.cxincx.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.bx.vm.BxParams;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PreIncomeConfirmViewModel extends BaseViewModel {
    public AccountEntity mAccountEntity;
    public Date mDate = new Date();
    public long[] mIds;
    public List<DetailEntity> mList;
    public BxParams mParams;
    public boolean mPreSpeeding;
    public double mSumAmount;

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }

    public Date getDate() {
        return this.mDate;
    }

    public long[] getIds() {
        return this.mIds;
    }

    public List<DetailEntity> getList() {
        return this.mList;
    }

    public BxParams getParams() {
        return this.mParams;
    }

    public double getSumAmount() {
        return this.mSumAmount;
    }

    public boolean isPreSpeeding() {
        return this.mPreSpeeding;
    }
    public void loadData() {
    }

    public void save(double d, boolean z4) {
        if (k0.a.C(this.mList)) {
            com.cxincx.jz.core.db.h.I(new m(this, z4, d));
            com.cxincx.jz.core.db.m.h();
        }
    }

    public void setAccountEntity(AccountEntity accountEntity) {
        this.mAccountEntity = accountEntity;
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mIds = bundle.getLongArray("init");
        this.mPreSpeeding = bundle.getBoolean("init2");
        BxParams bxParams = (BxParams) bundle.getParcelable(AutoWidget.INIT_AUTO_DATA);
        this.mParams = bxParams;
        if (bxParams != null) {
            this.mDate = bxParams.c;
        }
        long[] jArr = this.mIds;
        if (jArr == null || jArr.length == 0) {
            return;
        }
        this.mSumAmount = 0.0d;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.in(DetailEntity_.id, this.mIds);
        queryBuilderL.order(DetailEntity_.time, 0);
        Query queryD = queryBuilderL.build();
        this.mList = queryD.find();
        queryD.close();
        if (k0.a.C(this.mList)) {
            this.mAccountEntity = this.mList.get(0).account.getTarget();
            for (DetailEntity detailEntity : this.mList) {
                this.mSumAmount = detailEntity.h() + this.mSumAmount;
            }
        }
        BxParams bxParams2 = this.mParams;
        if (bxParams2 != null) {
            this.mSumAmount = bxParams2.f2142a;
            if (bxParams2.f2143b > 0) {
                this.mAccountEntity = (AccountEntity) com.cxincx.jz.core.db.h.n(AccountEntity.class).d(this.mParams.f2143b);
            }
        }
    }

    public void setDate(Date date) {
        this.mDate = date;
    }
}
