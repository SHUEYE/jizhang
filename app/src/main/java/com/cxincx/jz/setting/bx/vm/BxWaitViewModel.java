package com.cxincx.jz.setting.bx.vm;

import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.detail.vm.f;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.recycle.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k0.a;
import o1.h;
import com.cxincx.jz.core.util.g;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class BxWaitViewModel extends BaseViewModel {
    public BxParams mBxParams;
    public final MutableLiveData<List<f>> mLiveData = new MutableLiveData<>();
    public final MutableLiveData<HashSet<DetailEntity>> mSelectSet = new MutableLiveData<>(new HashSet());
    public DetailFilterModel mFilterModel = null;
    public long mBookId = d.c();

    public static List<f> transformData(List<DetailEntity> list) {
        double d;
        double d7;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DetailEntity detailEntity : list) {
            detailEntity.z();
            String strT = h.t(detailEntity.time.getTime());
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
            double d10 = 0.0d;
            for (DetailEntity detailEntity2 : list2) {
                if (detailEntity2.bx == 1) {
                    d = detailEntity2.amount - detailEntity2.refundAmount;
                    d7 = detailEntity2.bxAmount;
                } else {
                    d = detailEntity2.amount;
                    d7 = detailEntity2.refundAmount;
                }
                d10 = (d - d7) + d10;
            }
            fVar.f1592f = d10;
            arrayList.add(fVar);
        }
        return arrayList;
    }

    public long getBookId() {
        return this.mBookId;
    }

    public BxParams getBxParams() {
        return this.mBxParams;
    }

    public DetailFilterModel getFilterModel() {
        return this.mFilterModel;
    }

    public MutableLiveData<List<f>> getLiveData() {
        return this.mLiveData;
    }

    public MutableLiveData<HashSet<DetailEntity>> getSelectSet() {
        return this.mSelectSet;
    }
    public void loadData() {
        g.a(new j(29, this));
    }

    public void selectAll() {
        List<f> value = this.mLiveData.getValue();
        if (a.C(value)) {
            HashSet<DetailEntity> value2 = this.mSelectSet.getValue();
            value2.clear();
            for (f fVar : value) {
                if (a.C(fVar.f1093a)) {
                    value2.addAll(fVar.f1093a);
                }
            }
            this.mSelectSet.setValue(value2);
        }
    }

    public void selectNone() {
        if (a.C(this.mLiveData.getValue())) {
            HashSet<DetailEntity> value = this.mSelectSet.getValue();
            value.clear();
            this.mSelectSet.setValue(value);
        }
    }

    public void setBookId(long j3) {
        this.mBookId = j3;
    }

    public void setBxParams(BxParams bxParams) {
        this.mBxParams = bxParams;
    }

    public void setFilterModel(DetailFilterModel detailFilterModel) {
        this.mFilterModel = detailFilterModel;
    }

    public void updateSelect() {
        HashSet<DetailEntity> value = this.mSelectSet.getValue();
        if (value == null || value.isEmpty()) {
            return;
        }
        List<f> value2 = this.mLiveData.getValue();
        HashSet hashSet = new HashSet();
        if (a.C(value2)) {
            Iterator<f> it = value2.iterator();
            while (it.hasNext()) {
                List list = it.next().f1093a;
                if (a.C(list)) {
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
