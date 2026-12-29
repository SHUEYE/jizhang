package com.ledger.jz.setting.export.vm;

import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.ImportBillEntity;
import java.util.List;
import o1.i;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class ImportManageViewModel extends BaseViewModel {
    public final MutableLiveData<List<ImportBillEntity>> mLiveData = new MutableLiveData<>();

    public void delete(ImportBillEntity importBillEntity, boolean z4) {
        g.a(() -> { if (importBillEntity != null) { com.ledger.jz.core.db.h.n(ImportBillEntity.class).p(importBillEntity); loadData(); } });
    }

    public MutableLiveData<List<ImportBillEntity>> getLiveData() {
        return this.mLiveData;
    }
    public void loadData() {
        g.a(new i(12, this));
    }
}
