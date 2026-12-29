package com.cxincx.jz.account.vm;

import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.activity.BaseViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountGroupSortViewModel extends BaseViewModel {
    public final MutableLiveData<List<j>> mLiveData = new MutableLiveData<>();

    public MutableLiveData<List<j>> getLiveData() {
        return this.mLiveData;
    }
    public void loadData() {
        com.cxincx.jz.core.util.g.a(new a8.c(22, this));
    }

    public void update() {
        List<j> value = this.mLiveData.getValue();
        if (k0.a.B(value)) {
            return;
        }
        com.cxincx.jz.core.db.h.I(new com.cxincx.jz.core.db.b(value, 3));
        da.e.b().e(new z2.e());
    }
}
