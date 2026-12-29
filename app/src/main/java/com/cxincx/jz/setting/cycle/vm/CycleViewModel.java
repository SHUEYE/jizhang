package com.cxincx.jz.setting.cycle.vm;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountBookEntity_;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.utils.b;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.cxincx.jz.core.util.g;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class CycleViewModel extends BaseViewModel {
    public boolean mSortMode;
    public final MutableLiveData<List<a>> mLiveData = new MutableLiveData<>();
    public int mFilterType = -1;
    public String mFilterKeyword = null;
    public long mAccountId = -1;
    public long[] mBook = {d.c()};

    public List<CycleEntity> filterKeyword(List<CycleEntity> list) {
        if (TextUtils.isEmpty(this.mFilterKeyword)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (CycleEntity cycleEntity : list) {
            DetailEntity detailEntity = cycleEntity.detailEntity;
            if (detailEntity != null) {
                double dH = detailEntity.h();
                String strA = b.a(dH - cycleEntity.detailEntity.m());
                String strA2 = b.a(dH);
                if (o1.a.d(cycleEntity.detailEntity.remark, this.mFilterKeyword)) {
                    arrayList.add(cycleEntity);
                } else {
                    String str = this.mFilterKeyword;
                    boolean zContains = false;
                    if ((strA == null || str == null) ? false : strA.contains(str)) {
                        arrayList.add(cycleEntity);
                    } else {
                        String str2 = this.mFilterKeyword;
                        if (strA2 != null && str2 != null) {
                            zContains = strA2.contains(str2);
                        }
                        if (zContains) {
                            arrayList.add(cycleEntity);
                        } else if (cycleEntity.detailEntity.type.getTarget() != null && o1.a.d(cycleEntity.detailEntity.type.getTarget().name, this.mFilterKeyword)) {
                            arrayList.add(cycleEntity);
                        } else if (cycleEntity.detailEntity.itemType.getTarget() != null && o1.a.d(cycleEntity.detailEntity.itemType.getTarget().name, this.mFilterKeyword)) {
                            arrayList.add(cycleEntity);
                        } else if (k0.a.C(cycleEntity.detailEntity.tags) && o1.a.d(TagEntity.i(cycleEntity.detailEntity.tags), this.mFilterKeyword)) {
                            arrayList.add(cycleEntity);
                        } else if (cycleEntity.detailEntity.shop.getTarget() != null && o1.a.d(cycleEntity.detailEntity.shop.getTarget().name, this.mFilterKeyword)) {
                            arrayList.add(cycleEntity);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean isNeedVip() {
        Iterator it = h.n(CycleEntity.class).g().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (!((CycleEntity) it.next()).i()) {
                i10++;
            }
            if (i10 >= s5.a.q(1, -1)) {
            }
        }
        return i10 >= s5.a.q(1, -1);
    }

    public void postValue(List<CycleEntity> list) {
        if (!k0.a.C(list)) {
            this.mLiveData.postValue(null);
            return;
        }
        List<CycleEntity> listFilterKeyword = filterKeyword(list);
        List<a> value = this.mLiveData.getValue();
        boolean z4 = value != null && value.size() >= 2;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new a("进行中", new ArrayList(), z4 ? value.get(0).f1094b : true));
        arrayList.add(new a("已结束", new ArrayList(), z4 ? value.get(1).f1094b : false));
        for (CycleEntity cycleEntity : listFilterKeyword) {
            if (cycleEntity.i()) {
                ((a) arrayList.get(1)).f1093a.add(cycleEntity);
            } else {
                ((a) arrayList.get(0)).f1093a.add(cycleEntity);
            }
        }
        this.mLiveData.postValue(arrayList);
    }

    public void filter(List<CycleEntity> list) {
        int i10 = this.mFilterType;
        if (i10 == 1) {
            ArrayList arrayList = new ArrayList();
            for (CycleEntity cycleEntity : list) {
                if (cycleEntity.f()) {
                    arrayList.add(cycleEntity);
                }
            }
            postValue(arrayList);
            return;
        }
        if (i10 != 0) {
            postValue(list);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (CycleEntity cycleEntity2 : list) {
            if (!cycleEntity2.f()) {
                arrayList2.add(cycleEntity2);
            }
        }
        postValue(arrayList2);
    }

    public long getAccountId() {
        return this.mAccountId;
    }

    public long[] getBook() {
        return this.mBook;
    }

    public String getBookName() {
        if (isDefBook()) {
            return null;
        }
        if (this.mBook == null) {
            return getString(com.cxincx.jz.R.string.chart_all_book);
        }
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.in(AccountBookEntity_.id, this.mBook);
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(AccountBookEntity_.name).findStrings();
        queryD.close();
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < strArrA.length; i10++) {
            sb.append(strArrA[i10]);
            if (i10 < strArrA.length - 1) {
                sb.append("，");
            }
        }
        return sb.toString();
    }

    public MutableLiveData<List<a>> getLiveData() {
        return this.mLiveData;
    }

    public boolean isAccountMode() {
        return this.mAccountId > 0;
    }

    public boolean isDefBook() {
        long[] jArr = this.mBook;
        return jArr != null && jArr.length == 1 && jArr[0] == d.s().a().id;
    }

    public boolean isSortMode() {
        return this.mSortMode;
    }
    public void loadData() {
        g.a(new com.cxincx.jz.chart.g(25, this));
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mAccountId = bundle.getLong("init", -1L);
    }

    public void setBook(long[] jArr) {
        this.mBook = jArr;
    }

    public void setFilterKeyword(String str) {
        if (TextUtils.equals(this.mFilterKeyword, str)) {
            return;
        }
        this.mFilterKeyword = str;
        loadData();
    }

    public void setFilterType(int i10) {
        if (this.mFilterType != i10) {
            this.mFilterType = i10;
            loadData();
        }
    }

    public void setSortMode(boolean z4) {
        this.mSortMode = z4;
    }
}
