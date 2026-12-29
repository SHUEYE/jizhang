package com.cxincx.jz.detail.search.vm;

import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.m;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.detail.base.BaseDetailListViewModel;
import com.cxincx.jz.detail.vm.DetailBatchEditViewModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.DetailLinkEntity_;
import com.cxincx.jz.entity.LocationEntity;
import com.cxincx.jz.entity.LocationEntity_;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.SearchHistoryEntity;
import f1.b;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k0.a;
import n8.c;
import n8.d;
import o1.h;
import o1.i;
import o3.e;
import o3.f;
import com.cxincx.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class SearchViewModel extends BaseDetailListViewModel {
    public io.objectbox.reactive.DataSubscription mDataSubscription;
    public DetailFilterModel mFilterModel;
    public String mKeyWord;
    public Query<DetailEntity> mQuery;
    public String mSum;
    public final MutableLiveData<f> mLiveData = new MutableLiveData<>();
    public final MutableLiveData<List<SearchHistoryEntity>> mHistory = new MutableLiveData<>();
    public boolean mForRefundSearch = false;

    /* JADX INFO: Access modifiers changed from: private */
    public f transformData(List<DetailEntity> list) {
        SearchViewModel searchViewModel = this;
        f fVar = new f();
        fVar.f7898a = new ArrayList();
        double d = 0.0d;
        fVar.d = 0.0d;
        fVar.f7899b = 0.0d;
        fVar.c = 0.0d;
        searchViewModel.mSum = null;
        if (!a.B(list)) {
            HashSet<Long> onlyShowMember = searchViewModel.getOnlyShowMember(searchViewModel.mFilterModel);
            boolean z4 = true;
            double d7 = -1.0d;
            if (onlyShowMember != null) {
                for (DetailEntity detailEntity : list) {
                    if (detailEntity.memberSumAmount == -1.0d) {
                        b.t(detailEntity, true);
                        detailEntity.memberSumAmount = d;
                        for (MemberEntity memberEntity : detailEntity.members) {
                            if (onlyShowMember.contains(Long.valueOf(memberEntity.id))) {
                                detailEntity.memberSumAmount += memberEntity.amount;
                            }
                        }
                    }
                    d = 0.0d;
                }
            }
            Iterator<DetailEntity> it = list.iterator();
            while (it.hasNext()) {
                it.next().z();
            }
            if (!searchViewModel.mForRefundSearch) {
                searchViewModel.mSum = DetailBatchEditViewModel.getSelectSumAmount(list);
            }
            searchViewModel.sortList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!searchViewModel.isSortByAmount()) {
                for (DetailEntity detailEntity2 : list) {
                    String strR = DetailEntity.r(detailEntity2.time);
                    if (linkedHashMap.containsKey(strR)) {
                        ((List) linkedHashMap.get(strR)).add(detailEntity2);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(detailEntity2);
                        linkedHashMap.put(strR, arrayList);
                    }
                }
            } else if (searchViewModel.mSortType == 2) {
                linkedHashMap.put("由高到低", list);
            } else {
                linkedHashMap.put("由低到高", list);
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                com.cxincx.jz.detail.vm.f fVar2 = new com.cxincx.jz.detail.vm.f();
                List<DetailEntity> list2 = (List) entry.getValue();
                String str = (String) entry.getKey();
                if (searchViewModel.isSortByAmount()) {
                    fVar2.c = str;
                } else {
                    fVar2.c = h.h(((DetailEntity) list2.get(0)).time.getTime(), z4, false, false);
                }
                fVar2.f1093a = list2;
                double d10 = 0.0d;
                double d11 = 0.0d;
                double dA = 0.0d;
                for (DetailEntity detailEntity3 : list2) {
                    double d12 = d7;
                    if (detailEntity3.bx != 0 || detailEntity3.isNotInclude) {
                        it2 = it2;
                    } else {
                        int i10 = detailEntity3.detailType;
                        if (i10 == 1) {
                            double d13 = detailEntity3.memberSumAmount;
                            if (d13 == d12) {
                                d13 = detailEntity3.amount - detailEntity3.refundAmount;
                            }
                            d10 += d13;
                        } else if (i10 == 0) {
                            double d14 = detailEntity3.memberSumAmount;
                            if (d14 == d12) {
                                d14 = detailEntity3.amount - detailEntity3.refundAmount;
                            }
                            d11 += d14;
                        }
                        it2 = it2;
                    }
                    if (detailEntity3.detailType == 0 && isPreferentialMode()) {
                        dA += com.cxincx.jz.setting.currency.c.a(detailEntity3.preferentialAmount, detailEntity3.currency);
                    }
                    z4 = true;
                    it2 = it2;
                    d7 = d12;
                }
                Iterator it3 = it2;
                double d15 = d7;
                if (!isSortByAmount()) {
                    fVar2.d = d10;
                    fVar2.f1591e = d11;
                    fVar2.f1592f = d10 - d11;
                }
                fVar.c += d10;
                fVar.f7899b += d11;
                fVar.d += dA;
                fVar.f7898a.add(fVar2);
                z4 = true;
                searchViewModel = this;
                it2 = it3;
                d7 = d15;
            }
        }
        return fVar;
    }

    public void addHistory(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g.a(new e(this, str));
    }

    public void clearHistory() {
        this.mHistory.setValue(null);
        g.a(new com.cxincx.jz.core.db.e(17));
    }

    public void deleteEntity(DetailEntity detailEntity) {
        m.g(detailEntity, true);
    }
    public List<DetailEntity> getAllDetailEntity() {
        return this.mDetailList;
    }

    public DetailFilterModel getFilterModel() {
        return this.mFilterModel;
    }

    public MutableLiveData<List<SearchHistoryEntity>> getHistory() {
        return this.mHistory;
    }

    public MutableLiveData<f> getLiveData() {
        return this.mLiveData;
    }
    public String getSortText() {
        if (this.mSum == null) {
            return super.getSortText();
        }
        List<DetailEntity> list = this.mDetailList;
        return getString(com.cxincx.jz.R.string.detail_sort_amount_search, this.mSum, Integer.valueOf(list == null ? 0 : list.size()), getStringArray(com.cxincx.jz.R.array.detail_list_sort)[this.mSortType]);
    }

    public boolean isForRefundSearch() {
        return this.mForRefundSearch;
    }

    public boolean isPreferentialMode() {
        DetailFilterModel detailFilterModel = this.mFilterModel;
        return detailFilterModel != null && detailFilterModel.f1467p;
    }
    public void loadData() {
        int i10;
        k8.b bVar;
        io.objectbox.reactive.DataSubscription cVar = this.mDataSubscription;
        if (cVar != null && !cVar.isCanceled()) {
            cVar.cancel();
        }
        Query<DetailEntity> query = this.mQuery;
        if (query != null) {
            query.close();
        }
        if (TextUtils.isEmpty(this.mKeyWord) && this.mFilterModel == null) {
            this.mLiveData.postValue(null);
            return;
        }
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        q.R(queryBuilderL, this.mKeyWord);
        DetailFilterModel detailFilterModel = this.mFilterModel;
        if (detailFilterModel != null) {
            long[] jArr = detailFilterModel.f1458f;
            if (jArr != null) {
                queryBuilderL.in(DetailEntity_.accountBookId, jArr);
            }
            int i11 = this.mFilterModel.f1470s;
            if (i11 != -1) {
                queryBuilderL.equal(DetailEntity_.detailType, i11);
            }
            DetailFilterModel detailFilterModel2 = this.mFilterModel;
            double d = detailFilterModel2.c;
            if (d != -1.0d || detailFilterModel2.d != -1.0d) {
                double d7 = detailFilterModel2.d;
                if (d7 == -1.0d) {
                    d7 = Double.MAX_VALUE;
                }
                queryBuilderL.between(DetailEntity_.amount, d, d7);
            }
            DetailFilterModel detailFilterModel3 = this.mFilterModel;
            Date date = detailFilterModel3.f1455a;
            if (date != null || detailFilterModel3.f1456b != null) {
                if (date == null) {
                    queryBuilderL.lessOrEqual(DetailEntity_.time, detailFilterModel3.f1456b);
                } else {
                    Date date2 = detailFilterModel3.f1456b;
                    if (date2 == null) {
                        queryBuilderL.greaterOrEqual(DetailEntity_.time, date);
                    } else {
                        queryBuilderL.between(DetailEntity_.time, date, date2);
                    }
                }
            }
            int[] iArr = this.mFilterModel.g;
            if (iArr != null) {
                queryBuilderL.in(DetailEntity_.from, iArr);
            }
            int[] iArr2 = this.mFilterModel.f1464m;
            if (iArr2 != null) {
                queryBuilderL.in(DetailEntity_.bx, iArr2);
            }
            long[] jArr2 = this.mFilterModel.f1459h;
            if (jArr2 != null) {
                queryBuilderL.in(DetailEntity_.itemTypeId, jArr2);
            }
            long[] jArr3 = this.mFilterModel.f1460i;
            if (jArr3 != null) {
                queryBuilderL.in(DetailEntity_.accountId, jArr3);
                queryBuilderL.or();
                queryBuilderL.in(DetailEntity_.account2Id, this.mFilterModel.f1460i);
            }
            long[] jArr4 = this.mFilterModel.f1463l;
            if (jArr4 != null) {
                queryBuilderL.in(DetailEntity_.shopId, jArr4);
            }
            int[] iArr3 = this.mFilterModel.f1465n;
            if (iArr3 != null) {
                queryBuilderL.in(DetailEntity_.currency, iArr3);
            }
            DetailFilterModel detailFilterModel4 = this.mFilterModel;
            if (detailFilterModel4.f1468q != null) {
                queryBuilderL.equal(DetailEntity_.isReimbursement, detailFilterModel4.k());
                i10 = -2;
            } else {
                i10 = -1;
            }
            if (this.mFilterModel.f1466o) {
                queryBuilderL.greater(DetailEntity_.refundAmount, 0L);
            }
            if (this.mFilterModel.f1467p) {
                queryBuilderL.greater(DetailEntity_.preferentialAmount, 0L);
                i10 = 0;
            }
            if (this.mFilterModel.f1469r) {
                queryBuilderL.equal(DetailEntity_.isNotInclude, true);
            }
            int[] iArr4 = this.mFilterModel.f1471t;
            if (iArr4 != null && iArr4.length == 1) {
                if (iArr4[0] == 2) {
                    queryBuilderL.equal(DetailEntity_.isPre, true);
                } else {
                    Property<DetailEntity> property = DetailEntity_.isPre;
                    com.cxincx.jz.account.vm.e.d(queryBuilderL, property, false, property);
                }
            }
            int[] iArr5 = this.mFilterModel.f1472u;
            if (iArr5 != null && iArr5.length == 1) {
                queryBuilderL.equal(DetailEntity_.refundAccountId, iArr5[0] == 1 ? -100L : 0L);
            }
            if (this.mFilterModel.f1474x) {
                Property<DetailEntity> property2 = DetailEntity_.img;
                queryBuilderL.notNull(property2);
                queryBuilderL.notEqual(property2, "{\"s\":[]}", QueryBuilder.StringOrder.CASE_SENSITIVE);
            }
            if (!TextUtils.isEmpty(this.mFilterModel.f1457e)) {
                for (String str : this.mFilterModel.f1457e.split(" ")) {
                    if (!TextUtils.isEmpty(str)) {
                        queryBuilderL.contains(DetailEntity_.remark, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
                    }
                }
            }
            if (!TextUtils.isEmpty(this.mFilterModel.v)) {
                QueryBuilder queryBuilderB = queryBuilderL.link(DetailEntity_.location);
                Property<LocationEntity> property3 = LocationEntity_.address;
                String str2 = this.mFilterModel.v;
                QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_INSENSITIVE;
                queryBuilderB.contains(property3, str2, stringOrder);
                queryBuilderB.or();
                queryBuilderB.contains(LocationEntity_.addressDetail, this.mFilterModel.v, stringOrder);
            }
            if (!TextUtils.isEmpty(this.mFilterModel.f1473w)) {
                queryBuilderL.link(DetailEntity_.link).contains(DetailLinkEntity_.name, this.mFilterModel.f1473w, QueryBuilder.StringOrder.CASE_INSENSITIVE);
            }
            DetailFilterModel detailFilterModel5 = this.mFilterModel;
            if (detailFilterModel5.f1462k != null || detailFilterModel5.f1461j != null) {
                queryBuilderL.filter(obj -> new o3.c(this).b(obj));
            }
        } else {
            queryBuilderL.equal(DetailEntity_.accountBookId, com.cxincx.jz.core.state.d.s().a().id);
            Property<DetailEntity> property4 = DetailEntity_.isPre;
            com.cxincx.jz.account.vm.e.d(queryBuilderL, property4, false, property4);
            i10 = -1;
        }
        if (i10 != -1) {
            if (i10 == -2) {
                queryBuilderL.in(DetailEntity_.detailType, new int[]{0, 1});
            } else {
                queryBuilderL.equal(DetailEntity_.detailType, i10);
            }
        }
        Query<DetailEntity> queryD = queryBuilderL.build();
        this.mQuery = queryD;
        this.mDataSubscription = queryD.subscribe()
                .transform(list -> transformData(list))
                .on(io.objectbox.android.AndroidScheduler.mainThread())
                .observer(data -> new o3.d(this).b(data));
    }

    public void loadHistory() {
        g.a(new i(2, this));
    }
    public void onCleared() {
        super.onCleared();
        io.objectbox.reactive.DataSubscription cVar = this.mDataSubscription;
        if (cVar != null) {
            cVar.cancel();
        }
        Query<DetailEntity> query = this.mQuery;
        if (query != null) {
            query.close();
        }
    }

    public void removeHistory(SearchHistoryEntity searchHistoryEntity) {
        List<SearchHistoryEntity> value = this.mHistory.getValue();
        if (value != null) {
            value.remove(searchHistoryEntity);
            this.mHistory.setValue(value);
        }
        g.a(new i(3, searchHistoryEntity));
    }
    public void setArguments(@NonNull Bundle bundle) {
        DetailEntity detailEntity;
        long j3 = bundle.getLong("init", -1L);
        if (j3 > 0) {
            DetailFilterModel detailFilterModel = new DetailFilterModel();
            this.mFilterModel = detailFilterModel;
            detailFilterModel.f1460i = new long[]{j3};
            return;
        }
        DetailFilterModel detailFilterModel2 = (DetailFilterModel) bundle.getParcelable("init2");
        if (detailFilterModel2 != null) {
            this.mFilterModel = detailFilterModel2;
            this.mBatchMode = true;
            long j4 = bundle.getLong("init3");
            if (j4 <= 0 || (detailEntity = (DetailEntity) com.cxincx.jz.core.db.h.n(DetailEntity.class).d(j4)) == null) {
                return;
            }
            selectItem(detailEntity);
        }
    }

    public void setFilterModel(DetailFilterModel detailFilterModel) {
        this.mFilterModel = detailFilterModel;
    }

    public void setForRefundSearch(boolean z4) {
        this.mForRefundSearch = z4;
    }

    public void setKeyWord(String str) {
        this.mKeyWord = str;
        loadData();
    }

    public void setSortByAmount(int i10) {
        this.mSortType = i10;
        List<DetailEntity> list = this.mDetailList;
        if (list != null) {
            this.mLiveData.setValue(transformData(list));
        }
    }
}
