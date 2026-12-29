package com.ledger.jz.setting.export.vm;

import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import java.util.LinkedHashSet;
import java.util.List;
import k0.a;
import o1.i;
import com.ledger.jz.core.util.g;
import t4.b;

/* JADX INFO: loaded from: classes3.dex */
public class ImportDetailViewModel extends BaseViewModel {
    public final MutableLiveData<List<DetailEntity>> mLiveData = new MutableLiveData<>();
    public final MutableLiveData<LinkedHashSet<DetailEntity>> mSelectSet = new MutableLiveData<>(new LinkedHashSet());
    public boolean mErrorMode = false;

    public MutableLiveData<List<DetailEntity>> getLiveData() {
        return this.mLiveData;
    }

    public MutableLiveData<LinkedHashSet<DetailEntity>> getSelectSet() {
        return this.mSelectSet;
    }

    public boolean isErrorMode() {
        return this.mErrorMode;
    }
    public void loadData() {
        if (a.C(s4.a.f8965f)) {
            g.a(new i(11, this));
        } else {
            this.mLiveData.setValue(null);
        }
    }

    public void selectAll() {
        List<DetailEntity> value = this.mLiveData.getValue();
        if (a.C(value)) {
            LinkedHashSet<DetailEntity> value2 = this.mSelectSet.getValue();
            value2.clear();
            value2.addAll(value);
            this.mSelectSet.setValue(value2);
        }
    }

    public void selectNone() {
        if (a.C(this.mLiveData.getValue())) {
            LinkedHashSet<DetailEntity> value = this.mSelectSet.getValue();
            value.clear();
            this.mSelectSet.setValue(value);
        }
    }

    public void setErrorMode(boolean z4) {
        this.mErrorMode = z4;
    }

    public void updateAccount(DetailEntity detailEntity) {
        List<DetailEntity> value = this.mLiveData.getValue();
        if (a.C(value)) {
            for (DetailEntity detailEntity2 : value) {
                b bVar = detailEntity2.accountParseModel;
                if (bVar != null) {
                    String str = bVar.c;
                    if (str != null && str.equals(detailEntity.accountParseModel.c)) {
                        detailEntity2.account.setTarget(detailEntity.account.getTarget());
                    }
                    String str2 = detailEntity2.accountParseModel.d;
                    if (str2 != null && str2.equals(detailEntity.accountParseModel.d)) {
                        detailEntity2.account2.setTarget(detailEntity.account2.getTarget());
                    }
                }
            }
        }
    }

    public void updateType(String str, ItemTypeEntity itemTypeEntity) {
        List<DetailEntity> value = this.mLiveData.getValue();
        if (a.C(value)) {
            for (DetailEntity detailEntity : value) {
                if (str.equals(detailEntity.itemTypeName) && detailEntity.detailType == itemTypeEntity.detailType) {
                    detailEntity.type.setTarget(itemTypeEntity.type.getTarget());
                    detailEntity.itemType.setTarget(itemTypeEntity);
                }
            }
        }
    }
}
