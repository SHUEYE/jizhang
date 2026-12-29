package com.ledger.jz.chart.vm;

import android.text.TextUtils;
import androidx.appcompat.app.f;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.account.vm.e;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ChartSummaryEntity;
import com.ledger.jz.entity.ChartSummaryEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.setting.cycle.m;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieEntry;
import i3.b;
import i3.c;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import k0.a;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class ChartViewModel extends BaseViewModel {
    public boolean mCustomDate;
    public Date mEndDate;
    public boolean mShowAnim;
    public Date mStartDate;
    public boolean mYearDate;
    public final MutableLiveData<List<PieEntry>> mSpeedingPieLiveData = new MutableLiveData<>();
    public final MutableLiveData<List<PieEntry>> mIncomePieLiveData = new MutableLiveData<>();
    public final MutableLiveData<List<BarEntry>> mBalanceBarLiveData = new MutableLiveData<>();
    public final MutableLiveData<List<Entry>> mSpeedingLineLiveData = new MutableLiveData<>();
    public final MutableLiveData<List<Entry>> mIncomeLineLiveData = new MutableLiveData<>();
    public final MutableLiveData<List<Entry>> mBalanceLineLiveData = new MutableLiveData<>();
    public final MutableLiveData<ChartSummaryEntity> mChartSummaryData = new MutableLiveData<>();
    public int mSpeedingTypePosition = 0;
    public int mIncomeTypePosition = 0;
    public double mSumSpeeding = 0.0d;
    public double mSumIncome = 0.0d;
    public double mSumSpeedingTotal = 0.0d;
    public double mSumIncomeTotal = 0.0d;
    public long mSpeedingCount = 0;
    public long mIncomeCount = 0;

    public ChartViewModel() {
        resetDate();
    }

    public static List<PieEntry> getAmountTopList(List<? extends b> list, int i10, boolean z4, boolean z7, List<String> list2, boolean z10) {
        ArrayList<PieEntry> arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list2 != null && i11 < 3) {
                list2.add(list.get(i11).f6485a);
            }
            if (i11 < i10) {
                arrayList.add(new PieEntry((float) list.get(i11).f6486b, list.get(i11).f6485a, Double.valueOf(list.get(i11).f6486b)));
            } else if (i11 != i10) {
                PieEntry pieEntry = (PieEntry) arrayList.get(i10);
                double dDoubleValue = ((Double) pieEntry.getData()).doubleValue() + list.get(i11).f6486b;
                pieEntry.setY((float) dDoubleValue);
                pieEntry.setData(Double.valueOf(dDoubleValue));
            } else if (list.size() - 1 == i10) {
                arrayList.add(new PieEntry((float) list.get(i11).f6486b, list.get(i11).f6485a, Double.valueOf(list.get(i11).f6486b)));
            } else {
                arrayList.add(new PieEntry((float) list.get(i11).f6486b, BaseApplication.f1092a.getString(com.ledger.jz.R.string.other), Double.valueOf(list.get(i11).f6486b)));
            }
        }
        Iterator it = arrayList.iterator();
        double value = 0.0d;
        while (it.hasNext()) {
            value += (double) ((PieEntry) it.next()).getValue();
        }
        float fMax = Math.max((float) (0.02500000037252903d * value), 2.5E-4f);
        for (PieEntry pieEntry2 : arrayList) {
            String label = pieEntry2.getLabel();
            if (z4) {
                if (pieEntry2.getValue() <= 0.0f && !z7) {
                    pieEntry2.setLabel(label);
                } else if (z10) {
                    StringBuilder sbW = f.w(label, "  ");
                    sbW.append(com.ledger.jz.utils.b.g(((Double) pieEntry2.getData()).doubleValue()));
                    pieEntry2.setLabel(sbW.toString());
                }
            } else if (value <= 0.0d || (pieEntry2.getValue() <= 0.0f && !z7)) {
                pieEntry2.setLabel(label);
            } else {
                String str = String.format(Locale.getDefault(), "%.2f%%", Double.valueOf((((double) pieEntry2.getValue()) / value) * 100.0d));
                if (!"0.00%".equals(str) || z7) {
                    pieEntry2.setLabel(label + " " + str);
                } else {
                    pieEntry2.setLabel(label);
                }
            }
            if (pieEntry2.getValue() < fMax) {
                pieEntry2.setY(fMax);
            }
        }
        return arrayList;
    }

    public List<Long> getBookList() {
        if (a.B(d.s().a().chartBooks)) {
            setBook(new long[]{d.s().a().id});
        }
        return d.s().a().chartBooks;
    }

    public boolean isAllBook() {
        List<Long> bookList = getBookList();
        return bookList != null && bookList.size() == 1 && bookList.get(0).longValue() == -1;
    }

    public synchronized void updateData(List<DetailEntity> list, int i10, int i11) {
        double d;
        double d7;
        long j3;
        TagEntity tagEntity;
        String string = null;
        try {
            ArrayList arrayList = new ArrayList();
            double d10 = 0.0d;
            if (i10 == 0) {
                this.mSumSpeeding = 0.0d;
                this.mSumSpeedingTotal = 0.0d;
                this.mSpeedingCount = list.size();
            } else {
                this.mSumIncome = 0.0d;
                this.mSumIncomeTotal = 0.0d;
                this.mIncomeCount = list.size();
            }
            int i12 = 1;
            if (i11 == 2 || i11 == 12) {
                HashMap map = new HashMap();
                boolean zA = AppConfigEntity.a("hide_tag_none", false);
                TagEntity tagEntity2 = new TagEntity("无标签", -1L, 0, -1L);
                long j4 = 0;
                tagEntity2.id = 0L;
                d = 0.0d;
                d7 = 0.0d;
                for (DetailEntity detailEntity : list) {
                    if (!zA || a.C(detailEntity.tags)) {
                        j3 = j4;
                        if (i10 == i12) {
                            tagEntity = tagEntity2;
                            this.mSumIncome = (detailEntity.amount - detailEntity.refundAmount) + this.mSumIncome;
                        } else {
                            tagEntity = tagEntity2;
                            if (i10 == 0) {
                                this.mSumSpeeding = (detailEntity.amount - detailEntity.refundAmount) + this.mSumSpeeding;
                            }
                        }
                    } else {
                        if (i10 == i12) {
                            j3 = j4;
                            d += detailEntity.amount - detailEntity.refundAmount;
                        } else {
                            j3 = j4;
                            if (i10 == 0) {
                                d7 = (detailEntity.amount - detailEntity.refundAmount) + d7;
                            }
                        }
                        tagEntity = tagEntity2;
                    }
                    if (zA || !a.B(detailEntity.tags)) {
                        tagEntity2 = tagEntity;
                        for (TagEntity tagEntity3 : detailEntity.tags) {
                            if (map.containsKey(tagEntity3)) {
                                ((List) map.get(tagEntity3)).add(detailEntity);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(detailEntity);
                                map.put(tagEntity3, arrayList2);
                            }
                        }
                    } else {
                        tagEntity2 = tagEntity;
                        if (map.containsKey(tagEntity2)) {
                            ((List) map.get(tagEntity2)).add(detailEntity);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(detailEntity);
                            map.put(tagEntity2, arrayList3);
                        }
                    }
                    j4 = j3;
                    i12 = 1;
                }
                long j9 = j4;
                for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
                    List<DetailEntity> list2 = (List) entry.getValue();
                    if (!list2.isEmpty()) {
                        TagEntity tagEntity4 = (TagEntity) entry.getKey();
                        double d11 = 0.0d;
                        for (DetailEntity detailEntity2 : list2) {
                            d11 += detailEntity2.amount - detailEntity2.refundAmount;
                        }
                        if (d11 > 0.0d) {
                            arrayList.add(new b(tagEntity4.name, d11, tagEntity4.id == j9));
                        }
                    }
                }
            } else {
                HashMap map2 = new HashMap();
                for (DetailEntity detailEntity3 : list) {
                    if (i11 == 0 || i11 == 10) {
                        string = detailEntity3.typeName + "-" + detailEntity3.itemTypeName;
                        if (TextUtils.isEmpty(string)) {
                            string = detailEntity3.type.getTarget().name + "-" + detailEntity3.itemType.getTarget().name;
                        }
                    } else if (i11 == 5 || i11 == 15) {
                        string = detailEntity3.account.getTarget().name;
                    } else if (i11 == 4 || i11 == 14) {
                        ToOne<ShopEntity> toOne = detailEntity3.shop;
                        string = (toOne == null || toOne.getTarget() == null) ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_shop_none) : detailEntity3.shop.getTarget().name;
                    } else if (i11 == 3 || i11 == 13) {
                        f1.b.t(detailEntity3, true);
                        for (MemberEntity memberEntity : detailEntity3.members) {
                            DetailEntity detailEntity4 = new DetailEntity();
                            detailEntity4.amount = memberEntity.amount;
                            if (map2.containsKey(memberEntity.name)) {
                                ((List) map2.get(memberEntity.name)).add(detailEntity4);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(detailEntity4);
                                map2.put(memberEntity.name, arrayList4);
                            }
                        }
                    } else {
                        string = detailEntity3.typeName;
                        if (TextUtils.isEmpty(string)) {
                            string = detailEntity3.type.getTarget().name;
                        }
                    }
                    if (map2.containsKey(string)) {
                        ((List) map2.get(string)).add(detailEntity3);
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(detailEntity3);
                        map2.put(string, arrayList5);
                    }
                }
                boolean z4 = (i11 == 4 || i11 == 14) && AppConfigEntity.a("hide_shop_none", false);
                d = 0.0d;
                d7 = 0.0d;
                for (Map.Entry entry2 : ((java.util.Map<?, ?>) map2).entrySet()) {
                    List<DetailEntity> list3 = (List) entry2.getValue();
                    if (!list3.isEmpty()) {
                        double d12 = d10;
                        for (DetailEntity detailEntity5 : list3) {
                            d10 += detailEntity5.amount - detailEntity5.refundAmount;
                        }
                        String strSubstring = (String) entry2.getKey();
                        boolean z7 = (z4 && BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_shop_none).equals(strSubstring)) ? false : true;
                        if (z7) {
                            if (i10 == 1) {
                                this.mSumIncome += d10;
                            } else if (i10 == 0) {
                                this.mSumSpeeding += d10;
                            }
                        } else if (i10 == 1) {
                            d += d10;
                        } else if (i10 == 0) {
                            d7 += d10;
                        }
                        if ((i11 == 0 || i11 == 10) && !TextUtils.isEmpty(strSubstring) && strSubstring.contains("-")) {
                            strSubstring = strSubstring.substring(strSubstring.indexOf("-") + 1);
                        }
                        if (d10 > d12 && z7) {
                            arrayList.add(new b(strSubstring, d10, (i11 == 4 || i11 == 14) && BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_shop_none).equals(strSubstring)));
                        }
                        d10 = d12;
                    }
                }
            }
            if (i10 == 0) {
                this.mSumSpeedingTotal = this.mSumSpeeding + d7;
            } else {
                this.mSumIncomeTotal = this.mSumIncome + d;
            }
            Collections.sort(arrayList);
            if (i10 == 0) {
                this.mSpeedingPieLiveData.postValue(getAmountTopList(arrayList, 4, true, true, null, false));
            } else {
                this.mIncomePieLiveData.postValue(getAmountTopList(arrayList, 4, true, true, null, false));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean canFreeUseSummary() {
        return !(this.mChartSummaryData.getValue() == null || TextUtils.isEmpty(this.mChartSummaryData.getValue().value)) || h.n(ChartSummaryEntity.class).c(0L) < ((long) s5.a.q(3, -3));
    }

    public int getAvgMonth() {
        if (this.mEndDate == null || System.currentTimeMillis() > this.mEndDate.getTime()) {
            return 12;
        }
        return Calendar.getInstance().get(2) + 1;
    }

    public MutableLiveData<List<BarEntry>> getBalanceBarLiveData() {
        return this.mBalanceBarLiveData;
    }

    public MutableLiveData<List<Entry>> getBalanceLineLiveData() {
        return this.mBalanceLineLiveData;
    }

    public String getBalanceText() {
        double d = this.mSumIncomeTotal;
        if (d == 0.0d && this.mSumSpeedingTotal == 0.0d) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_empty_balance_month);
        }
        double d7 = d - this.mSumSpeedingTotal;
        String strE = com.ledger.jz.utils.b.e(d7);
        Date date = this.mStartDate;
        if (date != null && date.getTime() == 0) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_balance_text, strE);
        }
        Date dateN = m.n(new Date());
        if (this.mEndDate.getTime() <= dateN.getTime()) {
            dateN = this.mEndDate;
        }
        double dJ = d7 / ((double) m.j(this.mStartDate, dateN));
        if (dJ < 0.0d || dJ >= 260.0d) {
            return d7 >= 260.0d ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_balance_text2_avg, strE, com.ledger.jz.utils.b.e(dJ)) : BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_balance_text3_avg, strE, com.ledger.jz.utils.b.e(dJ));
        }
        return BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_balance_text1_avg, strE, com.ledger.jz.utils.b.e(dJ));
    }

    public long[] getBook() {
        if (isAllBook()) {
            return null;
        }
        return a.H(getBookList());
    }

    public String getBookName() {
        long[] book = getBook();
        if (book == null) {
            return getString(com.ledger.jz.R.string.chart_all_book);
        }
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.in(AccountBookEntity_.id, book);
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(AccountBookEntity_.name).findStrings();
        queryD.close();
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < strArrA.length; i10++) {
            sb.append(strArrA[i10]);
            if (i10 < strArrA.length - 1) {
                sb.append("、");
            }
        }
        return sb.toString();
    }

    public MutableLiveData<ChartSummaryEntity> getChartSummaryData() {
        return this.mChartSummaryData;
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

    public MutableLiveData<List<Entry>> getIncomeLineLiveData() {
        return this.mIncomeLineLiveData;
    }

    public MutableLiveData<List<PieEntry>> getIncomePieLiveData() {
        return this.mIncomePieLiveData;
    }

    public String getIncomeText() {
        String strE;
        boolean z4;
        if (this.mIncomeCount == 0) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_empty_income_month);
        }
        String strE2 = com.ledger.jz.utils.b.e(this.mSumIncome);
        Calendar.getInstance().setTime(this.mStartDate);
        Date dateN = m.n(new Date());
        if (this.mEndDate.getTime() <= dateN.getTime()) {
            dateN = this.mEndDate;
        }
        Date date = this.mStartDate;
        if (date == null || date.getTime() != 0) {
            strE = com.ledger.jz.utils.b.e(this.mSumIncome / ((double) m.j(this.mStartDate, dateN)));
            z4 = false;
        } else {
            strE = null;
            z4 = true;
        }
        return z4 ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_income_text_no_avg, strE2, Long.valueOf(this.mIncomeCount)) : BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_income_text, strE2, strE, Long.valueOf(this.mIncomeCount));
    }

    public int getIncomeTypePosition() {
        return this.mIncomeTypePosition;
    }

    public MutableLiveData<List<Entry>> getSpeedingLineLiveData() {
        return this.mSpeedingLineLiveData;
    }

    public MutableLiveData<List<PieEntry>> getSpeedingPieLiveData() {
        return this.mSpeedingPieLiveData;
    }

    public String getSpeedingText() {
        String strE;
        boolean z4;
        if (this.mSpeedingCount == 0) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_empty_speeding_month);
        }
        String strE2 = com.ledger.jz.utils.b.e(this.mSumSpeeding);
        Date dateN = m.n(new Date());
        if (this.mEndDate.getTime() <= dateN.getTime()) {
            dateN = this.mEndDate;
        }
        Date date = this.mStartDate;
        if (date == null || date.getTime() != 0) {
            strE = com.ledger.jz.utils.b.e(this.mSumSpeeding / ((double) m.j(this.mStartDate, dateN)));
            z4 = false;
        } else {
            strE = null;
            z4 = true;
        }
        return z4 ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_speeding_text_no_avg, strE2, Long.valueOf(this.mSpeedingCount)) : BaseApplication.f1092a.getString(com.ledger.jz.R.string.chart_speeding_text, strE2, strE, Long.valueOf(this.mSpeedingCount));
    }

    public int getSpeedingTypePosition() {
        return this.mSpeedingTypePosition;
    }

    public Date getStartDate() {
        return this.mStartDate;
    }

    public double getSumIncome() {
        return this.mSumIncome;
    }

    public double getSumIncomeTotal() {
        return this.mSumIncomeTotal;
    }

    public double getSumSpeeding() {
        return this.mSumSpeeding;
    }

    public double getSumSpeedingTotal() {
        return this.mSumSpeedingTotal;
    }

    public String getTitle() {
        if (this.mCustomDate) {
            return com.ledger.jz.widget.datepicker.h.a(this.mStartDate, this.mEndDate);
        }
        return this.mYearDate ? o1.h.r(this.mStartDate.getTime()) : o1.h.t(this.mStartDate.getTime());
    }

    public boolean isCustomDate() {
        return this.mCustomDate;
    }

    public boolean isDefBook() {
        List<Long> bookList = getBookList();
        return bookList != null && bookList.size() == 1 && bookList.get(0).longValue() == d.s().a().id;
    }

    public boolean isShowAnim() {
        return this.mShowAnim;
    }

    public boolean isYearDate() {
        return this.mYearDate;
    }

    public void loadBalanceBarChart() {
        double d = this.mSumSpeedingTotal;
        if ((d == 0.0d && this.mSumIncomeTotal == 0.0d) || com.ledger.jz.utils.a.f2408b) {
            this.mBalanceBarLiveData.postValue(null);
            return;
        }
        double dMax = Math.max(this.mSumIncomeTotal, d) * 0.08d;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new BarEntry(2.0f, (float) Math.max(this.mSumSpeedingTotal, dMax), Double.valueOf(this.mSumSpeedingTotal)));
        arrayList.add(new BarEntry(1.0f, (float) Math.max(this.mSumIncomeTotal, dMax), Double.valueOf(this.mSumIncomeTotal)));
        double dAbs = Math.abs(this.mSumIncomeTotal - this.mSumSpeedingTotal);
        float fMax = (float) Math.max(dAbs, dMax);
        h3.h hVar = new h3.h(null);
        hVar.f6332a = true;
        hVar.f6333b = null;
        hVar.c = dAbs;
        arrayList.add(new BarEntry(0.0f, fMax, hVar));
        this.mBalanceBarLiveData.postValue(arrayList);
    }

    public void loadBalanceEveryMonth(List<Entry> list, List<Entry> list2) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new Entry(list.get(i10).getX(), list2.get(i10).getY() - list.get(i10).getY(), list.get(i10).getData()));
        }
        this.mBalanceLineLiveData.postValue(arrayList);
    }

    public void loadChartSummary() {
        long[] book = getBook();
        if (!d.f9444b0 || this.mCustomDate || book == null || book.length != 1 || com.ledger.jz.utils.a.f2408b) {
            this.mChartSummaryData.postValue(null);
            return;
        }
        String title = getTitle();
        QueryBuilder queryBuilderL = h.n(ChartSummaryEntity.class).l();
        queryBuilderL.equal(ChartSummaryEntity_.key, title, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(ChartSummaryEntity_.bookId, book[0]);
        Query queryD = queryBuilderL.build();
        ChartSummaryEntity chartSummaryEntity = (ChartSummaryEntity) queryD.findFirst();
        if (chartSummaryEntity == null) {
            chartSummaryEntity = new ChartSummaryEntity(title, book[0]);
        }
        this.mChartSummaryData.postValue(chartSummaryEntity);
        queryD.close();
    }

    public void loadChartSummaryAsync() {
        g.a(new c(this, 1));
    }
    public void loadData() {
        g.a(new c(this, 0));
    }

    public List<Entry> loadEveryMonth(int i10) {
        int i11;
        ArrayList arrayList = new ArrayList();
        j8.a aVarN = h.n(DetailEntity.class);
        int i12 = 2;
        boolean z4 = false;
        if (this.mYearDate) {
            int iMin = 11;
            if (this.mCustomDate) {
                Date date = this.mStartDate;
                Date date2 = this.mEndDate;
                if (date == null || date2 == null) {
                    i11 = 1;
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTime(date2);
                    i11 = (calendar2.get(2) - calendar.get(2)) + ((calendar2.get(1) - calendar.get(1)) * 12) + 1;
                }
                iMin = Math.min(11, i11 - 1);
            }
            int i13 = iMin % 2 == 0 ? 0 : -1;
            Calendar calendar3 = Calendar.getInstance();
            int i14 = -iMin;
            while (i14 <= 0) {
                calendar3.setTime(this.mEndDate);
                calendar3.add(i12, i14);
                Date dateO = com.ledger.jz.core.util.d.o(calendar3, z4);
                Date dateL = com.ledger.jz.core.util.d.l(calendar3, z4);
                QueryBuilder queryBuilderL = aVarN.l();
                queryBuilderL.equal(DetailEntity_.isDelete, z4);
                Property<DetailEntity> property = DetailEntity_.isPre;
                e.d(queryBuilderL, property, z4, property);
                queryBuilderL.between(DetailEntity_.time, dateO, dateL);
                queryBuilderL.equal(DetailEntity_.detailType, i10);
                Property<DetailEntity> property2 = DetailEntity_.isNotInclude;
                queryBuilderL.isNull(property2);
                queryBuilderL.or();
                queryBuilderL.equal(property2, z4);
                Property<DetailEntity> property3 = DetailEntity_.bx;
                queryBuilderL.isNull(property3);
                queryBuilderL.or();
                queryBuilderL.equal(property3, 0L);
                h3.b.a(queryBuilderL, getBook());
                Query queryD = queryBuilderL.build();
                arrayList.add(new Entry(i14, (float) ((queryD).property(DetailEntity_.amount).sumDouble() - (queryD).property(DetailEntity_.refundAmount).sumDouble()), new h3.h((iMin <= 7 || i14 % 2 == i13) ? o1.h.o(dateO.getTime()) : "")));
                queryD.close();
                i14++;
                i12 = 2;
                z4 = false;
            }
        } else {
            for (int i15 = -5; i15 <= 0; i15++) {
                Calendar calendar4 = Calendar.getInstance();
                calendar4.setTime(this.mEndDate);
                calendar4.add(2, i15);
                Date dateO2 = com.ledger.jz.core.util.d.o(calendar4, false);
                Date dateL2 = com.ledger.jz.core.util.d.l(calendar4, false);
                QueryBuilder queryBuilderL2 = aVarN.l();
                queryBuilderL2.equal(DetailEntity_.isDelete, false);
                Property<DetailEntity> property4 = DetailEntity_.isPre;
                e.d(queryBuilderL2, property4, false, property4);
                queryBuilderL2.between(DetailEntity_.time, dateO2, dateL2);
                queryBuilderL2.equal(DetailEntity_.detailType, i10);
                Property<DetailEntity> property5 = DetailEntity_.isNotInclude;
                queryBuilderL2.isNull(property5);
                queryBuilderL2.or();
                queryBuilderL2.equal(property5, false);
                Property<DetailEntity> property6 = DetailEntity_.bx;
                queryBuilderL2.isNull(property6);
                queryBuilderL2.or();
                queryBuilderL2.equal(property6, 0L);
                h3.b.a(queryBuilderL2, getBook());
                Query queryD2 = queryBuilderL2.build();
                arrayList.add(new Entry(i15, (float) ((queryD2).property(DetailEntity_.amount).sumDouble() - (queryD2).property(DetailEntity_.refundAmount).sumDouble()), new h3.h(o1.h.o(dateO2.getTime()))));
                queryD2.close();
            }
        }
        if (i10 == 0) {
            this.mSpeedingLineLiveData.postValue(arrayList);
            return arrayList;
        }
        this.mIncomeLineLiveData.postValue(arrayList);
        return arrayList;
    }

    public void loadIncomePieChart() {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        e.d(queryBuilderL, property, false, property);
        queryBuilderL.between(DetailEntity_.time, this.mStartDate, this.mEndDate);
        queryBuilderL.equal(DetailEntity_.detailType, 1L);
        Property<DetailEntity> property2 = DetailEntity_.isNotInclude;
        queryBuilderL.isNull(property2);
        queryBuilderL.or();
        queryBuilderL.equal(property2, false);
        Property<DetailEntity> property3 = DetailEntity_.bx;
        queryBuilderL.isNull(property3);
        queryBuilderL.or();
        queryBuilderL.equal(property3, 0L);
        h3.b.a(queryBuilderL, getBook());
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        updateData(listR, 1, this.mIncomeTypePosition + 10);
    }

    public void loadIncomePieChartAsync() {
        g.a(new c(this, 3));
    }

    public boolean loadSpeedingPieChart() {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        e.d(queryBuilderL, property, false, property);
        queryBuilderL.between(DetailEntity_.time, this.mStartDate, this.mEndDate);
        queryBuilderL.equal(DetailEntity_.detailType, 0L);
        Property<DetailEntity> property2 = DetailEntity_.isNotInclude;
        queryBuilderL.isNull(property2);
        queryBuilderL.or();
        queryBuilderL.equal(property2, false);
        Property<DetailEntity> property3 = DetailEntity_.bx;
        queryBuilderL.isNull(property3);
        queryBuilderL.or();
        queryBuilderL.equal(property3, 0L);
        h3.b.a(queryBuilderL, getBook());
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        updateData(listR, 0, this.mSpeedingTypePosition);
        return a.C(listR);
    }

    public void loadSpeedingPieChartAsync() {
        g.a(new c(this, 2));
    }

    public void resetDate() {
        this.mYearDate = false;
        this.mStartDate = com.ledger.jz.core.util.d.n();
        this.mEndDate = com.ledger.jz.core.util.d.k();
    }

    public void setBook(long[] jArr) {
        if (jArr == null) {
            jArr = q.c() == 1 ? new long[]{d.s().a().id} : new long[]{-1};
        }
        d.s().a().chartBooks = a.K(jArr);
        h.n(AccountBookEntity.class).j(d.s().a());
    }

    public void setCustomDate(boolean z4) {
        this.mCustomDate = z4;
    }

    public void setEndDate(Date date) {
        this.mEndDate = date;
    }

    public void setIncomeTypePosition(int i10) {
        this.mIncomeTypePosition = i10;
    }

    public void setShowAnim(boolean z4) {
        this.mShowAnim = z4;
    }

    public void setSpeedingTypePosition(int i10) {
        this.mSpeedingTypePosition = i10;
    }

    public void setStartDate(Date date) {
        this.mStartDate = date;
    }

    public void setYearDate(boolean z4) {
        this.mYearDate = z4;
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
