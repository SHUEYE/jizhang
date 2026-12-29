package com.ledger.jz.setting.export.vm;

import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.setting.export.ImportAccountActivity;
import com.hjq.toast.Toaster;
import java.util.Iterator;
import java.util.List;
import o1.i;
import com.ledger.jz.core.util.g;
import t4.a;

/* JADX INFO: loaded from: classes3.dex */
public class ImportAccountViewModel extends BaseViewModel {
    public int mCurrentPosition;
    public final MutableLiveData<List<a>> mLiveData = new MutableLiveData<>();

    public int getCurrentPosition() {
        return this.mCurrentPosition;
    }

    public MutableLiveData<List<a>> getLiveData() {
        return this.mLiveData;
    }
    public void loadData() {
        if (!k0.a.C(s4.a.f8965f)) {
            this.mLiveData.setValue(null);
        }
        g.a(new i(9, this));
    }

    public void save(ImportAccountActivity importAccountActivity, List<a> list) {
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().c == null) {
                Toaster.show(com.ledger.jz.R.string.import_tip_account_null);
                return;
            }
        }
        importAccountActivity.showLoadingDialog(com.ledger.jz.R.string.import_tip_account_doing);
        new c5.a(importAccountActivity, list).f(new Void[0]);
    }

    public void setCurrentPosition(int i10) {
        this.mCurrentPosition = i10;
    }
}
