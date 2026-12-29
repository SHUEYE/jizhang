package com.cxincx.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.bx.vm.BxParams;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class PreFragmentViewModel extends BaseViewModel {
    public DetailFilterModel mFilterModel;
    public BxParams mParams;
    public final MutableLiveData<List<f>> mLiveData = new MutableLiveData<>();
    public final MutableLiveData<HashSet<DetailEntity>> mSelectSet = new MutableLiveData<>(new HashSet());
    public int mDetailType = 1;
    public long mBookId = com.cxincx.jz.core.state.d.c();

    /* JADX INFO: Access modifiers changed from: private */
    public List<f> transformData(List<DetailEntity> list) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DetailEntity detailEntity : list) {
            detailEntity.z();
            String strT = o1.h.t(detailEntity.time.getTime());
            if (linkedHashMap.containsKey(strT)) {
                ((List) linkedHashMap.get(strT)).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                linkedHashMap.put(strT, arrayList2);
            }
        }
        for (Map.Entry entry : ((java.util.Map<?, ?>) linkedHashMap).entrySet()) {
            f fVar = new f();
            List<DetailEntity> list2 = (List) entry.getValue();
            fVar.c = (String) entry.getKey();
            fVar.f1093a = list2;
            double d = 0.0d;
            for (DetailEntity detailEntity2 : list2) {
                d += detailEntity2.amount - detailEntity2.refundAmount;
            }
            fVar.f1592f = d;
            arrayList.add(fVar);
        }
        return arrayList;
    }

    public long getBookId() {
        return this.mBookId;
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public DetailFilterModel getFilterModel() {
        return this.mFilterModel;
    }

    public MutableLiveData<List<f>> getLiveData() {
        return this.mLiveData;
    }

    public BxParams getParams() {
        return this.mParams;
    }

    public MutableLiveData<HashSet<DetailEntity>> getSelectSet() {
        return this.mSelectSet;
    }

    public boolean isPreSpeeding() {
        return this.mDetailType == 0;
    }
    public void loadData() {
        com.cxincx.jz.core.util.g.a(new l(this));
    }

    public void selectAll() {
        List<f> value = this.mLiveData.getValue();
        if (k0.a.C(value)) {
            HashSet<DetailEntity> value2 = this.mSelectSet.getValue();
            value2.clear();
            for (f fVar : value) {
                if (k0.a.C(fVar.f1093a)) {
                    value2.addAll(fVar.f1093a);
                }
            }
            this.mSelectSet.setValue(value2);
        }
    }

    public void selectNone() {
        if (k0.a.C(this.mLiveData.getValue())) {
            HashSet<DetailEntity> value = this.mSelectSet.getValue();
            value.clear();
            this.mSelectSet.setValue(value);
        }
    }
    public void setArguments(@NonNull Bundle bundle) {
        BxParams bxParams = (BxParams) bundle.getParcelable(AutoWidget.INIT_AUTO_DATA);
        this.mParams = bxParams;
        if (bxParams != null) {
            this.mDetailType = bxParams.f2144e;
        } else {
            this.mDetailType = bundle.getInt("init", 1);
        }
    }

    public void setBookId(long j3) {
        this.mBookId = j3;
    }

    public void setFilterModel(DetailFilterModel detailFilterModel) {
        this.mFilterModel = detailFilterModel;
        loadData();
    }

    public void updateSelect() {
        HashSet<DetailEntity> value = this.mSelectSet.getValue();
        if (value == null || value.isEmpty()) {
            return;
        }
        List<f> value2 = this.mLiveData.getValue();
        HashSet hashSet = new HashSet();
        if (k0.a.C(value2)) {
            Iterator<f> it = value2.iterator();
            while (it.hasNext()) {
                List list = it.next().f1093a;
                if (k0.a.C(list)) {
                    Iterator<DetailEntity> it2 = value.iterator();
                    while (it2.hasNext()) {
                        int iIndexOf = list.indexOf(it2.next());
                        if (iIndexOf != -1) {
                            hashSet.add((DetailEntity) list.get(iIndexOf));
                        }
                    }
                }
            }
        }
        value.clear();
        value.addAll(hashSet);
        this.mSelectSet.setValue(value);
    }
}
