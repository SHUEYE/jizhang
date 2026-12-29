package com.ledger.jz.account.vm;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.vm.DetailPhotoModel;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.LocationEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.TagEntity;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountDetailCheckViewModel extends BaseViewModel {
    public AccountEntity mAccountEntity;
    public double mBalance = 0.0d;
    public int mCurrentMode = 0;
    public final MutableLiveData<List<DetailEntity>> mDetailList = new MutableLiveData<>();
    public DetailFilterModel mFilterModel;
    public boolean mUse;

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }

    public double getBalance() {
        return this.mBalance;
    }

    public int getCurrentMode() {
        return this.mCurrentMode;
    }

    public MutableLiveData<List<DetailEntity>> getDetailList() {
        return this.mDetailList;
    }

    public DetailFilterModel getFilterModel() {
        return this.mFilterModel;
    }

    public List<DetailEntity> getList() {
        boolean z4;
        boolean zB;
        DetailPhotoModel detailPhotoModel;
        int i10;
        List<DetailEntity> value = this.mDetailList.getValue();
        if (k0.a.B(value)) {
            return value;
        }
        if (this.mFilterModel != null) {
            ArrayList arrayList = new ArrayList();
            int i11 = -1;
            for (DetailEntity detailEntity : value) {
                DetailFilterModel detailFilterModel = this.mFilterModel;
                double d = detailFilterModel.c;
                if (d != -1.0d || detailFilterModel.d != -1.0d) {
                    double d7 = detailFilterModel.d;
                    if (d7 == -1.0d) {
                        d7 = Double.MAX_VALUE;
                    }
                    double d10 = detailEntity.amount;
                    if (d10 < d || d10 > d7) {
                    }
                }
                Date date = detailFilterModel.f1455a;
                if (date != null || detailFilterModel.f1456b != null) {
                    if (date == null) {
                        if (detailEntity.time.getTime() > this.mFilterModel.f1456b.getTime()) {
                        }
                    } else if (detailFilterModel.f1456b == null) {
                        if (detailEntity.time.getTime() < this.mFilterModel.f1455a.getTime()) {
                        }
                    } else if (detailEntity.time.getTime() < this.mFilterModel.f1455a.getTime() || detailEntity.time.getTime() > this.mFilterModel.f1456b.getTime()) {
                    }
                }
                int[] iArr = this.mFilterModel.g;
                if (iArr == null || k0.a.z(iArr, detailEntity.from)) {
                    int[] iArr2 = this.mFilterModel.f1464m;
                    if (iArr2 == null || k0.a.z(iArr2, detailEntity.bx)) {
                        long[] jArr = this.mFilterModel.f1459h;
                        if (jArr == null || k0.a.A(jArr, detailEntity.itemType.getTargetId())) {
                            int[] iArr3 = this.mFilterModel.f1465n;
                            if (iArr3 == null || k0.a.z(iArr3, detailEntity.currency)) {
                                if (this.mFilterModel.f1463l != null) {
                                    if (!k0.a.A(this.mFilterModel.f1463l, detailEntity.shop.getTarget() == null ? 0L : detailEntity.shop.getTarget().id)) {
                                    }
                                }
                                int[] iArr4 = this.mFilterModel.f1468q;
                                if (iArr4 != null) {
                                    if (k0.a.z(iArr4, detailEntity.isReimbursement ? 2 : 1) && ((i10 = detailEntity.detailType) == 0 || i10 == 1)) {
                                    }
                                }
                                DetailFilterModel detailFilterModel2 = this.mFilterModel;
                                if (!detailFilterModel2.f1466o || detailEntity.refundAmount > 0.0d) {
                                    if (!detailFilterModel2.f1474x || ((detailPhotoModel = detailEntity.photo) != null && !k0.a.B(detailPhotoModel.f1543s))) {
                                        DetailFilterModel detailFilterModel3 = this.mFilterModel;
                                        if (detailFilterModel3.f1467p) {
                                            if (detailEntity.preferentialAmount <= 0.0d) {
                                                i11 = 0;
                                            } else {
                                                i11 = 0;
                                            }
                                        }
                                        if (detailFilterModel3.f1469r) {
                                            int i12 = detailEntity.detailType;
                                            if (i12 == 0 || i12 == 1) {
                                                if (!detailEntity.isNotInclude) {
                                                }
                                            }
                                        }
                                        if (!TextUtils.isEmpty(detailFilterModel3.f1457e)) {
                                            if (detailEntity.remark != null) {
                                                boolean zContains = true;
                                                for (String str : this.mFilterModel.f1457e.split(" ")) {
                                                    if (!TextUtils.isEmpty(str)) {
                                                        zContains &= detailEntity.remark.contains(str);
                                                    }
                                                }
                                                if (!zContains) {
                                                }
                                            }
                                        }
                                        if (!TextUtils.isEmpty(this.mFilterModel.v)) {
                                            if (detailEntity.location.getTarget() != null) {
                                                LocationEntity target = detailEntity.location.getTarget();
                                                String str2 = this.mFilterModel.v;
                                                if (!(o1.a.d(target.addressDetail, str2) ? true : o1.a.d(target.address, str2))) {
                                                }
                                            }
                                        }
                                        if (TextUtils.isEmpty(this.mFilterModel.f1473w) || (detailEntity.link.getTarget() != null && detailEntity.link.getTarget().name.contains(this.mFilterModel.f1473w))) {
                                            DetailFilterModel detailFilterModel4 = this.mFilterModel;
                                            long[] jArr2 = detailFilterModel4.f1462k;
                                            if (jArr2 != null || detailFilterModel4.f1461j != null) {
                                                if (jArr2 == null || !k0.a.C(detailEntity.members)) {
                                                    z4 = false;
                                                    break;
                                                }
                                                Iterator<MemberEntity> it = detailEntity.members.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        z4 = false;
                                                        break;
                                                    }
                                                    if (k0.a.A(this.mFilterModel.f1462k, it.next().id)) {
                                                        z4 = true;
                                                        break;
                                                    }
                                                }
                                                long[] jArr3 = this.mFilterModel.f1461j;
                                                if (jArr3 != null) {
                                                    zB = k0.a.A(jArr3, 0L) ? k0.a.B(detailEntity.tags) : false;
                                                    if (!zB) {
                                                        Iterator<TagEntity> it2 = detailEntity.tags.iterator();
                                                        while (it2.hasNext()) {
                                                            if (k0.a.A(this.mFilterModel.f1461j, it2.next().id)) {
                                                                zB = true;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    zB = false;
                                                }
                                                DetailFilterModel detailFilterModel5 = this.mFilterModel;
                                                if (detailFilterModel5.f1462k == null || detailFilterModel5.f1461j == null || (z4 && zB)) {
                                                    if (z4 || zB) {
                                                    }
                                                }
                                            }
                                            if (i11 == -1 || detailEntity.detailType == i11) {
                                                arrayList.add(detailEntity);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            value = arrayList;
        }
        if (this.mCurrentMode == 2) {
            return value;
        }
        ArrayList arrayList2 = new ArrayList();
        int i13 = this.mCurrentMode;
        if (i13 == 0) {
            for (DetailEntity detailEntity2 : value) {
                if (!detailEntity2.v()) {
                    arrayList2.add(detailEntity2);
                }
            }
        } else if (i13 == 1) {
            for (DetailEntity detailEntity3 : value) {
                if (detailEntity3.v()) {
                    arrayList2.add(detailEntity3);
                }
            }
        }
        return arrayList2;
    }

    public boolean isUse() {
        return this.mUse;
    }
    public void loadData() {
        if (this.mAccountEntity == null) {
            return;
        }
        com.ledger.jz.core.util.g.a(new a8.c(18, this));
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        if (j3 != -1) {
            this.mAccountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(j3);
        }
    }

    public void setCurrentMode(int i10) {
        this.mCurrentMode = i10;
    }

    public void setFilterModel(DetailFilterModel detailFilterModel) {
        this.mFilterModel = detailFilterModel;
    }

    public void setUse(boolean z4) {
        this.mUse = z4;
    }

    public void updateAll(boolean z4) {
        List<DetailEntity> value = this.mDetailList.getValue();
        if (k0.a.C(value)) {
            com.ledger.jz.core.util.g.a(new f(0, this, value, z4));
        } else {
            Toaster.show(com.ledger.jz.R.string.account_reconciliation_no_tip);
        }
    }
}
