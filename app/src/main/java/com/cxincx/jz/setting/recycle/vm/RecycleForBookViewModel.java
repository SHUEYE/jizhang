package com.cxincx.jz.setting.recycle.vm;

import a8.c;
import a8.e;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.m;
import c5.a;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.entity.AccountBookEntity;
import com.hjq.toast.Toaster;
import java.util.HashSet;
import java.util.List;
import com.cxincx.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleForBookViewModel extends BaseViewModel {
    public final MutableLiveData<List<AccountBookEntity>> mBookList = new MutableLiveData<>();
    public final MutableLiveData<HashSet<AccountBookEntity>> mSelectSet = new MutableLiveData<>(new HashSet());

    public void delete(XXBaseActivity<?> xXBaseActivity) {
        xXBaseActivity.showLoadingDialog(com.cxincx.jz.R.string.doing);
        new a(0, this, xXBaseActivity).f(new Void[0]);
    }

    public MutableLiveData<List<AccountBookEntity>> getBookList() {
        return this.mBookList;
    }

    public MutableLiveData<HashSet<AccountBookEntity>> getSelectSet() {
        return this.mSelectSet;
    }
    public void loadData() {
        g.a(new c(7, this));
    }

    public void rollback() {
        boolean[] zArr = {false};
        h.I(new e(6, this, zArr));
        Toaster.show(com.cxincx.jz.R.string.recycle_rollback_success);
        da.e.b().e(new z2.e());
        da.e.b().e(new b5.a());
        if (zArr[0]) {
            m.h();
        }
        loadData();
    }

    public void selectAll() {
        List<AccountBookEntity> value = this.mBookList.getValue();
        if (k0.a.C(value)) {
            HashSet<AccountBookEntity> value2 = this.mSelectSet.getValue();
            value2.clear();
            value2.addAll(value);
            this.mSelectSet.setValue(value2);
        }
    }

    public void selectNone() {
        if (k0.a.C(this.mBookList.getValue())) {
            HashSet<AccountBookEntity> value = this.mSelectSet.getValue();
            value.clear();
            this.mSelectSet.setValue(value);
        }
    }
}
