package com.cxincx.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRefundListViewModel extends BaseViewModel {
    public long mAccountId;
    public int mCurrency;
    public DetailEntity mDetailEntity;
    public double mMax;
    public ArrayList<DetailRefundModel> mRefundModels;
    public boolean mSaveDb;
    public double mSum;
    public double mSum2BaseCurrency;
    public int mType;

    public void save() {
        DetailEntity detailEntity;
        if (!this.mSaveDb || (detailEntity = this.mDetailEntity) == null) {
            return;
        }
        detailEntity.refundCurrencyAmount = com.cxincx.jz.core.util.d.A(this.mSum);
        this.mDetailEntity.refundAmount = com.cxincx.jz.core.util.d.A(this.mSum2BaseCurrency);
        DetailEntity detailEntity2 = this.mDetailEntity;
        detailEntity2.refundList = this.mRefundModels;
        com.cxincx.jz.core.db.m.j(detailEntity2, 0.0d, false, 0.0d, true);
    }

    public void updateData() {
        AccountEntity accountEntity;
        this.mSum = 0.0d;
        this.mSum2BaseCurrency = 0.0d;
        if (k0.a.C(this.mRefundModels)) {
            Collections.sort(this.mRefundModels, new com.airbnb.lottie.parser.moshi.c(5));
            for (DetailRefundModel detailRefundModel : this.mRefundModels) {
                this.mSum += detailRefundModel.f1567b;
                this.mSum2BaseCurrency += detailRefundModel.f1572j;
                if (detailRefundModel.d <= 0 || (accountEntity = (AccountEntity) com.cxincx.jz.core.db.h.n(AccountEntity.class).d(detailRefundModel.d)) == null) {
                    detailRefundModel.g = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_no_exist);
                } else {
                    detailRefundModel.g = accountEntity.name;
                }
            }
        }
    }

    public void add(List<DetailRefundModel> list) {
        if (this.mRefundModels == null) {
            this.mRefundModels = new ArrayList<>();
        }
        this.mRefundModels.addAll(list);
        updateData();
        save();
    }

    public boolean canFreeUse() {
        return this.mType == 1 && com.cxincx.jz.core.state.d.s().irc < s5.a.p();
    }

    public void change(int i10, DetailRefundModel detailRefundModel) {
        ArrayList<DetailRefundModel> arrayList = this.mRefundModels;
        if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
            return;
        }
        if (detailRefundModel.f1567b == 0.0d) {
            remove(i10);
            return;
        }
        this.mRefundModels.set(i10, detailRefundModel);
        updateData();
        save();
    }

    public long getAccountId() {
        return this.mAccountId;
    }

    public int getCurrency() {
        return this.mCurrency;
    }

    public double getMax() {
        return this.mMax;
    }

    public ArrayList<DetailRefundModel> getRefundModels() {
        return this.mRefundModels;
    }

    public double getSum() {
        return this.mSum;
    }

    public int getType() {
        return this.mType;
    }
    public void loadData() {
    }

    public void remove(int i10) {
        ArrayList<DetailRefundModel> arrayList = this.mRefundModels;
        if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
            return;
        }
        this.mRefundModels.remove(i10);
        this.mSum = 0.0d;
        this.mSum2BaseCurrency = 0.0d;
        for (DetailRefundModel detailRefundModel : this.mRefundModels) {
            this.mSum += detailRefundModel.f1567b;
            this.mSum2BaseCurrency += detailRefundModel.f1572j;
        }
        save();
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mRefundModels = bundle.getParcelableArrayList("init");
        this.mMax = bundle.getDouble("init2");
        this.mAccountId = bundle.getLong("init3");
        this.mCurrency = bundle.getInt("init4");
        this.mType = bundle.getInt("init5");
        boolean z4 = bundle.getBoolean("init6");
        this.mSaveDb = z4;
        if (z4) {
            long j3 = bundle.getLong("init7", -1L);
            if (j3 > 0) {
                this.mDetailEntity = (DetailEntity) com.cxincx.jz.core.db.h.n(DetailEntity.class).d(j3);
            }
        }
        updateData();
    }
}
