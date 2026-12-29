package com.ledger.jz.detail.base;

import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.widget.appwidget.AppWidget;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseBatchEditViewModel extends BaseViewModel {
    public final MutableLiveData<HashSet<DetailEntity>> mSelectSet = new MutableLiveData<>(new HashSet());
    public boolean mBatchMode = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void onBatchComplete(HashSet<DetailEntity> hashSet) {
        da.e.b().e(new k3.g(4));
        AppWidget.b();
        hashSet.clear();
        this.mSelectSet.postValue(hashSet);
    }

    public void check(XXBaseActivity<?> xXBaseActivity, HashSet<DetailEntity> hashSet, boolean z4, Runnable runnable) {
        xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.doing);
        new b(this, hashSet, z4, xXBaseActivity, runnable).f(new Void[0]);
    }

    public void delete(XXBaseActivity<?> xXBaseActivity, HashSet<DetailEntity> hashSet) {
        xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.doing);
        new d(this, hashSet, xXBaseActivity, 0).f(new Void[0]);
    }

    public abstract List<DetailEntity> getAllDetailEntity();

    public HashSet<Long> getOnlyShowMember(DetailFilterModel detailFilterModel) {
        long[] jArr;
        if (detailFilterModel == null || (jArr = detailFilterModel.f1462k) == null || jArr.length <= 0) {
            return null;
        }
        HashSet<Long> hashSet = new HashSet<>(detailFilterModel.f1462k.length);
        for (long j3 : detailFilterModel.f1462k) {
            hashSet.add(Long.valueOf(j3));
        }
        return hashSet;
    }

    public HashSet<Long> getOnlyShowMember(DetailQueryModel detailQueryModel) {
        long[] jArr;
        if (detailQueryModel == null) {
            return null;
        }
        if (detailQueryModel.f1556p != -1) {
            HashSet<Long> hashSet = new HashSet<>(1);
            hashSet.add(Long.valueOf(detailQueryModel.f1556p));
            return hashSet;
        }
        long[] jArr2 = detailQueryModel.f1557q;
        int i10 = 0;
        if (jArr2 != null && jArr2.length > 0) {
            HashSet<Long> hashSet2 = new HashSet<>(detailQueryModel.f1557q.length);
            long[] jArr3 = detailQueryModel.f1557q;
            int length = jArr3.length;
            while (i10 < length) {
                hashSet2.add(Long.valueOf(jArr3[i10]));
                i10++;
            }
            return hashSet2;
        }
        DetailFilterModel detailFilterModel = detailQueryModel.H;
        if (detailFilterModel == null || (jArr = detailFilterModel.f1462k) == null || jArr.length <= 0) {
            return null;
        }
        HashSet<Long> hashSet3 = new HashSet<>(detailQueryModel.H.f1462k.length);
        long[] jArr4 = detailQueryModel.H.f1462k;
        int length2 = jArr4.length;
        while (i10 < length2) {
            hashSet3.add(Long.valueOf(jArr4[i10]));
            i10++;
        }
        return hashSet3;
    }

    public MutableLiveData<HashSet<DetailEntity>> getSelectSet() {
        return this.mSelectSet;
    }

    public boolean isBatchMode() {
        return this.mBatchMode;
    }

    public void link(XXBaseActivity<?> xXBaseActivity, HashSet<DetailEntity> hashSet, Runnable runnable) {
        xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.doing);
        new a(this, hashSet, xXBaseActivity, runnable).f(new Void[0]);
    }

    public void migrate(XXBaseActivity<?> xXBaseActivity, HashSet<DetailEntity> hashSet, AccountBookEntity accountBookEntity) {
        xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.doing);
        new a(this, hashSet, accountBookEntity, xXBaseActivity).f(new Void[0]);
    }

    public void selectAll() {
        List<DetailEntity> allDetailEntity = getAllDetailEntity();
        if (k0.a.C(allDetailEntity)) {
            HashSet<DetailEntity> value = this.mSelectSet.getValue();
            value.clear();
            Iterator<DetailEntity> it = allDetailEntity.iterator();
            while (it.hasNext()) {
                value.add(it.next());
            }
            this.mSelectSet.setValue(value);
        }
    }

    public void selectItem(DetailEntity detailEntity) {
        HashSet<DetailEntity> value = this.mSelectSet.getValue();
        if (value.contains(detailEntity)) {
            value.remove(detailEntity);
        } else {
            value.add(detailEntity);
        }
        this.mSelectSet.setValue(value);
    }

    public void selectNone() {
        HashSet<DetailEntity> value = this.mSelectSet.getValue();
        value.clear();
        this.mSelectSet.setValue(value);
    }

    public void setBatchMode(boolean z4) {
        this.mBatchMode = z4;
        if (z4) {
            return;
        }
        this.mSelectSet.getValue().clear();
    }
}
