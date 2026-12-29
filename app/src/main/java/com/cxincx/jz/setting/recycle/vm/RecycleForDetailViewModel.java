package com.cxincx.jz.setting.recycle.vm;

import androidx.lifecycle.MutableLiveData;
import c5.c;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.entity.DetailEntity;
import java.util.HashSet;
import java.util.List;
import k0.a;
import com.cxincx.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleForDetailViewModel extends BaseViewModel {
    public final MutableLiveData<List<DetailEntity>> mDetailList = new MutableLiveData<>();
    public final MutableLiveData<HashSet<DetailEntity>> mSelectSet = new MutableLiveData<>(new HashSet());

    public void delete(XXBaseActivity<?> xXBaseActivity) {
        xXBaseActivity.showLoadingDialog(com.cxincx.jz.R.string.doing);
        new c(this, xXBaseActivity, 0).f(new Void[0]);
    }

    public MutableLiveData<List<DetailEntity>> getDetailList() {
        return this.mDetailList;
    }

    public MutableLiveData<HashSet<DetailEntity>> getSelectSet() {
        return this.mSelectSet;
    }
    public void loadData() {
        g.a(new a8.c(9, this));
    }

    public void rollback(XXBaseActivity<?> xXBaseActivity) {
        xXBaseActivity.showLoadingDialog(com.cxincx.jz.R.string.doing);
        new c(this, xXBaseActivity, 1).f(new Void[0]);
    }

    public void selectAll() {
        List<DetailEntity> value = this.mDetailList.getValue();
        if (a.C(value)) {
            HashSet<DetailEntity> value2 = this.mSelectSet.getValue();
            value2.clear();
            value2.addAll(value);
            this.mSelectSet.setValue(value2);
        }
    }

    public void selectNone() {
        if (a.C(this.mDetailList.getValue())) {
            HashSet<DetailEntity> value = this.mSelectSet.getValue();
            value.clear();
            this.mSelectSet.setValue(value);
        }
    }
}
