package com.ledger.jz.detail.setting.vm;

import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.CommonRemarkEntity;
import java.util.List;
import o1.i;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCommonRemarkViewModel extends BaseViewModel {
    public final MutableLiveData<List<CommonRemarkEntity>> mLiveData = new MutableLiveData<>();

    public void addRemark(String str) {
        CommonRemarkEntity commonRemarkEntity = new CommonRemarkEntity();
        commonRemarkEntity.order = System.currentTimeMillis();
        commonRemarkEntity.remark = str;
        h.n(CommonRemarkEntity.class).j(commonRemarkEntity);
    }

    public void deleteRemark(CommonRemarkEntity commonRemarkEntity) {
        h.n(CommonRemarkEntity.class).p(commonRemarkEntity);
    }

    public MutableLiveData<List<CommonRemarkEntity>> getLiveData() {
        return this.mLiveData;
    }
    public void loadData() {
        g.a(new i(5, this));
    }

    public void updateRemark(CommonRemarkEntity commonRemarkEntity, String str) {
        commonRemarkEntity.remark = str;
        h.n(CommonRemarkEntity.class).j(commonRemarkEntity);
    }
}
