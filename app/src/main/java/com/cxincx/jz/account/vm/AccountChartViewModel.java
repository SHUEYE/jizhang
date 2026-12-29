package com.cxincx.jz.account.vm;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.p;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.chart.vm.ChartViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.CycleEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.setting.cycle.m;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieEntry;
import io.objectbox.Property;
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
public class AccountChartViewModel extends BaseViewModel {
    public List<i3.b> mAssetsChartModelList;
    public List<PieEntry> mAssetsPieList;
    public List<i3.b> mDebtChartModelList;
    public List<PieEntry> mDebtPieList;
    public List<d> mLineDataList;
    public long mMinTime;
    public int mPieItemCount;
    public boolean mShowAssets;
    public boolean mShowDebt;
    public double mSumAssets;
    public double mSumBalance;
    public double mSumDebt;
    public final MutableLiveData<AccountChartViewModel> mLiveData = new MutableLiveData<>();
    public boolean mAssetsPieNotPercent = false;
    public boolean mDebtPieNotPercent = false;
    public boolean mYearData = AppConfigEntity.a("chart_balance_by_year", false);
    public boolean mAssetsByType = AppConfigEntity.a("chart_assets_by_type", false);
    public boolean mDebtByType = AppConfigEntity.a("chart_debt_by_type", false);

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAccountLineData() {
        boolean z4;
        Date dateP;
        this.mLineDataList = new ArrayList();
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        boolean z7 = false;
        queryBuilderL.order(DetailEntity_.time, 0);
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        queryBuilderL.equal(property, false);
        queryBuilderL.or();
        queryBuilderL.isNull(property);
        Query queryD = queryBuilderL.build();
        DetailEntity detailEntity = (DetailEntity) queryD.findFirst();
        queryD.close();
        long time = detailEntity != null ? detailEntity.time.getTime() : 0L;
        QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(CycleEntity.class).l();
        queryBuilderL2.order(CycleEntity_.startTime, 0);
        Query queryD2 = queryBuilderL2.build();
        CycleEntity cycleEntity = (CycleEntity) queryD2.findFirst();
        queryD2.close();
        if (cycleEntity != null) {
            if (time == 0) {
                time = cycleEntity.startTime;
            } else {
                long j3 = cycleEntity.startTime;
                if (j3 < time) {
                    time = j3;
                }
            }
        }
        if (time != 0) {
            Date date = new Date(time);
            long time2 = m.n(new Date()).getTime();
            this.mSumBalance = 0.0d;
            boolean z10 = true;
            while (z10) {
                Date dateV = this.mYearData ? com.cxincx.jz.core.util.d.v(date) : com.cxincx.jz.core.util.d.m(date);
                if (dateV.getTime() >= time2) {
                    dateV = new Date(time2);
                    z10 = z7;
                }
                double d = q.b(date, dateV, com.cxincx.jz.core.state.d.c()).c;
                this.mSumBalance += d;
                List<d> list = this.mLineDataList;
                String strJ = o1.h.j(dateV.getTime(), "yyyy.MM.dd");
                double d7 = this.mSumBalance;
                d dVar = new d();
                dVar.f1209a = strJ;
                dVar.f1210b = d7;
                dVar.c = d;
                new Date(date.getTime());
                new Date(dateV.getTime());
                list.add(dVar);
                if (z10) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(dateV);
                    calendar.add(5, 1);
                    if (this.mYearData) {
                        Date time3 = calendar.getTime();
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.setTime(time3);
                        z4 = false;
                        dateP = com.cxincx.jz.core.util.d.w(calendar2, false);
                    } else {
                        z4 = false;
                        dateP = com.cxincx.jz.core.util.d.p(calendar.getTime());
                    }
                    date = dateP;
                } else {
                    z4 = false;
                }
                z7 = z4;
            }
        }
        this.mMinTime = time;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAccountPieData() {
        double d;
        int i10;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
        boolean z4 = false;
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        queryBuilderL.equal(AccountEntity_.isRecordNetAssets, true);
        long j3 = 0;
        q.a(queryBuilderL, 0L);
        Query queryD = queryBuilderL.build();
        List<AccountEntity> listR = queryD.find();
        queryD.close();
        double d7 = 0.0d;
        this.mSumDebt = 0.0d;
        this.mSumAssets = 0.0d;
        this.mAssetsChartModelList = new ArrayList();
        this.mDebtChartModelList = new ArrayList();
        j8.a aVarN = com.cxincx.jz.core.db.h.n(DetailEntity.class);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.mDebtByType ? new HashMap() : null;
        HashMap map2 = this.mAssetsByType ? new HashMap() : null;
        for (AccountEntity accountEntity : listR) {
            arrayList.add(Long.valueOf(accountEntity.id));
            accountEntity.f(aVarN, null, null, z4);
            double d10 = accountEntity.balance;
            if (d10 >= d7 || !((i10 = accountEntity.type) == 2 || i10 == 7)) {
                j3 = j3;
                if (this.mAssetsByType) {
                    if (map2.containsKey(Integer.valueOf(accountEntity.type))) {
                        ((i3.b) map2.get(Integer.valueOf(accountEntity.type))).f6486b += accountEntity.balance;
                    } else {
                        map2.put(Integer.valueOf(accountEntity.type), new i3.b(accountEntity.r(), accountEntity.balance));
                    }
                    d = 0.0d;
                } else {
                    d = 0.0d;
                    this.mAssetsChartModelList.add(new i3.b(accountEntity.name, Math.max(0.0d, d10)));
                }
                this.mSumAssets += accountEntity.balance;
            } else {
                double d11 = -d10;
                if (!this.mDebtByType) {
                    this.mDebtChartModelList.add(new i3.b(accountEntity.name, (float) d11));
                } else if (map.containsKey(Integer.valueOf(i10))) {
                    ((i3.b) map.get(Integer.valueOf(accountEntity.type))).f6486b += d11;
                } else {
                    map.put(Integer.valueOf(accountEntity.type), new i3.b(accountEntity.r(), (float) d11));
                }
                this.mSumDebt += d11;
                d = 0.0d;
            }
            d7 = d;
            j3 = j3;
            z4 = false;
        }
        long j4 = j3;
        if (this.mAssetsByType) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                this.mAssetsChartModelList.add((i3.b) ((Map.Entry) it.next()).getValue());
            }
        }
        if (this.mDebtByType) {
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                this.mDebtChartModelList.add((i3.b) ((Map.Entry) it2.next()).getValue());
            }
        }
        if (!com.cxincx.jz.core.state.d.s().bxNotInclude) {
            p pVarK = q.k(k0.a.H(arrayList), null, null);
            if (pVarK.f326a > j4) {
                this.mSumAssets += pVarK.f327b;
                this.mAssetsChartModelList.add(new i3.b(getString(com.cxincx.jz.R.string.bx_wait), pVarK.f327b));
            }
        }
        Collections.sort(this.mAssetsChartModelList);
        Collections.sort(this.mDebtChartModelList);
        this.mAssetsPieList = ChartViewModel.getAmountTopList(this.mAssetsChartModelList, this.mPieItemCount, this.mAssetsPieNotPercent, false, null, true);
        this.mDebtPieList = ChartViewModel.getAmountTopList(this.mDebtChartModelList, this.mPieItemCount, this.mDebtPieNotPercent, false, null, true);
    }

    public List<PieEntry> getAssetsPieList() {
        return this.mAssetsPieList;
    }

    public List<PieEntry> getDebtPieList() {
        return this.mDebtPieList;
    }

    public LineData getLineChartData(Context context, LineChart lineChart) {
        double d;
        double d7;
        String strR;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = this.mYearData ? -((m.j(new Date(this.mMinTime), new Date()) / 365) + 1) : -11;
        int i12 = 2;
        int iMax = this.mYearData ? Math.max(2, i11 / (-11)) : 2;
        Date dateL = o1.h.l(((d) androidx.appcompat.app.f.e(this.mLineDataList, 1)).f1209a, "yyyy.MM.dd");
        int i13 = i11;
        while (i13 <= 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(dateL);
            calendar.add(this.mYearData ? i10 : i12, i13);
            Date dateW = this.mYearData ? com.cxincx.jz.core.util.d.w(calendar, false) : com.cxincx.jz.core.util.d.o(calendar, false);
            int size = (this.mLineDataList.size() - i10) + i13;
            if (size >= 0) {
                d7 = this.mLineDataList.get(size).f1210b;
                d = this.mLineDataList.get(size).c;
            } else {
                d = 0.0d;
                d7 = 0.0d;
            }
            w0.d dVar = new w0.d(2);
            boolean z4 = this.mYearData;
            long time = dateW.getTime();
            dVar.f9213b = z4 ? o1.h.s(time) : o1.h.u(time);
            dVar.c = com.cxincx.jz.utils.b.e(d7);
            if (d > 0.0d) {
                dVar.d = "+" + com.cxincx.jz.utils.b.e(d);
            } else {
                dVar.d = com.cxincx.jz.utils.b.e(d);
            }
            if (i11 > -7 || i13 % iMax != 0) {
                boolean z7 = this.mYearData;
                long time2 = dateW.getTime();
                strR = z7 ? o1.h.r(time2) : o1.h.o(time2);
            } else {
                strR = "";
            }
            float f3 = (float) d7;
            h3.h hVar = new h3.h(strR);
            hVar.f6332a = false;
            hVar.f6333b = strR;
            hVar.c = 0.0d;
            hVar.d = dVar;
            arrayList.add(new Entry(i13, f3, hVar));
            i13++;
            dateL = dateL;
            i10 = 1;
            i12 = 2;
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList, null);
        h3.j.h(context, lineDataSet, com.cxincx.jz.R.id.chart_balance_line, true);
        List<Entry> values = lineDataSet.getValues();
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setLabelCount(values.size());
        xAxis.setValueFormatter(new h3.i(values, 0));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(lineDataSet);
        return new LineData(arrayList2);
    }

    public List<d> getLineDataList() {
        return this.mLineDataList;
    }

    public MutableLiveData<AccountChartViewModel> getLiveData() {
        return this.mLiveData;
    }

    public double getSumAssets() {
        return this.mSumAssets;
    }

    public double getSumBalance() {
        return this.mSumBalance;
    }

    public double getSumDebt() {
        return this.mSumDebt;
    }

    public boolean isAssetsByType() {
        return this.mAssetsByType;
    }

    public boolean isAssetsPieNotPercent() {
        return this.mAssetsPieNotPercent;
    }

    public boolean isDebtByType() {
        return this.mDebtByType;
    }

    public boolean isDebtPieNotPercent() {
        return this.mDebtPieNotPercent;
    }

    public boolean isShowAssets() {
        return this.mShowAssets;
    }

    public boolean isShowDebt() {
        return this.mShowDebt;
    }

    public boolean isYearData() {
        return this.mYearData;
    }
    public void loadData() {
        com.cxincx.jz.core.util.g.a(new c(this, 0));
    }

    public void loadPie() {
        com.cxincx.jz.core.util.g.a(new c(this, 1));
    }

    public void setAssetsByType(boolean z4) {
        this.mAssetsByType = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), "chart_assets_by_type");
    }

    public void setAssetsPie(boolean z4) {
        this.mAssetsPieNotPercent = z4;
        List<i3.b> list = this.mAssetsChartModelList;
        if (list != null) {
            this.mAssetsPieList = ChartViewModel.getAmountTopList(list, this.mPieItemCount, z4, false, null, true);
        }
    }

    public void setDebtByType(boolean z4) {
        this.mDebtByType = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), "chart_debt_by_type");
    }

    public void setDebtPie(boolean z4) {
        this.mDebtPieNotPercent = z4;
        List<i3.b> list = this.mDebtChartModelList;
        if (list != null) {
            this.mDebtPieList = ChartViewModel.getAmountTopList(list, this.mPieItemCount, z4, false, null, true);
        }
    }

    public void setShowAssets(boolean z4) {
        this.mShowAssets = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), "account_chart_show1");
    }

    public void setShowDebt(boolean z4) {
        this.mShowDebt = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), "account_chart_show2");
    }

    public void setYearData(boolean z4) {
        this.mYearData = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), "chart_balance_by_year");
        loadAccountLineData();
    }
}
