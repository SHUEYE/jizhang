package com.ledger.jz.detail.vm;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.q;
import com.bumptech.glide.manager.t;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.cycle.vm.LegalWorkDayConfig;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCalendarViewModel extends DetailListViewModel {
    public static int sDataMonth;
    public static int sDataYear;
    public HashMap<String, List<AccountEntity>> mAccountMap;
    public final int mCurrentDay;
    public final int mCurrentMonth;
    public final int mCurrentYear;
    public int mDay;
    public int mMonth;
    public boolean mUpdateList;
    public int mYear;

    public DetailCalendarViewModel() {
        Calendar calendar = Calendar.getInstance();
        this.mCurrentYear = calendar.get(1);
        this.mCurrentMonth = calendar.get(2) + 1;
        this.mCurrentDay = calendar.get(5);
    }

    public Map<String, com.haibin.calendarview.Calendar> getLegalWorkDay(Context context) {
        HashMap map = new HashMap();
        LegalWorkDayConfig legalWorkDayConfig = (LegalWorkDayConfig) com.ledger.jz.utils.a.b(LegalWorkDayConfig.class, d3.b.c("legal_work"));
        if (legalWorkDayConfig != null) {
            List<String> list = legalWorkDayConfig.holiday;
            if (list != null) {
                for (String str : list) {
                    com.haibin.calendarview.Calendar calendar = new com.haibin.calendarview.Calendar();
                    String[] strArrSplit = str.split("-");
                    if (strArrSplit.length == 3) {
                        calendar.setYear(Integer.parseInt(strArrSplit[0]));
                        calendar.setMonth(Integer.parseInt(strArrSplit[1]));
                        calendar.setDay(Integer.parseInt(strArrSplit[2]));
                        calendar.setScheme("休");
                        calendar.setSchemeColor(context.getColor(com.ledger.jz.R.color.amount_green));
                        map.put(calendar.toString(), calendar);
                    }
                }
            }
            List<String> list2 = legalWorkDayConfig.work;
            if (list2 != null) {
                for (String str2 : list2) {
                    com.haibin.calendarview.Calendar calendar2 = new com.haibin.calendarview.Calendar();
                    String[] strArrSplit2 = str2.split("-");
                    if (strArrSplit2.length == 3) {
                        calendar2.setYear(Integer.parseInt(strArrSplit2[0]));
                        calendar2.setMonth(Integer.parseInt(strArrSplit2[1]));
                        calendar2.setDay(Integer.parseInt(strArrSplit2[2]));
                        calendar2.setScheme("班");
                        calendar2.setSchemeColor(context.getColor(com.ledger.jz.R.color.bx_wait));
                        map.put(calendar2.toString(), calendar2);
                    }
                }
            }
        }
        if (this.mAccountMap == null) {
            this.mAccountMap = new HashMap<>();
            QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
            queryBuilderL.equal(AccountEntity_.isDelete, false);
            q.a(queryBuilderL, com.ledger.jz.core.state.d.c());
            queryBuilderL.equal(AccountEntity_.isHide, false);
            queryBuilderL.equal(AccountEntity_.type, 2L);
            Query queryD = queryBuilderL.build();
            List<AccountEntity> listR = queryD.find();
            queryD.close();
            j8.a aVarN = com.ledger.jz.core.db.h.n(DetailEntity.class);
            for (AccountEntity accountEntity : listR) {
                t tVarH = accountEntity.h(Calendar.getInstance(), false);
                if (tVarH.c) {
                    accountEntity.j();
                    accountEntity.f(aVarN, null, null, false);
                    accountEntity.i();
                    String strV = o1.h.v(((Calendar) tVarH.f1029b).getTimeInMillis());
                    if (this.mAccountMap.containsKey(strV)) {
                        this.mAccountMap.get(strV).add(accountEntity);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(accountEntity);
                        this.mAccountMap.put(strV, arrayList);
                    }
                }
            }
        }
        for (Map.Entry<String, List<AccountEntity>> entry : this.mAccountMap.entrySet()) {
            com.haibin.calendarview.Calendar calendar3 = new com.haibin.calendarview.Calendar();
            String[] strArrSplit3 = entry.getKey().split("-");
            if (strArrSplit3.length == 3) {
                calendar3.setYear(Integer.parseInt(strArrSplit3[0]));
                calendar3.setMonth(Integer.parseInt(strArrSplit3[1]));
                calendar3.setDay(Integer.parseInt(strArrSplit3[2]));
                calendar3.setScheme("还");
                if ("0.00".equals(getAccountSumRepay(entry.getValue()))) {
                    calendar3.setSchemeColor(com.ledger.jz.core.util.c.f(context));
                } else {
                    calendar3.setSchemeColor(com.ledger.jz.core.util.c.b(context));
                }
                map.put(calendar3.toString(), calendar3);
            }
        }
        return map;
    }

    public static boolean isCurrentMonth(com.haibin.calendarview.Calendar calendar) {
        return calendar.getYear() == sDataYear && calendar.getMonth() == sDataMonth;
    }

    public void sortList(List<DetailEntity> list) {
        if (k0.a.C(list)) {
            Collections.sort(list, new b(this));
        }
    }

    public List<AccountEntity> getAccountData() {
        HashMap<String, List<AccountEntity>> map = this.mAccountMap;
        if (map == null || map.size() == 0) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.mYear, this.mMonth - 1, this.mDay);
        return this.mAccountMap.get(o1.h.v(calendar.getTimeInMillis()));
    }

    public String getAccountSumRepay(List<AccountEntity> list) {
        double d = 0.0d;
        if (k0.a.C(list)) {
            Iterator<AccountEntity> it = list.iterator();
            while (it.hasNext()) {
                d += it.next().sumRepay;
            }
        }
        return com.ledger.jz.utils.b.e(d);
    }

    public Map<String, com.haibin.calendarview.Calendar> getCalendarData(Context context, List<f> list) {
        double d;
        int i10;
        double size;
        double size2;
        int i11;
        int i12 = 5;
        Map<String, com.haibin.calendarview.Calendar> legalWorkDay = getLegalWorkDay(context);
        if (list != null) {
            int iO = com.ledger.jz.core.state.l.o();
            ArrayList<g> arrayList = new ArrayList(list.size());
            for (f fVar : list) {
                g gVar = new g();
                gVar.f1596b = 0;
                gVar.f1595a = fVar;
                arrayList.add(gVar);
            }
            if (iO == 0) {
                i10 = 5;
                d = 0.0d;
            } else {
                if (iO == 1) {
                    Iterator it = arrayList.iterator();
                    int i13 = 0;
                    double d7 = 0.0d;
                    while (it.hasNext()) {
                        double d10 = ((g) it.next()).f1595a.f1591e;
                        if (d10 > 0.0d) {
                            i13++;
                            d7 += d10;
                        }
                    }
                    d = 0.0d;
                    double dMax = d7 / ((double) Math.max(1, i13));
                    double[] dArr = {0.0d, 0.3d * dMax, 0.7d * dMax, 1.5d * dMax, dMax * 2.0d, Double.MAX_VALUE};
                    int[] iArrA = com.ledger.jz.core.state.l.a(DetailEntity.q(context, 0, 0, false));
                    for (g gVar2 : arrayList) {
                        gVar2.f1596b = com.ledger.jz.core.state.l.v(gVar2.f1595a.f1591e, dArr, iArrA);
                    }
                } else {
                    d = 0.0d;
                    if (iO == 2) {
                        Iterator it2 = arrayList.iterator();
                        int i14 = 0;
                        double d11 = 0.0d;
                        while (it2.hasNext()) {
                            double d12 = ((g) it2.next()).f1595a.d;
                            if (d12 > 0.0d) {
                                i14++;
                                d11 += d12;
                            }
                        }
                        double dMax2 = d11 / ((double) Math.max(1, i14));
                        double[] dArr2 = {0.0d, dMax2 * 0.2d, dMax2 * 0.6d, dMax2, 1.5d * dMax2, Double.MAX_VALUE};
                        int[] iArrA2 = com.ledger.jz.core.state.l.a(DetailEntity.q(context, 1, 0, false));
                        for (g gVar3 : arrayList) {
                            gVar3.f1596b = com.ledger.jz.core.state.l.v(gVar3.f1595a.d, dArr2, iArrA2);
                        }
                    } else if (iO == 3) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            int i15 = i12;
                            Iterator it4 = it3;
                            double d13 = ((g) it3.next()).f1595a.f1592f;
                            if (d13 > 0.0d) {
                                arrayList2.add(Double.valueOf(d13));
                            } else if (d13 < 0.0d) {
                                arrayList3.add(Double.valueOf(-d13));
                            }
                            it3 = it4;
                            i12 = i15;
                        }
                        i10 = i12;
                        if (arrayList2.isEmpty()) {
                            size = Double.MIN_VALUE;
                        } else {
                            Iterator it5 = arrayList2.iterator();
                            double dDoubleValue = 0.0d;
                            while (it5.hasNext()) {
                                dDoubleValue = ((Double) it5.next()).doubleValue() + dDoubleValue;
                            }
                            size = dDoubleValue / ((double) arrayList2.size());
                        }
                        if (arrayList3.isEmpty()) {
                            size2 = Double.MIN_VALUE;
                        } else {
                            Iterator it6 = arrayList3.iterator();
                            double dDoubleValue2 = 0.0d;
                            while (it6.hasNext()) {
                                dDoubleValue2 = ((Double) it6.next()).doubleValue() + dDoubleValue2;
                            }
                            size2 = dDoubleValue2 / ((double) arrayList3.size());
                        }
                        int iQ = DetailEntity.q(context, 0, 0, false);
                        int iQ2 = DetailEntity.q(context, 1, 0, false);
                        double[] dArr3 = new double[6];
                        dArr3[0] = 0.0d;
                        dArr3[1] = 0.2d * size;
                        dArr3[2] = 0.6d * size;
                        dArr3[3] = size;
                        dArr3[4] = size * 1.5d;
                        dArr3[i10] = Double.MAX_VALUE;
                        double[] dArr4 = new double[6];
                        dArr4[0] = 0.0d;
                        dArr4[1] = 0.3d * size2;
                        dArr4[2] = 0.7d * size2;
                        dArr4[3] = 1.5d * size2;
                        dArr4[4] = size2 * 2.0d;
                        dArr4[i10] = Double.MAX_VALUE;
                        int[] iArrA3 = com.ledger.jz.core.state.l.a(iQ2);
                        int[] iArrA4 = com.ledger.jz.core.state.l.a(iQ);
                        for (g gVar4 : arrayList) {
                            double d14 = gVar4.f1595a.f1592f;
                            if (d14 >= 0.0d) {
                                gVar4.f1596b = com.ledger.jz.core.state.l.v(d14, dArr3, iArrA3);
                            } else {
                                gVar4.f1596b = com.ledger.jz.core.state.l.v(-d14, dArr4, iArrA4);
                            }
                        }
                    }
                }
                i10 = 5;
            }
            for (g gVar5 : arrayList) {
                f fVar2 = gVar5.f1595a;
                if (k0.a.C(fVar2.f1093a) && (fVar2.f1591e > d || fVar2.d > d)) {
                    com.haibin.calendarview.Calendar calendar = new com.haibin.calendarview.Calendar();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTime(((DetailEntity) fVar2.f1093a.get(0)).time);
                    calendar.setYear(calendar2.get(1));
                    calendar.setMonth(calendar2.get(2) + 1);
                    calendar.setDay(calendar2.get(i10));
                    String string = calendar.toString();
                    if (legalWorkDay.containsKey(string)) {
                        calendar = legalWorkDay.get(string);
                    }
                    if (iO == 0) {
                        i11 = 3;
                    } else {
                        if (iO == 1 && fVar2.f1591e > d) {
                            calendar.addScheme(gVar5.f1596b, "bg");
                        } else if (iO != 2 || fVar2.d <= d) {
                            i11 = 3;
                            if (iO == 3) {
                                if (fVar2.d > d || fVar2.f1591e > d) {
                                    calendar.addScheme(gVar5.f1596b, "bg");
                                }
                            }
                        } else {
                            calendar.addScheme(gVar5.f1596b, "bg");
                        }
                        i11 = 3;
                    }
                    if (iO != i11) {
                        if (fVar2.d > d && iO != 1) {
                            calendar.addScheme(DetailEntity.q(context, 1, 0, false), com.ledger.jz.utils.b.d(fVar2.d));
                        }
                        if (fVar2.f1591e > d) {
                            if (iO != 2) {
                                calendar.addScheme(DetailEntity.q(context, 0, 0, false), com.ledger.jz.utils.b.d(fVar2.f1591e));
                            }
                        }
                        legalWorkDay.put(string, calendar);
                    } else if (fVar2.d > d || fVar2.f1591e > d) {
                        if (fVar2.f1592f >= d) {
                            calendar.addScheme(DetailEntity.q(context, 1, 0, false), "+" + com.ledger.jz.utils.b.d(fVar2.f1592f));
                        } else {
                            calendar.addScheme(DetailEntity.q(context, 0, 0, false), com.ledger.jz.utils.b.d(fVar2.f1592f));
                        }
                    }
                    legalWorkDay.put(string, calendar);
                }
                i10 = 5;
            }
        }
        return legalWorkDay;
    }

    public List<f> getData(List<f> list, boolean z4) {
        ArrayList arrayList;
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.mYear, this.mMonth - 1, this.mDay);
        long timeInMillis = calendar.getTimeInMillis();
        String strH = o1.h.h(timeInMillis, true, false, false);
        if (list == null) {
            arrayList = null;
        } else {
            Iterator<f> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList = null;
                    break;
                }
                f next = it.next();
                if (strH.equals(next.c)) {
                    arrayList = new ArrayList(1);
                    next.f1594i = calendar;
                    arrayList.add(next);
                    break;
                }
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            f fVar = new f();
            if (z4) {
                fVar.c = BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_calendar_empty2);
            } else {
                fVar.c = BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_calendar_empty, o1.h.h(timeInMillis, true, false, false));
            }
            arrayList.add(fVar);
        }
        sortList(((f) arrayList.get(0)).f1093a);
        return arrayList;
    }

    public int getDay() {
        return this.mDay;
    }

    public DetailFilterModel getFilterModel() {
        return this.mSearchModel.H;
    }

    public int getMonth() {
        return this.mMonth;
    }

    public String getMonthInfo() {
        HashMap<String, List<AccountEntity>> map = this.mAccountMap;
        if (map != null && map.size() != 0) {
            double d = 0.0d;
            for (Map.Entry<String, List<AccountEntity>> entry : this.mAccountMap.entrySet()) {
                Date dateL = o1.h.l(entry.getKey(), "yyyy-MM-dd");
                if (dateL != null && k0.a.C(entry.getValue())) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(dateL);
                    if (calendar.get(1) == this.mYear && calendar.get(2) + 1 == this.mMonth) {
                        Iterator<AccountEntity> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            d += it.next().sumRepay;
                        }
                    }
                }
            }
            if (com.ledger.jz.core.util.d.A(d) > 0.0d) {
                return getString(com.ledger.jz.R.string.detail_month_info2, com.ledger.jz.utils.b.g(this.mSumIncome), com.ledger.jz.utils.b.g(this.mSumSpeeding), com.ledger.jz.utils.b.g(this.mSumIncome - this.mSumSpeeding), com.ledger.jz.utils.b.g(d));
            }
        }
        return getString(com.ledger.jz.R.string.detail_month_info, com.ledger.jz.utils.b.g(this.mSumIncome), com.ledger.jz.utils.b.g(this.mSumSpeeding), com.ledger.jz.utils.b.g(this.mSumIncome - this.mSumSpeeding));
    }

    public int getYear() {
        return this.mYear;
    }

    public boolean isNeedShowToday() {
        return (this.mDay == this.mCurrentDay && this.mMonth == this.mCurrentMonth && this.mYear == this.mCurrentYear) ? false : true;
    }

    public boolean isNeedShowToday(int i10, int i11, int i12) {
        return (i12 == this.mCurrentDay && i11 == this.mCurrentMonth && i10 == this.mCurrentYear) ? false : true;
    }

    public boolean isUpdateList() {
        return this.mUpdateList;
    }
    public void loadData() {
    }

    public void loadDataAll() {
        this.mSortType = 0;
        sDataYear = -1;
        this.mAccountMap = null;
        loadDataBySelect();
    }

    public void loadDataByMonthChanged() {
        j7.c.a("reload data");
        this.mUpdateList = false;
        this.mSortType = 0;
        sDataYear = this.mYear;
        sDataMonth = this.mMonth;
        super.loadData();
    }

    public void loadDataBySelect() {
        this.mUpdateList = true;
        this.mSortType = 0;
        if (this.mGroupList.getValue() != null && sDataYear == this.mYear && sDataMonth == this.mMonth) {
            MutableLiveData<List<f>> mutableLiveData = this.mGroupList;
            mutableLiveData.setValue(mutableLiveData.getValue());
        } else {
            j7.c.a("reload data");
            sDataYear = this.mYear;
            sDataMonth = this.mMonth;
            super.loadData();
        }
    }
    public void onNoArguments() {
        this.mSearchModel = new DetailQueryModel();
    }

    public void setFilterModel(DetailFilterModel detailFilterModel) {
        this.mSearchModel.H = detailFilterModel;
    }

    public void setTime(int i10, int i11, int i12) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i10, i11 - 1, i12);
        setTime(calendar.getTime());
    }

    public void setTime(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        this.mYear = calendar.get(1);
        this.mMonth = calendar.get(2) + 1;
        this.mDay = calendar.get(5);
        this.mSearchModel.f1548h = com.ledger.jz.setting.cycle.m.r(calendar);
        this.mSearchModel.f1549i = com.ledger.jz.setting.cycle.m.q(calendar);
    }

    public void sort(List<DetailEntity> list) {
        if (this.mSortType == 0) {
            this.mSortType = 2;
        } else {
            this.mSortType = 0;
        }
        sortList(list);
    }
}
