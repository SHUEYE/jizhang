package com.ledger.jz.setting.recycle.vm;

import a8.c;
import androidx.lifecycle.MutableLiveData;
import b5.a;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AccountEntity;
import com.hjq.toast.Toaster;
import da.e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleForAccountViewModel extends BaseViewModel {
    public final MutableLiveData<List<AccountEntity>> mAccountList = new MutableLiveData<>();
    public final MutableLiveData<HashSet<AccountEntity>> mSelectSet = new MutableLiveData<>(new HashSet());

    public void delete() {
        HashSet<AccountEntity> value = this.mSelectSet.getValue();
        Iterator<AccountEntity> it = value.iterator();
        while (it.hasNext()) {
            it.next().deleteState = 2;
        }
        h.n(AccountEntity.class).k(value);
        value.clear();
        this.mSelectSet.postValue(value);
        Toaster.show(com.ledger.jz.R.string.recycle_delete_success);
        e.b().e(new a());
        loadData();
    }

    public MutableLiveData<List<AccountEntity>> getAccountList() {
        return this.mAccountList;
    }

    public MutableLiveData<HashSet<AccountEntity>> getSelectSet() {
        return this.mSelectSet;
    }
    public void loadData() {
        g.a(new c(6, this));
    }

    public void rollback() {
        HashSet<AccountEntity> value = this.mSelectSet.getValue();
        for (AccountEntity accountEntity : value) {
            accountEntity.isDelete = false;
            accountEntity.deleteState = 0;
        }
        h.n(AccountEntity.class).k(value);
        value.clear();
        this.mSelectSet.postValue(value);
        Toaster.show(com.ledger.jz.R.string.recycle_rollback_success);
        e.b().e(new z2.e());
        e.b().e(new a());
        loadData();
    }

    public void selectAll() {
        List<AccountEntity> value = this.mAccountList.getValue();
        if (k0.a.C(value)) {
            HashSet<AccountEntity> value2 = this.mSelectSet.getValue();
            value2.clear();
            value2.addAll(value);
            this.mSelectSet.setValue(value2);
        }
    }

    public void selectNone() {
        if (k0.a.C(this.mAccountList.getValue())) {
            HashSet<AccountEntity> value = this.mSelectSet.getValue();
            value.clear();
            this.mSelectSet.setValue(value);
        }
    }
}
