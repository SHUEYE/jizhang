package com.ledger.jz.chart.vm;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.o;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.account.vm.e;
import com.ledger.jz.chart.ChartDetailListActivity;
import com.ledger.jz.chart.ChartListActivity;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.search.vm.SearchFilterSelectViewModel;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.DetailLinkEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.LocationEntity;
import com.ledger.jz.entity.LocationEntity_;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.setting.cycle.m;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import f1.b;
import h3.c;
import h3.i;
import h3.j;
import i3.a;
import io.objectbox.Property;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class ChartListViewModel extends BaseViewModel {
    public boolean mCustomDate;
    public String mCustomTitle;
    public Date mEndDate;
    public DetailFilterModel mFilterModel;
    public String mInitDateTitle;
    public int mPieItemCount;
    public Date mStartDate;
    public boolean mYearDate;
    public final MutableLiveData<List<a>> mLiveData = new MutableLiveData<>();
    public int mType = com.ledger.jz.R.string.chart_type_speeding_item;
    public boolean mPieNotPercent = false;
    public boolean mShowTimeWidget = true;
    public int mFrom = 0;
    public double mSumSpeeding = 0.0d;
    public double mSumIncome = 0.0d;
    public boolean mBalanceLineShowSpeedingIncome = AppConfigEntity.a("balance_line_si", false);

    /* JADX INFO: Access modifiers changed from: private */
    public QueryBuilder<DetailEntity> filter(QueryBuilder<DetailEntity> queryBuilder) {
        QueryBuilder<DetailEntity> queryBuilder2;
        DetailFilterModel detailFilterModel = this.mFilterModel;
        if (com.ledger.jz.utils.a.f2408b) {
            queryBuilder.equal(DetailEntity_.accountBookId, -1L);
            return queryBuilder;
        }
        if (detailFilterModel == null) {
            queryBuilder.equal(DetailEntity_.accountBookId, d.s().a().id);
            return queryBuilder;
        }
        long[] jArr = detailFilterModel.f1458f;
        if (jArr != null) {
            queryBuilder.in(DetailEntity_.accountBookId, jArr);
        }
        int i10 = detailFilterModel.f1470s;
        if (i10 != -1) {
            queryBuilder.equal(DetailEntity_.detailType, i10);
        }
        double d = detailFilterModel.c;
        if (d == -1.0d && detailFilterModel.d == -1.0d) {
            queryBuilder2 = queryBuilder;
        } else {
            double d7 = detailFilterModel.d;
            if (d7 == -1.0d) {
                d7 = Double.MAX_VALUE;
            }
            queryBuilder2 = queryBuilder;
            queryBuilder2.between(DetailEntity_.amount, d, d7);
        }
        int[] iArr = detailFilterModel.g;
        if (iArr != null) {
            queryBuilder2.in(DetailEntity_.from, iArr);
        }
        long[] jArr2 = detailFilterModel.f1459h;
        if (jArr2 != null) {
            queryBuilder2.in(DetailEntity_.itemTypeId, jArr2);
        }
        long[] jArr3 = detailFilterModel.f1460i;
        if (jArr3 != null) {
            queryBuilder2.in(DetailEntity_.accountId, jArr3);
            queryBuilder2.or();
            queryBuilder2.in(DetailEntity_.account2Id, detailFilterModel.f1460i);
        }
        long[] jArr4 = detailFilterModel.f1463l;
        if (jArr4 != null) {
            queryBuilder2.in(DetailEntity_.shopId, jArr4);
        }
        int[] iArr2 = detailFilterModel.f1465n;
        if (iArr2 != null) {
            queryBuilder2.in(DetailEntity_.currency, iArr2);
        }
        if (detailFilterModel.f1468q != null) {
            queryBuilder2.equal(DetailEntity_.isReimbursement, detailFilterModel.k());
        }
        if (detailFilterModel.f1466o) {
            queryBuilder2.greater(DetailEntity_.refundAmount, 0L);
        }
        if (detailFilterModel.f1467p) {
            queryBuilder2.greater(DetailEntity_.preferentialAmount, 0L);
        }
        if (detailFilterModel.f1474x) {
            Property<DetailEntity> property = DetailEntity_.img;
            queryBuilder2.notNull(property);
            queryBuilder2.notEqual(property, "{\"s\":[]}", QueryBuilder.StringOrder.CASE_SENSITIVE);
        }
        if (!TextUtils.isEmpty(detailFilterModel.f1457e)) {
            for (String str : detailFilterModel.f1457e.split(" ")) {
                if (!TextUtils.isEmpty(str)) {
                    queryBuilder2.contains(DetailEntity_.remark, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
                }
            }
        }
        if (!TextUtils.isEmpty(detailFilterModel.v)) {
            QueryBuilder queryBuilderB = queryBuilder2.link(DetailEntity_.location);
            Property<LocationEntity> property2 = LocationEntity_.address;
            String str2 = detailFilterModel.v;
            QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_INSENSITIVE;
            queryBuilderB.contains(property2, str2, stringOrder);
            queryBuilderB.or();
            queryBuilderB.contains(LocationEntity_.addressDetail, detailFilterModel.v, stringOrder);
        }
        if (!TextUtils.isEmpty(detailFilterModel.f1473w)) {
            queryBuilder2.link(DetailEntity_.link).contains(DetailLinkEntity_.name, detailFilterModel.f1473w, QueryBuilder.StringOrder.CASE_INSENSITIVE);
        }
        int[] iArr3 = detailFilterModel.f1465n;
        if (iArr3 != null) {
            queryBuilder2.in(DetailEntity_.currency, iArr3);
        }
        if (detailFilterModel.f1462k == null && detailFilterModel.f1461j == null) {
            return queryBuilder2;
        }
        queryBuilder2.filter(new o(detailFilterModel, 1));
        return queryBuilder2;
    }

    public void filterMemberAmount(List<DetailEntity> list) {
        HashSet<Long> onlyShowMember = getOnlyShowMember(this.mFilterModel);
        if (onlyShowMember != null) {
            for (DetailEntity detailEntity : list) {
                if (detailEntity.memberSumAmount == -1.0d) {
                    b.t(detailEntity, true);
                    detailEntity.memberSumAmount = 0.0d;
                    for (MemberEntity memberEntity : detailEntity.members) {
                        if (onlyShowMember.contains(Long.valueOf(memberEntity.id))) {
                            detailEntity.memberSumAmount += memberEntity.amount;
                        }
                    }
                }
            }
        }
    }

    public HashSet<Long> getOnlyShowMember(DetailFilterModel detailFilterModel) {
        long[] jArr;
        if (detailFilterModel == null || (jArr = detailFilterModel.f1462k) == null || jArr.length <= 0) {
            return null;
        }
        HashSet<Long> hashSet = new HashSet<>(detailFilterModel.f1462k.length);
        for (long j3 : detailFilterModel.f1462k) {
            hashSet.add(Long.valueOf(j3));
        }
        return hashSet;
    }

    public double getSum(List<DetailEntity> list) {
        double d = 0.0d;
        for (DetailEntity detailEntity : list) {
            double d7 = detailEntity.memberSumAmount;
            if (d7 == -1.0d) {
                d7 = detailEntity.amount - detailEntity.refundAmount;
            }
            d += d7;
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QueryBuilder<DetailEntity> query() {
        return query(this.mStartDate, this.mEndDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QueryBuilder<DetailEntity> query(Date date, Date date2) {
        int[] iArr;
        int[] iArr2;
        QueryBuilder<DetailEntity> queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        DetailFilterModel detailFilterModel = this.mFilterModel;
        if (detailFilterModel != null) {
            int[] iArr3 = detailFilterModel.f1471t;
            if (iArr3 != null && iArr3.length == 1) {
                if (iArr3[0] == 2) {
                    queryBuilderL.equal(DetailEntity_.isPre, true);
                } else {
                    Property<DetailEntity> property = DetailEntity_.isPre;
                    e.d(queryBuilderL, property, false, property);
                }
            }
        } else {
            Property<DetailEntity> property2 = DetailEntity_.isPre;
            e.d(queryBuilderL, property2, false, property2);
        }
        DetailFilterModel detailFilterModel2 = this.mFilterModel;
        if (detailFilterModel2 != null && (iArr2 = detailFilterModel2.f1472u) != null && iArr2.length == 1) {
            queryBuilderL.equal(DetailEntity_.refundAccountId, iArr2[0] == 1 ? -100L : 0L);
        }
        DetailFilterModel detailFilterModel3 = this.mFilterModel;
        if (detailFilterModel3 == null || (iArr = detailFilterModel3.f1464m) == null) {
            Property<DetailEntity> property3 = DetailEntity_.bx;
            queryBuilderL.isNull(property3);
            queryBuilderL.or();
            queryBuilderL.equal(property3, 0L);
        } else {
            queryBuilderL.in(DetailEntity_.bx, iArr);
        }
        if (this.mFrom != 1) {
            Property<DetailEntity> property4 = DetailEntity_.isNotInclude;
            queryBuilderL.isNull(property4);
            queryBuilderL.or();
            queryBuilderL.equal(property4, false);
        }
        if (date != null && date2 != null) {
            queryBuilderL.between(DetailEntity_.time, date, date2);
            return queryBuilderL;
        }
        if (date2 != null) {
            queryBuilderL.lessOrEqual(DetailEntity_.time, date2);
            return queryBuilderL;
        }
        if (date != null) {
            queryBuilderL.greaterOrEqual(DetailEntity_.time, date);
        }
        return queryBuilderL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBalanceDataByDay(List<DetailEntity> list) {
        long time;
        filterMemberAmount(list);
        ArrayList arrayList = new ArrayList();
        double d = 0.0d;
        this.mSumSpeeding = 0.0d;
        this.mSumIncome = 0.0d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.size() > 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(m.n(list.get(0).time));
            long time2 = m.o(list.get(list.size() - 1).time).getTime();
            do {
                linkedHashMap.put(DetailEntity.r(calendar.getTime()), new ArrayList());
                calendar.add(5, -1);
            } while (calendar.getTimeInMillis() >= time2);
        }
        for (DetailEntity detailEntity : list) {
            String strR = DetailEntity.r(detailEntity.time);
            if (linkedHashMap.containsKey(strR)) {
                ((List) linkedHashMap.get(strR)).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                linkedHashMap.put(strR, arrayList2);
            }
        }
        Calendar calendar2 = Calendar.getInstance();
        int i10 = calendar2.get(1);
        for (Map.Entry entry : ((java.util.Map<?, ?>) linkedHashMap).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            double d7 = d;
            double d10 = d7;
            for (DetailEntity detailEntity2 : list2) {
                int i11 = detailEntity2.detailType;
                if (i11 == 1) {
                    double d11 = detailEntity2.memberSumAmount;
                    if (d11 == -1.0d) {
                        d11 = detailEntity2.amount - detailEntity2.refundAmount;
                    }
                    d10 += d11;
                } else if (i11 == 0) {
                    double d12 = detailEntity2.memberSumAmount;
                    if (d12 == -1.0d) {
                        d12 = detailEntity2.amount - detailEntity2.refundAmount;
                    }
                    d7 += d12;
                }
            }
            this.mSumIncome += d10;
            this.mSumSpeeding += d7;
            if (list2.isEmpty()) {
                String[] strArrSplit = ((String) entry.getKey()).split("-");
                if (strArrSplit.length == 3) {
                    Date date = new Date();
                    date.setYear(Integer.parseInt(strArrSplit[0]));
                    date.setMonth(Integer.parseInt(strArrSplit[1]));
                    date.setDate(Integer.parseInt(strArrSplit[2]));
                    time = date.getTime();
                } else {
                    time = 0;
                }
            } else {
                time = ((DetailEntity) list2.get(0)).time.getTime();
            }
            calendar2.setTimeInMillis(time);
            a aVar = new a(calendar2.get(1) == i10 ? o1.h.p(time) : o1.h.j(time, "yyyy.MM.dd"), d7, d10);
            aVar.f6480h = time;
            aVar.f6478e = list2.size();
            arrayList.add(aVar);
            d = 0.0d;
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBalanceDataByMonth(List<DetailEntity> list) {
        filterMemberAmount(list);
        ArrayList arrayList = new ArrayList();
        double d = 0.0d;
        this.mSumSpeeding = 0.0d;
        this.mSumIncome = 0.0d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.size() > 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(m.n(list.get(0).time));
            long time = m.o(list.get(list.size() - 1).time).getTime();
            do {
                linkedHashMap.put(DetailEntity.s(calendar.getTime()), new ArrayList());
                calendar.add(2, -1);
            } while (calendar.getTimeInMillis() >= time);
        }
        for (DetailEntity detailEntity : list) {
            String strS = DetailEntity.s(detailEntity.time);
            if (linkedHashMap.containsKey(strS)) {
                ((List) linkedHashMap.get(strS)).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                linkedHashMap.put(strS, arrayList2);
            }
        }
        for (Map.Entry entry : ((java.util.Map<?, ?>) linkedHashMap).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            double d7 = d;
            double d10 = d7;
            for (DetailEntity detailEntity2 : list2) {
                int i10 = detailEntity2.detailType;
                if (i10 == 1) {
                    double d11 = detailEntity2.memberSumAmount;
                    if (d11 == -1.0d) {
                        d11 = detailEntity2.amount - detailEntity2.refundAmount;
                    }
                    d10 += d11;
                } else if (i10 == 0) {
                    double d12 = detailEntity2.memberSumAmount;
                    if (d12 == -1.0d) {
                        d12 = detailEntity2.amount - detailEntity2.refundAmount;
                    }
                    d7 += d12;
                }
            }
            this.mSumIncome += d10;
            this.mSumSpeeding += d7;
            long jO = list2.isEmpty() ? DetailEntity.o((String) entry.getKey()) : com.ledger.jz.core.util.d.p(((DetailEntity) list2.get(0)).time).getTime();
            a aVar = new a(o1.h.t(jO), d7, d10);
            aVar.f6480h = jO;
            aVar.f6478e = list2.size();
            arrayList.add(aVar);
            d = 0.0d;
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBalanceDataByYear(List<DetailEntity> list) {
        long time;
        filterMemberAmount(list);
        ArrayList arrayList = new ArrayList();
        double d = 0.0d;
        this.mSumSpeeding = 0.0d;
        this.mSumIncome = 0.0d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.size() > 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(m.n(list.get(0).time));
            long time2 = m.o(list.get(list.size() - 1).time).getTime();
            do {
                linkedHashMap.put(String.valueOf(calendar.getTime().getYear()), new ArrayList());
                calendar.add(1, -1);
            } while (calendar.getTimeInMillis() >= time2);
        }
        for (DetailEntity detailEntity : list) {
            String strValueOf = String.valueOf(detailEntity.time.getYear());
            if (linkedHashMap.containsKey(strValueOf)) {
                ((List) linkedHashMap.get(strValueOf)).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                linkedHashMap.put(strValueOf, arrayList2);
            }
        }
        for (Map.Entry entry : ((java.util.Map<?, ?>) linkedHashMap).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            double d7 = d;
            double d10 = d7;
            for (DetailEntity detailEntity2 : list2) {
                int i10 = detailEntity2.detailType;
                if (i10 == 1) {
                    double d11 = detailEntity2.memberSumAmount;
                    if (d11 == -1.0d) {
                        d11 = detailEntity2.amount - detailEntity2.refundAmount;
                    }
                    d10 += d11;
                } else if (i10 == 0) {
                    double d12 = detailEntity2.memberSumAmount;
                    if (d12 == -1.0d) {
                        d12 = detailEntity2.amount - detailEntity2.refundAmount;
                    }
                    d7 += d12;
                }
            }
            this.mSumIncome += d10;
            this.mSumSpeeding += d7;
            if (list2.isEmpty()) {
                String str = (String) entry.getKey();
                Date date = new Date();
                date.setYear(Integer.parseInt(str));
                time = date.getTime();
            } else {
                time = ((DetailEntity) list2.get(0)).time.getTime();
            }
            a aVar = new a(o1.h.r(time), d7, d10);
            aVar.f6480h = time;
            aVar.f6478e = list2.size();
            arrayList.add(aVar);
            d = 0.0d;
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataByAccount(List<DetailEntity> list, int i10) {
        filterMemberAmount(list);
        ArrayList<a> arrayList = new ArrayList();
        if (i10 == 0) {
            this.mSumSpeeding = 0.0d;
        } else {
            this.mSumIncome = 0.0d;
        }
        HashMap map = new HashMap();
        for (DetailEntity detailEntity : list) {
            AccountEntity target = detailEntity.account.getTarget();
            if (map.containsKey(target)) {
                ((List) map.get(target)).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                map.put(target, arrayList2);
            }
        }
        for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            if (!list2.isEmpty()) {
                AccountEntity accountEntity = (AccountEntity) entry.getKey();
                double sum = getSum(list2);
                if (i10 == 1) {
                    this.mSumIncome += sum;
                } else if (i10 == 0) {
                    this.mSumSpeeding += sum;
                }
                if (sum > 0.0d) {
                    arrayList.add(new a(accountEntity.name, sum, accountEntity, accountEntity.id, list2.size()));
                }
            }
        }
        Collections.sort(arrayList);
        double d = i10 == 1 ? this.mSumIncome : this.mSumSpeeding;
        if (d > 0.0d) {
            for (a aVar : arrayList) {
                aVar.d = (aVar.f6486b / d) * 100.0d;
            }
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataByMember(List<DetailEntity> list, int i10) {
        AccountBookEntity accountBookEntity;
        long[] jArr;
        ArrayList<a> arrayList = new ArrayList();
        double d = 0.0d;
        if (i10 == 0) {
            this.mSumSpeeding = 0.0d;
        } else {
            this.mSumIncome = 0.0d;
        }
        HashMap map = new HashMap();
        for (DetailEntity detailEntity : list) {
            b.t(detailEntity, true);
            for (MemberEntity memberEntity : detailEntity.members) {
                DetailFilterModel detailFilterModel = this.mFilterModel;
                if (detailFilterModel == null || (jArr = detailFilterModel.f1462k) == null || k0.a.A(jArr, memberEntity.id)) {
                    if (map.containsKey(memberEntity)) {
                        ((List) map.get(memberEntity)).add(Double.valueOf(memberEntity.amount));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Double.valueOf(memberEntity.amount));
                        map.put(memberEntity, arrayList2);
                    }
                }
            }
        }
        DetailFilterModel detailFilterModel2 = this.mFilterModel;
        boolean z4 = detailFilterModel2 != null && SearchFilterSelectViewModel.isNeedAppendBookName(detailFilterModel2.f1458f);
        for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
            List list2 = (List) entry.getValue();
            if (!list2.isEmpty()) {
                MemberEntity memberEntity2 = (MemberEntity) entry.getKey();
                Iterator it = list2.iterator();
                double dDoubleValue = d;
                while (it.hasNext()) {
                    dDoubleValue += ((Double) it.next()).doubleValue();
                }
                if (i10 == 1) {
                    this.mSumIncome += dDoubleValue;
                } else if (i10 == 0) {
                    this.mSumSpeeding += dDoubleValue;
                }
                if (dDoubleValue > d) {
                    String str = (!z4 || memberEntity2.bookId <= 0 || (accountBookEntity = (AccountBookEntity) h.n(AccountBookEntity.class).d(memberEntity2.bookId)) == null) ? memberEntity2.name : "[" + accountBookEntity.name + "] " + memberEntity2.name;
                    arrayList.add(new a(str, dDoubleValue, memberEntity2, memberEntity2.id, list2.size()));
                }
                d = d;
            }
        }
        double d7 = d;
        Collections.sort(arrayList);
        double d10 = i10 == 1 ? this.mSumIncome : this.mSumSpeeding;
        if (d10 > d7) {
            for (a aVar : arrayList) {
                aVar.d = (aVar.f6486b / d10) * 100.0d;
            }
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataByMonth(List<DetailEntity> list, int i10) {
        int i11 = 0;
        filterMemberAmount(list);
        ArrayList<a> arrayList = new ArrayList();
        double d = 0.0d;
        if (i10 == 0) {
            this.mSumSpeeding = 0.0d;
        } else {
            this.mSumIncome = 0.0d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.size() > 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(m.n(list.get(0).time));
            long time = m.o(list.get(list.size() - 1).time).getTime();
            do {
                linkedHashMap.put(DetailEntity.s(calendar.getTime()), new ArrayList());
                calendar.add(2, -1);
            } while (calendar.getTimeInMillis() >= time);
        }
        for (DetailEntity detailEntity : list) {
            String strS = DetailEntity.s(detailEntity.time);
            if (linkedHashMap.containsKey(strS)) {
                ((List) linkedHashMap.get(strS)).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                linkedHashMap.put(strS, arrayList2);
            }
        }
        for (Map.Entry entry : ((java.util.Map<?, ?>) linkedHashMap).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            double sum = getSum(list2);
            if (i10 == 1) {
                this.mSumIncome += sum;
            } else if (i10 == 0) {
                this.mSumSpeeding += sum;
            }
            long jO = list2.isEmpty() ? DetailEntity.o((String) entry.getKey()) : com.ledger.jz.core.util.d.p(list2.get(i11).time).getTime();
            String strT = o1.h.t(jO);
            int i12 = i11;
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(jO);
            a aVar = new a(strT, sum, String.valueOf(calendar2.get(2) + 1), 0L, 0);
            aVar.f6480h = jO;
            aVar.f6478e = list2.size();
            arrayList.add(aVar);
            i11 = i12;
            d = d;
        }
        int i13 = i11;
        double d7 = d;
        double d10 = i10 == 1 ? this.mSumIncome : this.mSumSpeeding;
        if (d10 > d7) {
            for (a aVar2 : arrayList) {
                aVar2.d = (aVar2.f6486b / d10) * 100.0d;
            }
        }
        for (int i14 = i13; i14 < arrayList.size(); i14++) {
            if (i14 == arrayList.size() - 1) {
                ((a) arrayList.get(i14)).f6484l = "";
            } else {
                StringBuilder sb = new StringBuilder();
                double dA = com.ledger.jz.core.util.d.A(((a) arrayList.get(i14 + 1)).f6486b);
                double dA2 = com.ledger.jz.core.util.d.A(((a) arrayList.get(i14)).f6486b - dA);
                if (dA2 == d7) {
                    ((a) arrayList.get(i14)).f6484l = "";
                } else {
                    if (dA2 > d7) {
                        sb.append(" ↑ ");
                    } else if (dA2 < d7) {
                        sb.append(" ↓ ");
                    }
                    if (dA > d7) {
                        double dAbs = (Math.abs(dA2) / dA) * 100.0d;
                        Locale locale = Locale.getDefault();
                        Object[] objArr = new Object[1];
                        objArr[i13] = Double.valueOf(dAbs);
                        sb.append(String.format(locale, "%.2f%%", objArr));
                    }
                    ((a) arrayList.get(i14)).f6484l = sb.toString();
                }
            }
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataByShop(List<DetailEntity> list, int i10) {
        ShopEntity target = null;
        filterMemberAmount(list);
        ArrayList<a> arrayList = new ArrayList();
        double d = 0.0d;
        if (i10 == 0) {
            this.mSumSpeeding = 0.0d;
        } else {
            this.mSumIncome = 0.0d;
        }
        boolean zA = AppConfigEntity.a("hide_shop_none", false);
        ShopEntity shopEntity = new ShopEntity("无商家", -1L, -1L);
        shopEntity.id = 0L;
        HashMap map = new HashMap();
        for (DetailEntity detailEntity : list) {
            if (detailEntity.shop.getTarget() != null) {
                target = detailEntity.shop.getTarget();
            } else if (!zA) {
                target = shopEntity;
            }
            if (map.containsKey(target)) {
                ((List) map.get(target)).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                map.put(target, arrayList2);
            }
        }
        DetailFilterModel detailFilterModel = this.mFilterModel;
        boolean z4 = detailFilterModel != null && SearchFilterSelectViewModel.isNeedAppendBookName(detailFilterModel.f1458f);
        for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            if (!list2.isEmpty()) {
                ShopEntity shopEntity2 = (ShopEntity) entry.getKey();
                double sum = getSum(list2);
                if (i10 == 1) {
                    this.mSumIncome += sum;
                } else if (i10 == 0) {
                    this.mSumSpeeding += sum;
                }
                if (sum > d) {
                    a aVar = new a((!z4 || shopEntity2.id <= 0) ? shopEntity2.name : "[" + list2.get(0).f().name + "] " + shopEntity2.name, sum, shopEntity2, shopEntity2.id, list2.size());
                    aVar.c = shopEntity2.id == 0;
                    arrayList.add(aVar);
                }
                d = d;
            }
        }
        double d7 = d;
        Collections.sort(arrayList);
        double d10 = i10 == 1 ? this.mSumIncome : this.mSumSpeeding;
        if (d10 > d7) {
            for (a aVar2 : arrayList) {
                aVar2.d = (aVar2.f6486b / d10) * 100.0d;
            }
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataByTag(List<DetailEntity> list, int i10) {
        boolean z4;
        String string;
        long[] jArr;
        long[] jArr2;
        filterMemberAmount(list);
        ArrayList<a> arrayList = new ArrayList();
        double d = 0.0d;
        if (i10 == 0) {
            this.mSumSpeeding = 0.0d;
        } else {
            this.mSumIncome = 0.0d;
        }
        HashMap map = new HashMap();
        boolean zA = AppConfigEntity.a("hide_tag_none", false);
        TagEntity tagEntity = new TagEntity("无标签", -1L, 0, -1L);
        tagEntity.id = 0L;
        for (DetailEntity detailEntity : list) {
            if (zA && !k0.a.C(detailEntity.tags)) {
                d = d;
                tagEntity = tagEntity;
            } else if (i10 == 1) {
                d = d;
                double d7 = this.mSumIncome;
                double d10 = detailEntity.memberSumAmount;
                if (d10 == -1.0d) {
                    d10 = detailEntity.amount - detailEntity.refundAmount;
                }
                this.mSumIncome = d7 + d10;
            } else {
                d = d;
                tagEntity = tagEntity;
                if (i10 == 0) {
                    double d11 = this.mSumSpeeding;
                    double d12 = detailEntity.memberSumAmount;
                    if (d12 == -1.0d) {
                        d12 = detailEntity.amount - detailEntity.refundAmount;
                    }
                    this.mSumSpeeding = d11 + d12;
                }
            }
            if (zA || !k0.a.B(detailEntity.tags)) {
                tagEntity = tagEntity;
                for (TagEntity tagEntity2 : detailEntity.tags) {
                    DetailFilterModel detailFilterModel = this.mFilterModel;
                    if (detailFilterModel == null || (jArr = detailFilterModel.f1461j) == null || k0.a.A(jArr, tagEntity2.id)) {
                        if (map.containsKey(tagEntity2)) {
                            ((List) map.get(tagEntity2)).add(detailEntity);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(detailEntity);
                            map.put(tagEntity2, arrayList2);
                        }
                    }
                }
            } else {
                DetailFilterModel detailFilterModel2 = this.mFilterModel;
                if (detailFilterModel2 == null || (jArr2 = detailFilterModel2.f1461j) == null || k0.a.A(jArr2, 0L)) {
                    tagEntity = tagEntity;
                    if (map.containsKey(tagEntity)) {
                        ((List) map.get(tagEntity)).add(detailEntity);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(detailEntity);
                        map.put(tagEntity, arrayList3);
                    }
                } else {
                    tagEntity = tagEntity;
                }
            }
        }
        double d13 = d;
        DetailFilterModel detailFilterModel3 = this.mFilterModel;
        boolean z7 = detailFilterModel3 != null && SearchFilterSelectViewModel.isNeedAppendBookName(detailFilterModel3.f1458f);
        for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            if (!list2.isEmpty()) {
                TagEntity tagEntity3 = (TagEntity) entry.getKey();
                double sum = getSum(list2);
                if (sum > d13) {
                    if (!z7 || tagEntity3.id <= 0) {
                        z4 = false;
                        string = tagEntity3.name;
                    } else {
                        StringBuilder sb = new StringBuilder("[");
                        z4 = false;
                        sb.append(list2.get(0).f().name);
                        sb.append("] ");
                        sb.append(tagEntity3.name);
                        string = sb.toString();
                    }
                    a aVar = new a(string, sum, tagEntity3, tagEntity3.id, ((List) entry.getValue()).size());
                    aVar.c = tagEntity3.id == 0 ? true : z4;
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList);
        double d14 = i10 == 1 ? this.mSumIncome : this.mSumSpeeding;
        if (d14 > d13) {
            for (a aVar2 : arrayList) {
                aVar2.d = (aVar2.f6486b / d14) * 100.0d;
            }
        }
        this.mLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataByType(List<DetailEntity> list, int i10, boolean z4) {
        filterMemberAmount(list);
        ArrayList<a> arrayList = new ArrayList();
        if (i10 == 0) {
            this.mSumSpeeding = 0.0d;
        } else {
            this.mSumIncome = 0.0d;
        }
        HashMap map = new HashMap();
        for (DetailEntity detailEntity : list) {
            long targetId = z4 ? detailEntity.itemType.getTargetId() : detailEntity.type.getTargetId();
            if (map.containsKey(Long.valueOf(targetId))) {
                ((List) map.get(Long.valueOf(targetId))).add(detailEntity);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(detailEntity);
                map.put(Long.valueOf(targetId), arrayList2);
            }
        }
        DetailFilterModel detailFilterModel = this.mFilterModel;
        boolean z7 = detailFilterModel != null && SearchFilterSelectViewModel.isNeedAppendBookName(detailFilterModel.f1458f);
        for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
            List<DetailEntity> list2 = (List) entry.getValue();
            if (!list2.isEmpty()) {
                DetailEntity detailEntity2 = list2.get(0);
                String str = z4 ? detailEntity2.itemTypeName : detailEntity2.typeName;
                if (TextUtils.isEmpty(str)) {
                    DetailEntity detailEntity3 = list2.get(0);
                    str = z4 ? detailEntity3.itemType.getTarget().name : detailEntity3.type.getTarget().name;
                }
                if (z7) {
                    str = "[" + list2.get(0).f().name + "] " + str;
                }
                String str2 = str;
                double sum = getSum(list2);
                if (i10 == 1) {
                    this.mSumIncome += sum;
                } else if (i10 == 0) {
                    this.mSumSpeeding += sum;
                }
                if (sum > 0.0d) {
                    DetailEntity detailEntity4 = list2.get(0);
                    if (z4) {
                        arrayList.add(new a(str2, sum, detailEntity4.itemType.getTarget(), ((Long) entry.getKey()).longValue(), list2.size()));
                    } else {
                        arrayList.add(new a(str2, sum, detailEntity4.type.getTarget(), ((Long) entry.getKey()).longValue(), list2.size()));
                    }
                }
            }
        }
        Collections.sort(arrayList);
        double d = i10 == 1 ? this.mSumIncome : this.mSumSpeeding;
        if (d > 0.0d) {
            for (a aVar : arrayList) {
                aVar.d = (aVar.f6486b / d) * 100.0d;
            }
        }
        this.mLiveData.postValue(arrayList);
    }

    public ChartDetailListActivity.Params createChartDetailParams(a aVar) {
        ChartDetailListActivity.Params params = new ChartDetailListActivity.Params();
        params.f1265b = isSpeedingType();
        params.f1264a = !isShowLineChart();
        params.c = aVar.f6485a;
        params.d = this.mYearDate;
        params.f1266e = this.mCustomDate;
        return params;
    }

    public DetailQueryModel createSearchModel(a aVar) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = aVar.f6485a;
        detailQueryModel.c = false;
        DetailFilterModel detailFilterModel = this.mFilterModel;
        detailQueryModel.f1565z = (detailFilterModel == null || detailFilterModel.f1464m == null) ? false : true;
        int i10 = this.mFrom;
        detailQueryModel.B = i10 != 1;
        detailQueryModel.A = i10 == 1;
        detailQueryModel.f1545b = com.ledger.jz.R.string.chart_detail_empty_tip;
        detailQueryModel.H = (detailFilterModel == null || detailFilterModel.l()) ? null : this.mFilterModel;
        detailQueryModel.d = !detailQueryModel.f1565z;
        int i11 = this.mType;
        int i12 = com.ledger.jz.R.string.chart_type_speeding;
        long j3 = aVar.f6479f;
        if (i11 == i12 || i11 == com.ledger.jz.R.string.chart_type_income_big) {
            detailQueryModel.f1553m = j3;
            detailQueryModel.f1548h = this.mStartDate;
            detailQueryModel.f1549i = this.mEndDate;
            return detailQueryModel;
        }
        if (i11 == com.ledger.jz.R.string.chart_type_speeding_item || i11 == com.ledger.jz.R.string.chart_type_income) {
            detailQueryModel.f1551k = j3;
            detailQueryModel.f1548h = this.mStartDate;
            detailQueryModel.f1549i = this.mEndDate;
            return detailQueryModel;
        }
        if (i11 == com.ledger.jz.R.string.chart_type_speeding_month) {
            detailQueryModel.f1554n = 0;
            Date date = new Date(aVar.f6480h);
            detailQueryModel.f1548h = com.ledger.jz.core.util.d.p(date);
            detailQueryModel.f1549i = com.ledger.jz.core.util.d.m(date);
            detailQueryModel.f1544a += BaseApplication.f1092a.getString(com.ledger.jz.R.string.speeding);
            return detailQueryModel;
        }
        if (i11 == com.ledger.jz.R.string.chart_type_income_month) {
            detailQueryModel.f1554n = 1;
            Date date2 = new Date(aVar.f6480h);
            detailQueryModel.f1548h = com.ledger.jz.core.util.d.p(date2);
            detailQueryModel.f1549i = com.ledger.jz.core.util.d.m(date2);
            detailQueryModel.f1544a += BaseApplication.f1092a.getString(com.ledger.jz.R.string.income);
            return detailQueryModel;
        }
        if (i11 == com.ledger.jz.R.string.chart_type_balance) {
            detailQueryModel.d = true;
            Date date3 = new Date(aVar.f6480h);
            detailQueryModel.f1548h = com.ledger.jz.core.util.d.p(date3);
            detailQueryModel.f1549i = com.ledger.jz.core.util.d.m(date3);
            return detailQueryModel;
        }
        if (i11 == com.ledger.jz.R.string.chart_type_balance_day) {
            detailQueryModel.d = true;
            if (aVar.f6480h > 0) {
                Date date4 = new Date(aVar.f6480h);
                detailQueryModel.f1548h = m.o(date4);
                detailQueryModel.f1549i = m.n(date4);
                return detailQueryModel;
            }
        } else if (i11 == com.ledger.jz.R.string.chart_type_balance_year) {
            detailQueryModel.d = true;
            if (aVar.f6480h > 0) {
                Date date5 = new Date(aVar.f6480h);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date5);
                detailQueryModel.f1548h = m.v(calendar);
                detailQueryModel.f1549i = m.u(date5);
                return detailQueryModel;
            }
        } else {
            int i13 = com.ledger.jz.R.string.chart_type_income_member;
            if (i11 == i13 || i11 == com.ledger.jz.R.string.chart_type_speeding_member) {
                detailQueryModel.f1556p = j3;
                detailQueryModel.f1548h = this.mStartDate;
                detailQueryModel.f1549i = this.mEndDate;
                detailQueryModel.f1554n = i11 == i13 ? 1 : 0;
                detailQueryModel.f1545b = com.ledger.jz.R.string.chart_detail_empty_tip_member;
                return detailQueryModel;
            }
            int i14 = com.ledger.jz.R.string.chart_type_income_account;
            if (i11 == i14 || i11 == com.ledger.jz.R.string.chart_type_speeding_account) {
                detailQueryModel.v = j3;
                detailQueryModel.f1548h = this.mStartDate;
                detailQueryModel.f1549i = this.mEndDate;
                detailQueryModel.f1554n = i11 == i14 ? 1 : 0;
                detailQueryModel.f1545b = com.ledger.jz.R.string.chart_detail_empty_tip_account;
                return detailQueryModel;
            }
            int i15 = com.ledger.jz.R.string.chart_type_income_tag;
            if (i11 == i15 || i11 == com.ledger.jz.R.string.chart_type_speeding_tag) {
                detailQueryModel.f1560t = j3;
                detailQueryModel.f1548h = this.mStartDate;
                detailQueryModel.f1549i = this.mEndDate;
                detailQueryModel.f1554n = i11 == i15 ? 1 : 0;
                detailQueryModel.f1545b = com.ledger.jz.R.string.chart_detail_empty_tip_tag;
                return detailQueryModel;
            }
            int i16 = com.ledger.jz.R.string.chart_type_income_shop;
            if (i11 == i16 || i11 == com.ledger.jz.R.string.chart_type_speeding_shop) {
                detailQueryModel.f1558r = j3;
                detailQueryModel.f1548h = this.mStartDate;
                detailQueryModel.f1549i = this.mEndDate;
                detailQueryModel.f1554n = i11 == i16 ? 1 : 0;
                detailQueryModel.f1545b = com.ledger.jz.R.string.chart_detail_empty_tip_shop;
                return detailQueryModel;
            }
        }
        return detailQueryModel;
    }

    public String getAvg(double d) {
        String str;
        if (this.mLiveData.getValue() == null || this.mLiveData.getValue().isEmpty()) {
            return "";
        }
        if (isBalanceDayType()) {
            str = "日均 ";
        } else {
            str = isBalanceYearType() ? "年均 " : "月均 ";
        }
        int size = this.mLiveData.getValue().size();
        StringBuilder sbV = f.v(str);
        sbV.append(com.ledger.jz.utils.b.e(d / ((double) size)));
        return sbV.toString();
    }

    public int getChartPickerDialogType() {
        int i10 = this.mFrom;
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 2) {
            return 1;
        }
        return i10 == 3 ? 2 : 0;
    }

    public String getCustomTitle() {
        return this.mCustomTitle;
    }

    public String getDate() {
        if (this.mCustomDate) {
            return com.ledger.jz.widget.datepicker.h.a(this.mStartDate, this.mEndDate);
        }
        return this.mYearDate ? o1.h.r(this.mStartDate.getTime()) : o1.h.t(this.mStartDate.getTime());
    }

    public String getDateCn() {
        if (this.mCustomDate) {
            return com.ledger.jz.widget.datepicker.h.a(this.mStartDate, this.mEndDate);
        }
        return this.mYearDate ? o1.h.s(this.mStartDate.getTime()) : o1.h.u(this.mStartDate.getTime());
    }

    public int getDateType() {
        if (isCustomDate()) {
            return 2;
        }
        return isYearDate() ? 1 : 0;
    }

    public Date getEndDate() {
        return this.mEndDate;
    }

    public String getEveryMonthTypeSubtitle() {
        if (this.mLiveData.getValue() == null || this.mLiveData.getValue().isEmpty()) {
            return "";
        }
        int size = this.mLiveData.getValue().size();
        double d = isIncomeType() ? this.mSumIncome : this.mSumSpeeding;
        return size + "个月平均" + (isIncomeType() ? "收入 " : "支出 ") + com.ledger.jz.utils.b.e(d / ((double) size));
    }

    public DetailFilterModel getFilterModel() {
        return this.mFilterModel;
    }

    public int getFrom() {
        return this.mFrom;
    }

    public String getInitDateTitle() {
        String str = this.mInitDateTitle;
        return str == null ? getDate() : str;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x0121 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
    // Verified restoration copied from java-methods/com/ledger/jz/chart/vm/ChartListViewModel.java; raw DEX member names.
    // Restoration source copied from java-methods/com/ledger/jz/chart/vm/ChartListViewModel.java; raw DEX member names. See current build validation report.
    public com.github.mikephil.charting.data.LineData getLineChartData(
        android.content.Context context,
        com.github.mikephil.charting.charts.LineChart chart,
        java.util.List<i3.a> items) {
    java.util.ArrayList<String> labels = new java.util.ArrayList<>(items.size());
    int interval = items.size() > 7 ? items.size() / 7 + 1 : 1;
    if (!isBalanceType()) {
        java.util.ArrayList<com.github.mikephil.charting.data.Entry> entries =
                new java.util.ArrayList<>(items.size());
        String previous = null;
        int nextLabel = 0;
        for (int index = 0; index < items.size(); index++) {
            i3.a item = items.get(items.size() - 1 - index);
            h3.c tooltip = new h3.c();
            tooltip.f6322a = o1.h.t(item.f6480h);
            if (this.mType == com.ledger.jz.R.string.chart_type_speeding_month) {
                tooltip.f6323b = com.ledger.jz.utils.b.e(item.f6486b);
            } else {
                tooltip.c = com.ledger.jz.utils.b.e(item.f6486b);
            }
            entries.add(new com.github.mikephil.charting.data.Entry(index, (float) item.f6486b, tooltip));
            if (nextLabel == index) {
                String label = o1.h.o(item.f6480h);
                if (label.equals(previous)) {
                    labels.add("");
                } else {
                    labels.add(label);
                    previous = label;
                }
                nextLabel += interval;
            } else {
                labels.add("");
            }
        }
        chart.getXAxis().setValueFormatter(new h3.i(labels, 1));
        com.github.mikephil.charting.data.LineDataSet dataSet;
        if (this.mType == com.ledger.jz.R.string.chart_type_speeding_month) {
            dataSet = new com.github.mikephil.charting.data.LineDataSet(entries, "支出");
            h3.j.h(context, dataSet, com.ledger.jz.R.id.chart_speeding_line, true);
        } else {
            dataSet = new com.github.mikephil.charting.data.LineDataSet(entries, "收入");
            h3.j.h(context, dataSet, com.ledger.jz.R.id.chart_income_line, true);
        }
        return new com.github.mikephil.charting.data.LineData(
                new com.github.mikephil.charting.interfaces.datasets.ILineDataSet[]{dataSet});
    }

    boolean separate = this.mBalanceLineShowSpeedingIncome;
    java.util.List<com.github.mikephil.charting.data.Entry> expenses;
    java.util.List<com.github.mikephil.charting.data.Entry> incomes;
    java.util.List<com.github.mikephil.charting.data.Entry> balances;
    if (separate) {
        expenses = new java.util.ArrayList<>(items.size());
        incomes = new java.util.ArrayList<>(items.size());
        balances = null;
    } else {
        balances = new java.util.ArrayList<>(items.size());
        expenses = null;
        incomes = null;
    }
    boolean year = isBalanceYearType();
    boolean dayLabel = !this.mYearDate && isBalanceDayType();
    String previous = null;
    int nextLabel = 0;
    for (int index = 0; index < items.size(); index++) {
        i3.a item = items.get(items.size() - 1 - index);
        h3.c tooltip = new h3.c();
        tooltip.f6322a = isBalanceDayType() ? o1.h.v(item.f6480h) : o1.h.t(item.f6480h);
        tooltip.f6323b = com.ledger.jz.utils.b.e(item.f6481i);
        double income = item.f6482j;
        tooltip.c = com.ledger.jz.utils.b.e(income);
        double balance = item.f6483k;
        tooltip.d = com.ledger.jz.utils.b.e(balance);
        if (separate) {
            expenses.add(new com.github.mikephil.charting.data.Entry(index, (float) item.f6481i, tooltip));
            incomes.add(new com.github.mikephil.charting.data.Entry(index, (float) income, tooltip));
        } else {
            balances.add(new com.github.mikephil.charting.data.Entry(index, (float) balance, tooltip));
        }
        if (nextLabel == index) {
            String label;
            if (year) {
                label = o1.h.s(item.f6480h);
            } else if (dayLabel) {
                java.util.Calendar calendar = java.util.Calendar.getInstance();
                calendar.setTimeInMillis(item.f6480h);
                label = calendar.get(java.util.Calendar.DAY_OF_MONTH) + "日";
            } else {
                label = o1.h.o(item.f6480h);
            }
            if (label.equals(previous)) {
                labels.add("");
            } else {
                labels.add(label);
                previous = label;
            }
            nextLabel += interval;
        } else {
            labels.add("");
        }
    }
    chart.getXAxis().setValueFormatter(new h3.i(labels, 1));
    if (separate) {
        com.github.mikephil.charting.data.LineDataSet expenseSet =
                new com.github.mikephil.charting.data.LineDataSet(expenses, "支出");
        h3.j.h(context, expenseSet, com.ledger.jz.R.id.chart_speeding_line, false);
        com.github.mikephil.charting.data.LineDataSet incomeSet =
                new com.github.mikephil.charting.data.LineDataSet(incomes, "收入");
        h3.j.h(context, incomeSet, com.ledger.jz.R.id.chart_income_line, false);
        return new com.github.mikephil.charting.data.LineData(
                new com.github.mikephil.charting.interfaces.datasets.ILineDataSet[]{expenseSet, incomeSet});
    }
    com.github.mikephil.charting.data.LineDataSet balanceSet =
            new com.github.mikephil.charting.data.LineDataSet(balances, "结余");
    h3.j.h(context, balanceSet, com.ledger.jz.R.id.chart_balance_line, true);
    return new com.github.mikephil.charting.data.LineData(
            new com.github.mikephil.charting.interfaces.datasets.ILineDataSet[]{balanceSet});
}

    public MutableLiveData<List<a>> getLiveData() {
        return this.mLiveData;
    }

    public String getNormalTypeAmount() {
        if (isIncomeType()) {
            return com.ledger.jz.utils.b.e(this.mSumIncome);
        }
        return isSpeedingType() ? com.ledger.jz.utils.b.e(this.mSumSpeeding) : "";
    }

    public int getNormalTypeAmountColor(Context context) {
        return DetailEntity.q(context, isIncomeType() ? 1 : 0, 0, false);
    }

    public String getNormalTypeSubtitle() {
        int i10;
        if (this.mYearDate || !((i10 = this.mType) == com.ledger.jz.R.string.chart_type_speeding_month || i10 == com.ledger.jz.R.string.chart_type_income_month)) {
            if (isIncomeType()) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_income_sum, getDateCn());
            }
            return isSpeedingType() ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_speeding_sum, getDateCn()) : "";
        }
        return o1.h.u(com.ledger.jz.core.util.d.p(m.g(this.mStartDate)).getTime()) + "-" + o1.h.u(com.ledger.jz.core.util.d.p(this.mEndDate).getTime());
    }

    public PieData getPieChartData(Context context, PieChart pieChart, List<a> list, boolean z4) {
        PieDataSet pieDataSetA;
        List<PieEntry> amountTopList = ChartViewModel.getAmountTopList(list, this.mPieItemCount, this.mPieNotPercent, true, null, true);
        if (k0.a.C(amountTopList)) {
            pieDataSetA = new PieDataSet(amountTopList, null);
            j.k(context, pieDataSetA, z4);
        } else {
            pieDataSetA = j.a();
            int color = context.getColor(com.ledger.jz.R.color.pie_chart_1_50);
            pieDataSetA.setDrawIcons(false);
            pieDataSetA.setDrawValues(false);
            pieDataSetA.setColors(color);
        }
        return new PieData(pieDataSetA);
    }

    public int getPieItemCount() {
        return this.mPieItemCount;
    }

    public Date getStartDate() {
        return this.mStartDate;
    }

    public double getSumIncome() {
        return this.mSumIncome;
    }

    public double getSumSpeeding() {
        return this.mSumSpeeding;
    }

    public int getType() {
        return this.mType;
    }

    public boolean isAccountType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_income_account || i10 == com.ledger.jz.R.string.chart_type_speeding_account;
    }

    public boolean isBalanceDayType() {
        return this.mType == com.ledger.jz.R.string.chart_type_balance_day;
    }

    public boolean isBalanceLineShowSpeedingIncome() {
        return this.mBalanceLineShowSpeedingIncome;
    }

    public boolean isBalanceType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_balance || i10 == com.ledger.jz.R.string.chart_type_balance_day || i10 == com.ledger.jz.R.string.chart_type_balance_year;
    }

    public boolean isBalanceYearType() {
        return this.mType == com.ledger.jz.R.string.chart_type_balance_year;
    }

    public boolean isBigType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_speeding || i10 == com.ledger.jz.R.string.chart_type_income_big;
    }

    public boolean isCustomDate() {
        return this.mCustomDate;
    }

    public boolean isEveryMonthType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_income_month || i10 == com.ledger.jz.R.string.chart_type_speeding_month;
    }

    public boolean isIncomeType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_income || i10 == com.ledger.jz.R.string.chart_type_income_big || i10 == com.ledger.jz.R.string.chart_type_income_account || i10 == com.ledger.jz.R.string.chart_type_income_month || i10 == com.ledger.jz.R.string.chart_type_income_member || i10 == com.ledger.jz.R.string.chart_type_income_shop || i10 == com.ledger.jz.R.string.chart_type_income_tag;
    }

    public boolean isItemType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_speeding_item || i10 == com.ledger.jz.R.string.chart_type_income;
    }

    public boolean isPieNotPercent() {
        return this.mPieNotPercent;
    }

    public boolean isShowLineChart() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_balance || i10 == com.ledger.jz.R.string.chart_type_balance_day || i10 == com.ledger.jz.R.string.chart_type_balance_year || i10 == com.ledger.jz.R.string.chart_type_income_month || i10 == com.ledger.jz.R.string.chart_type_speeding_month;
    }

    public boolean isShowTimeWidget() {
        return this.mShowTimeWidget;
    }

    public boolean isSpeedingType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_speeding || i10 == com.ledger.jz.R.string.chart_type_speeding_item || i10 == com.ledger.jz.R.string.chart_type_speeding_account || i10 == com.ledger.jz.R.string.chart_type_speeding_month || i10 == com.ledger.jz.R.string.chart_type_speeding_member || i10 == com.ledger.jz.R.string.chart_type_speeding_shop || i10 == com.ledger.jz.R.string.chart_type_speeding_tag;
    }

    public boolean isTagType() {
        int i10 = this.mType;
        return i10 == com.ledger.jz.R.string.chart_type_income_tag || i10 == com.ledger.jz.R.string.chart_type_speeding_tag;
    }

    public boolean isYearDate() {
        return this.mYearDate;
    }
    public void loadData() {
        g.a(new com.ledger.jz.setting.recycle.j(22, this));
    }
    public void setArguments(@NonNull Bundle bundle) {
        TypeEntity typeEntity;
        int i10 = bundle.getInt("init");
        if (i10 != -1) {
            this.mType = i10;
        }
        this.mYearDate = bundle.getBoolean("init2");
        this.mStartDate = new Date(bundle.getLong("init3"));
        this.mEndDate = new Date(bundle.getLong("init4"));
        this.mInitDateTitle = bundle.getString("init5");
        this.mFilterModel = (DetailFilterModel) bundle.getParcelable("init6");
        this.mCustomDate = bundle.getBoolean("init7");
        this.mShowTimeWidget = bundle.getBoolean("init8", true);
        int i11 = 0;
        this.mFrom = bundle.getInt("init9", 0);
        this.mCustomTitle = bundle.getString("init10");
        long j3 = bundle.getLong(ChartListActivity.INIT_BIG_TYPE_ID, -1L);
        if (j3 <= 0 || (typeEntity = (TypeEntity) h.n(TypeEntity.class).d(j3)) == null) {
            return;
        }
        if (this.mFilterModel == null) {
            this.mFilterModel = new DetailFilterModel();
        }
        this.mCustomTitle = typeEntity.name;
        ToMany<ItemTypeEntity> toMany = typeEntity.items;
        long[] jArr = this.mFilterModel.f1459h;
        if (jArr == null || jArr.length <= 0) {
            int size = toMany.size();
            this.mFilterModel.f1459h = new long[size];
            while (i11 < size) {
                this.mFilterModel.f1459h[i11] = toMany.get(i11).id;
                i11++;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr2 = this.mFilterModel.f1459h;
        int length = jArr2.length;
        while (i11 < length) {
            long j4 = jArr2[i11];
            Iterator<ItemTypeEntity> it = toMany.iterator();
            while (it.hasNext()) {
                if (it.next().id == j4) {
                    arrayList.add(Long.valueOf(j4));
                }
            }
            i11++;
        }
        this.mFilterModel.f1459h = k0.a.H(arrayList);
    }

    public void setBalanceLineShowSpeedingIncome(boolean z4) {
        this.mBalanceLineShowSpeedingIncome = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), "balance_line_si");
    }

    public void setCustomDate(boolean z4) {
        this.mCustomDate = z4;
    }

    public void setEndDate(Date date) {
        this.mEndDate = date;
    }

    public void setFilterModel(DetailFilterModel detailFilterModel) {
        this.mFilterModel = detailFilterModel;
    }

    public void setStartDate(Date date) {
        this.mStartDate = date;
    }

    public void setType(int i10) {
        this.mType = i10;
    }

    public void setYearDate(boolean z4) {
        this.mYearDate = z4;
    }

    public void toggleAssetsPie() {
        this.mPieNotPercent = !this.mPieNotPercent;
    }

    public void updateDate(int i10) {
        Date date;
        Calendar calendar = Calendar.getInstance();
        if (this.mCustomDate) {
            Date date2 = this.mStartDate;
            if (date2 == null || (date = this.mEndDate) == null) {
                return;
            }
            int iJ = m.j(date2, date) * i10;
            calendar.setTime(this.mStartDate);
            calendar.add(5, iJ);
            this.mStartDate = m.o(calendar.getTime());
            calendar.setTime(this.mEndDate);
            calendar.add(5, iJ);
            this.mEndDate = m.n(calendar.getTime());
            loadData();
            return;
        }
        if (this.mYearDate) {
            calendar.setTime(this.mStartDate);
            calendar.add(1, i10);
            this.mStartDate = com.ledger.jz.core.util.d.w(calendar, false);
            this.mEndDate = com.ledger.jz.core.util.d.u(calendar, false);
            loadData();
            return;
        }
        calendar.setTime(this.mStartDate);
        calendar.add(2, i10);
        this.mStartDate = com.ledger.jz.core.util.d.o(calendar, false);
        this.mEndDate = com.ledger.jz.core.util.d.l(calendar, false);
        loadData();
    }
}
