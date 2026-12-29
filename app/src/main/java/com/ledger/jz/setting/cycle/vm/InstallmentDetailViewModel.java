package com.ledger.jz.setting.cycle.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.utils.b;
import da.e;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import com.ledger.jz.core.util.d;

/* JADX INFO: loaded from: classes3.dex */
public class InstallmentDetailViewModel extends BaseViewModel {
    public int mAddCount;
    public CycleEntity mCycleEntity;
    public long mCycleId;
    public boolean mEditMode;
    public double mLastAmount;
    public double mLastFee;
    public double mLastHandlingFee;
    public List<InstallmentModel> mList;
    public boolean mPreview;
    public boolean mRepay;
    public double mSumAmount;
    public double mSumFee;

    public static ArrayList<InstallmentModel> genInstallmentDetail(CycleEntity cycleEntity) {
        double d;
        double d7;
        double dDoubleValue;
        CycleEntity.CustomItem next;
        double d10;
        CycleEntity cycleEntity2 = cycleEntity;
        if (cycleEntity2.detailEntity == null) {
            return null;
        }
        ArrayList<InstallmentModel> arrayList = new ArrayList<>(cycleEntity2.executeCount);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(cycleEntity2.startTime);
        int i10 = calendar.get(5);
        int i11 = cycleEntity2.recentType;
        int i12 = 1;
        RoundingMode roundingMode = (i11 == 0 || i11 == 1) ? RoundingMode.DOWN : RoundingMode.HALF_UP;
        double d11 = cycleEntity2.detailEntity.currencyAmount;
        int i13 = 2;
        double dDoubleValue2 = BigDecimal.valueOf(com.ledger.jz.core.util.d.g(d11, cycleEntity2.executeCount)).setScale(2, roundingMode).doubleValue();
        int i14 = cycleEntity2.executeCount;
        double d12 = d11 - (((double) i14) * dDoubleValue2);
        if (d12 != 0.0d) {
            int i15 = cycleEntity2.recentType;
            if (i15 == 0 || i15 == 2) {
                d = d12 + dDoubleValue2;
                d7 = dDoubleValue2;
            } else {
                d7 = d12 + dDoubleValue2;
                d = dDoubleValue2;
            }
        } else {
            d = dDoubleValue2;
            d7 = d;
        }
        double d13 = 0.0d;
        double d14 = cycleEntity2.handleFee;
        if (d14 <= 0.0d) {
            dDoubleValue = 0.0d;
            d14 = 0.0d;
        } else if (cycleEntity2.handleFeeType == 0) {
            dDoubleValue = BigDecimal.valueOf(com.ledger.jz.core.util.d.g(d14, i14)).setScale(2, roundingMode).doubleValue();
            double d15 = cycleEntity2.handleFee - (((double) cycleEntity2.executeCount) * dDoubleValue);
            if (d15 != 0.0d) {
                int i16 = cycleEntity2.recentType;
                if (i16 == 0 || i16 == 2) {
                    d14 = d15 + dDoubleValue;
                    d10 = dDoubleValue;
                } else {
                    d10 = d15 + dDoubleValue;
                    d14 = dDoubleValue;
                }
            } else {
                d10 = dDoubleValue;
                d14 = d10;
            }
            d13 = d10;
        } else {
            dDoubleValue = 0.0d;
        }
        int i17 = 0;
        while (i17 < cycleEntity2.executeCount) {
            InstallmentModel installmentModel = new InstallmentModel();
            installmentModel.f2218a = calendar.getTime();
            installmentModel.d = cycleEntity2.detailEntity.currency;
            calendar.add(i13, i12);
            int i18 = i12;
            int i19 = i10;
            calendar.set(5, Math.min(i19, calendar.getActualMaximum(5)));
            if (i17 == 0) {
                installmentModel.f2219b = com.ledger.jz.core.util.d.A(d);
                installmentModel.c = com.ledger.jz.core.util.d.A(d14);
            } else if (i17 == cycleEntity2.executeCount - 1) {
                installmentModel.f2219b = com.ledger.jz.core.util.d.A(d7);
                installmentModel.c = com.ledger.jz.core.util.d.A(d13);
            } else {
                installmentModel.f2219b = com.ledger.jz.core.util.d.A(dDoubleValue2);
                installmentModel.c = com.ledger.jz.core.util.d.A(dDoubleValue);
            }
            CycleEntity.CustomData customData = cycleEntity2.customList;
            if (customData != null && !k0.a.B(customData.list)) {
                Iterator<CycleEntity.CustomItem> it = cycleEntity2.customList.list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (next.index != i17);
            } else {
                next = null;
                break;
            }
            installmentModel.f2220e = next;
            arrayList.add(installmentModel);
            i17++;
            cycleEntity2 = cycleEntity;
            i10 = i19;
            i12 = i18;
            i13 = 2;
        }
        return arrayList;
    }

    public int getAddCount() {
        return this.mAddCount;
    }

    public CycleEntity getCycleEntity() {
        return this.mCycleEntity;
    }

    public long getCycleId() {
        return this.mCycleId;
    }

    public double getLastFee() {
        return this.mLastFee;
    }

    public List<InstallmentModel> getList() {
        return this.mList;
    }

    public CycleEntity.CustomData getResult() {
        ArrayList<CycleEntity.CustomItem> arrayList = new ArrayList<>();
        for (InstallmentModel installmentModel : this.mList) {
            CycleEntity.CustomItem customItem = installmentModel.f2220e;
            if (customItem != null && (customItem.amount != installmentModel.f2219b || customItem.fee != installmentModel.c)) {
                arrayList.add(customItem);
            }
        }
        if (k0.a.B(arrayList)) {
            return null;
        }
        CycleEntity.CustomData customData = new CycleEntity.CustomData();
        customData.list = arrayList;
        return customData;
    }

    public String getTitle() {
        double dK;
        double dL;
        double dL2;
        char c;
        char c10 = 1;
        List<InstallmentModel> list = this.mList;
        boolean z4 = false;
        double d = 0.0d;
        if (list != null) {
            int size = list.size();
            dK = 0.0d;
            dL = 0.0d;
            for (int i10 = 0; i10 < size; i10++) {
                InstallmentModel installmentModel = this.mList.get(i10);
                dK += installmentModel.k();
                dL += installmentModel.l();
            }
        } else {
            dK = 0.0d;
            dL = 0.0d;
        }
        double d7 = dK + dL;
        String string = BaseApplication.f1092a.getString(com.ledger.jz.R.string.cycle_installment_item_header, b.e(d7), b.e(dK), b.e(dL));
        if (isPreview()) {
            return string;
        }
        List<InstallmentModel> list2 = this.mList;
        if (list2 != null) {
            int size2 = list2.size();
            int i11 = 0;
            dL2 = 0.0d;
            while (true) {
                c = c10;
                if (i11 >= size2) {
                    break;
                }
                InstallmentModel installmentModel2 = this.mList.get(i11);
                boolean z7 = z4;
                if (i11 >= this.mCycleEntity.addCount) {
                    double dK2 = installmentModel2.k() + d;
                    dL2 = installmentModel2.l() + dL2;
                    d = dK2;
                }
                i11++;
                c10 = c;
                z4 = z7;
            }
        } else {
            dL2 = 0.0d;
            c = 1;
        }
        boolean z10 = z4;
        this.mLastFee = com.ledger.jz.core.util.d.A(d + dL2);
        this.mLastAmount = com.ledger.jz.core.util.d.A(d);
        this.mLastHandlingFee = com.ledger.jz.core.util.d.A(dL2);
        StringBuilder sbW = f.w(string, "\n\n");
        BaseApplication baseApplication = BaseApplication.f1092a;
        int i12 = com.ledger.jz.R.string.cycle_installment_item_header3;
        String strE = b.e(d7 - this.mLastFee);
        String strE2 = b.e(dK - d);
        String strE3 = b.e(dL - dL2);
        Object[] objArr = new Object[3];
        objArr[z10 ? 1 : 0] = strE;
        objArr[c] = strE2;
        objArr[2] = strE3;
        sbW.append(baseApplication.getString(i12, objArr));
        StringBuilder sbW2 = f.w(sbW.toString(), "\n\n");
        BaseApplication baseApplication2 = BaseApplication.f1092a;
        int i13 = com.ledger.jz.R.string.cycle_installment_item_header2;
        String strE4 = b.e(this.mLastFee);
        String strE5 = b.e(d);
        String strE6 = b.e(dL2);
        Object[] objArr2 = new Object[3];
        objArr2[z10 ? 1 : 0] = strE4;
        objArr2[c] = strE5;
        objArr2[2] = strE6;
        sbW2.append(baseApplication2.getString(i13, objArr2));
        return sbW2.toString();
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }

    public boolean isPreview() {
        return this.mPreview;
    }

    public boolean isRepay() {
        return this.mRepay;
    }
    public void loadData() {
    }

    public void repay() {
        CycleEntity cycleEntity = this.mCycleEntity;
        DetailEntity detailEntity = cycleEntity.detailEntity;
        if (detailEntity == null || DetailCreateActivityViewModel.verifyDetailEntity(detailEntity) != null) {
            cycleEntity.error = true;
        } else {
            cycleEntity.detailEntity.time = new Date();
            DetailEntity detailEntity2 = cycleEntity.detailEntity;
            detailEntity2.from = 3;
            detailEntity2.cycleId = cycleEntity.id;
            int i10 = cycleEntity.addCount + 1;
            detailEntity2.installment = i10;
            if (i10 > 1) {
                detailEntity2.preferentialAmount = 0.0d;
            }
            if (this.mLastAmount > 0.0d) {
                String str = isRepay() ? "[分期提前结清] 账单分期本金入账" : "[分期提前结清] 消费分期本金入账";
                DetailEntity detailEntity3 = cycleEntity.detailEntity;
                if (detailEntity3.remark == null) {
                    detailEntity3.remark = str;
                } else {
                    StringBuilder sbW = f.w(str, " ");
                    sbW.append(cycleEntity.detailEntity.remark);
                    detailEntity3.remark = sbW.toString();
                }
                if (isRepay()) {
                    DetailEntity detailEntity4 = cycleEntity.detailEntity;
                    detailEntity4.C(-this.mLastAmount, detailEntity4.currency);
                    cycleEntity.detailEntity.A();
                } else {
                    DetailEntity detailEntity5 = cycleEntity.detailEntity;
                    detailEntity5.C(this.mLastAmount, detailEntity5.currency);
                    m.j(cycleEntity.detailEntity, 0.0d, false, 0.0d, false);
                }
            }
            if (this.mLastHandlingFee > 0.0d) {
                com.ledger.jz.setting.cycle.m.x(this.mLastHandlingFee, isRepay() ? "[分期提前结清] 账单分期手续费入账" : "[分期提前结清] 消费分期手续费入账", cycleEntity.detailEntity, true ^ isRepay());
            }
        }
        CycleEntity cycleEntity2 = this.mCycleEntity;
        cycleEntity2.addCount = cycleEntity2.executeCount;
        h.n(CycleEntity.class).j(this.mCycleEntity);
        e.b().e(new o4.a());
        m.h();
    }

    public void resetAmount() {
        List<InstallmentModel> list = this.mList;
        if (list != null) {
            Iterator<InstallmentModel> it = list.iterator();
            while (it.hasNext()) {
                it.next().f2220e = null;
            }
        }
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init2", -1L);
        this.mCycleId = j3;
        if (j3 <= 0) {
            this.mPreview = true;
            this.mList = bundle.getParcelableArrayList("init");
            this.mAddCount = bundle.getInt("init3");
            this.mSumAmount = bundle.getDouble("init5");
            this.mSumFee = bundle.getDouble("init6");
            this.mEditMode = bundle.getBoolean("init7");
            this.mRepay = bundle.getBoolean("init8");
            return;
        }
        this.mPreview = false;
        CycleEntity cycleEntity = (CycleEntity) h.n(CycleEntity.class).d(this.mCycleId);
        this.mCycleEntity = cycleEntity;
        if (cycleEntity == null) {
            return;
        }
        this.mRepay = cycleEntity.h();
        this.mCycleEntity.j();
        this.mList = genInstallmentDetail(this.mCycleEntity);
        CycleEntity cycleEntity2 = this.mCycleEntity;
        this.mAddCount = cycleEntity2.addCount;
        DetailEntity detailEntity = cycleEntity2.detailEntity;
        if (detailEntity != null) {
            this.mSumAmount = detailEntity.h();
        }
        this.mSumFee = this.mCycleEntity.handleFee;
    }

    public void updateList() {
        if (this.mCycleId > 0) {
            CycleEntity cycleEntity = (CycleEntity) h.n(CycleEntity.class).d(this.mCycleId);
            this.mCycleEntity = cycleEntity;
            if (cycleEntity == null) {
                return;
            }
            cycleEntity.j();
            this.mList = genInstallmentDetail(this.mCycleEntity);
            this.mAddCount = this.mCycleEntity.addCount;
        }
    }

    public String verifyResult() {
        double d;
        List<InstallmentModel> list = this.mList;
        double dK = 0.0d;
        if (list != null) {
            int size = list.size();
            double dL = 0.0d;
            for (int i10 = 0; i10 < size; i10++) {
                InstallmentModel installmentModel = this.mList.get(i10);
                dK += installmentModel.k();
                dL += installmentModel.l();
            }
            double d7 = dL;
            d = dK;
            dK = d7;
        } else {
            d = 0.0d;
        }
        if (com.ledger.jz.core.util.d.A(this.mSumFee) == com.ledger.jz.core.util.d.A(dK) && com.ledger.jz.core.util.d.A(this.mSumAmount) == com.ledger.jz.core.util.d.A(d)) {
            return null;
        }
        return getString(com.ledger.jz.R.string.cycle_installment_edit_tip_amount, b.e(d + dK), b.e(d), b.e(dK), b.e(this.mSumAmount + this.mSumFee), b.e(this.mSumAmount), b.e(this.mSumFee));
    }
}
