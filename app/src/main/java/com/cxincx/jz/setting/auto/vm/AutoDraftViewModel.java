package com.cxincx.jz.setting.auto.vm;

import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AutoDraftEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.parser.AutoDraftModel;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.recycle.j;
import da.e;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.cxincx.jz.core.util.g;
import z3.a;

/* JADX INFO: loaded from: classes3.dex */
public class AutoDraftViewModel extends BaseViewModel {
    public final MutableLiveData<List<AutoDraftEntity>> mLiveData = new MutableLiveData<>();
    public int mUnreadNum;

    public static void saveDraft(String str, DetailEntity detailEntity, ParserModel parserModel) {
        AutoDraftModel autoDraftModel = new AutoDraftModel();
        autoDraftModel.data = parserModel;
        autoDraftModel.detailType = detailEntity.detailType;
        Date date = detailEntity.time;
        autoDraftModel.time = date == null ? System.currentTimeMillis() : date.getTime();
        autoDraftModel.remark = detailEntity.remark;
        autoDraftModel.amount = detailEntity.h();
        autoDraftModel.preferentialAmount = detailEntity.preferentialAmount;
        AutoDraftEntity autoDraftEntity = new AutoDraftEntity();
        autoDraftEntity.time = new Date(autoDraftModel.time);
        autoDraftEntity.model = autoDraftModel;
        autoDraftEntity.read = false;
        autoDraftEntity.packageName = str;
        h.n(AutoDraftEntity.class).j(autoDraftEntity);
        e.b().e(new a());
    }

    public MutableLiveData<List<AutoDraftEntity>> getLiveData() {
        return this.mLiveData;
    }

    public int getUnreadNum() {
        return this.mUnreadNum;
    }
    public void loadData() {
        g.a(new j(7, this));
    }

    public void readAll() {
        List<AutoDraftEntity> value = this.mLiveData.getValue();
        ArrayList arrayList = new ArrayList();
        if (k0.a.C(value)) {
            for (AutoDraftEntity autoDraftEntity : value) {
                if (!autoDraftEntity.read) {
                    autoDraftEntity.read = true;
                    arrayList.add(autoDraftEntity);
                }
            }
            if (k0.a.C(arrayList)) {
                g.a(new d4.a(arrayList, 0));
            }
        }
    }

    public void readOne() {
        this.mUnreadNum--;
    }
}
