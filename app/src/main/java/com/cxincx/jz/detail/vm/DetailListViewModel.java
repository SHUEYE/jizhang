package com.cxincx.jz.detail.vm;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.detail.base.BaseDetailListViewModel;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.MemberEntity;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class DetailListViewModel extends BaseDetailListViewModel {
    public String mAvgBalance;
    public String mAvgIncome;
    public String mAvgPreferential;
    public String mAvgSpeeding;
    public String mKeyWord;
    public DetailQueryModel mSearchModel;
    public final MutableLiveData<List<f>> mGroupList = new MutableLiveData<>();
    public double mSumSpeeding = 0.0d;
    public double mSumIncome = 0.0d;
    public double mSumPreferential = 0.0d;
    public boolean mCurrentShowYearData = false;
    public boolean mResetAdapter = false;
    public boolean mCustomDate = false;
    public boolean mTopCardClickable = false;

    public String calAvg(double d) {
        if (!needShowAvg()) {
            return "";
        }
        Date dateN = com.cxincx.jz.setting.cycle.m.n(new Date());
        if (getEndDate().getTime() <= dateN.getTime()) {
            dateN = getEndDate();
        }
        return "日均 " + com.cxincx.jz.utils.b.e(d / ((double) com.cxincx.jz.setting.cycle.m.j(getStartDate(), dateN)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v10, resolved type: java.util.List */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    // Verified restoration copied from java-methods/com/cxincx/jz/detail/vm/DetailListViewModel.java; raw DEX member names.
    // Restoration source copied from java-methods/com/cxincx/jz/detail/vm/DetailListViewModel.java; raw DEX member names. See current build validation report.
    public synchronized java.util.List<f> transformData() {
    java.util.ArrayList<f> result = new java.util.ArrayList<>();
    this.mSumPreferential = 0.0d;
    this.mSumSpeeding = 0.0d;
    this.mSumIncome = 0.0d;
    if (k0.a.B(this.mDetailList)) {
        return result;
    }

    java.util.HashSet<Long> selectedMembers = getOnlyShowMember(this.mSearchModel);
    if (selectedMembers != null) {
        for (Object value : this.mDetailList) {
            DetailEntity detail = (DetailEntity) value;
            if (detail.memberSumAmount == -1.0d) {
            f1.b.t(detail, true);
            detail.memberSumAmount = 0.0d;
            for (Object memberValue : detail.members) {
                MemberEntity member = (MemberEntity) memberValue;
                if (selectedMembers.contains(Long.valueOf(member.id))) {
                    detail.memberSumAmount += member.amount;
                }
            }
            }
        }
    }

    for (Object value : this.mDetailList) {
        ((DetailEntity) value).z();
    }
    if (!this.mSearchModel.f1564y) {
        sortList();
    }

    java.util.LinkedHashMap<String, java.util.List> groups = new java.util.LinkedHashMap<>();
    if (this.mSearchModel.f1564y) {
        groups.put("最近识别数据", this.mDetailList);
    } else if (isSortByAmount()) {
        if (this.mSearchModel.f1550j) {
            DetailEntity first = (DetailEntity) this.mDetailList.get(0);
            groups.put(o1.h.r(first.time.getTime()), this.mDetailList);
        } else if (this.mSortType == 2) {
            groups.put("金额从高到低", this.mDetailList);
        } else {
            groups.put("金额从低到高", this.mDetailList);
        }
    } else {
        for (Object value : this.mDetailList) {
            DetailEntity detail = (DetailEntity) value;
            String key = this.mSearchModel.f1550j
                    ? DetailEntity.s(detail.time) : DetailEntity.r(detail.time);
            if (groups.containsKey(key)) {
                groups.get(key).add(detail);
            } else {
                java.util.ArrayList<DetailEntity> items = new java.util.ArrayList<>();
                items.add(detail);
                groups.put(key, items);
            }
        }
    }

    for (java.util.Map.Entry<String, java.util.List> entry : groups.entrySet()) {
        f group = new f();
        java.util.List items = entry.getValue();
        if (isSortByAmount() || this.mSearchModel.f1564y) {
            group.c = entry.getKey();
        } else {
            long timestamp = ((DetailEntity) items.get(0)).time.getTime();
            if (this.mSearchModel.f1550j) {
                group.c = o1.h.t(timestamp);
                group.g = o1.h.r(timestamp);
                group.f1593h = o1.h.o(timestamp);
            } else {
                group.c = o1.h.h(timestamp, true, false, false);
            }
        }
        group.f1093a = items;

        if (!this.mSearchModel.f1564y) {
            double income = 0.0d;
            double spending = 0.0d;
            double preferential = 0.0d;
            for (Object value : items) {
                DetailEntity detail = (DetailEntity) value;
                if (detail.bx == 0 && (!detail.isNotInclude || this.mSearchModel.A)) {
                    if (detail.detailType == 1) {
                        double amount = detail.memberSumAmount;
                        if (amount == -1.0d) {
                            amount = detail.amount - detail.refundAmount;
                        }
                        income += amount;
                    } else if (detail.detailType == 0) {
                        double amount = detail.memberSumAmount;
                        if (amount == -1.0d) {
                            amount = detail.amount - detail.refundAmount;
                        }
                        spending += amount;
                    }
                }
                // This accumulation intentionally stays outside the inclusion/bx test.
                if (detail.detailType == 0 && isPreferentialMode()) {
                    preferential += detail.preferentialAmount;
                }
            }
            if (!isSortByAmount() || this.mSearchModel.f1550j) {
                group.d = income;
                group.f1591e = spending;
                group.f1592f = income - spending;
            }
            this.mSumIncome += income;
            this.mSumSpeeding += spending;
            this.mSumPreferential += preferential;
            this.mAvgIncome = calAvg(this.mSumIncome);
            this.mAvgSpeeding = calAvg(this.mSumSpeeding);
            this.mAvgBalance = calAvg(this.mSumIncome - this.mSumSpeeding);
            this.mAvgPreferential = calAvg(this.mSumPreferential);
        }
        result.add(group);
    }
    return result;
}

    public void deleteEntity(DetailEntity detailEntity) {
        com.cxincx.jz.core.db.m.g(detailEntity, true);
    }
    public List<DetailEntity> getAllDetailEntity() {
        return this.mDetailList;
    }

    public String getAvgBalance() {
        return this.mAvgBalance;
    }

    public String getAvgIncome() {
        return this.mAvgIncome;
    }

    public String getAvgPreferential() {
        return this.mAvgPreferential;
    }

    public String getAvgSpeeding() {
        return this.mAvgSpeeding;
    }

    public String getDate(boolean z4) {
        if (this.mCustomDate) {
            DetailQueryModel detailQueryModel = this.mSearchModel;
            return com.cxincx.jz.widget.datepicker.h.a(detailQueryModel.f1548h, detailQueryModel.f1549i);
        }
        DetailQueryModel detailQueryModel2 = this.mSearchModel;
        Date date = detailQueryModel2.f1548h;
        if (date == null) {
            return "";
        }
        if (z4) {
            return detailQueryModel2.f1550j ? o1.h.s(date.getTime()) : o1.h.u(date.getTime());
        }
        return detailQueryModel2.f1550j ? o1.h.r(date.getTime()) : o1.h.t(date.getTime());
    }

    public int getDateType() {
        if (isCustomDate()) {
            return 2;
        }
        return isYearDate() ? 1 : 0;
    }

    public Date getEndDate() {
        return this.mSearchModel.f1549i;
    }

    public MutableLiveData<List<f>> getGroupList() {
        return this.mGroupList;
    }

    public DetailQueryModel getSearchModel() {
        return this.mSearchModel;
    }

    public Date getStartDate() {
        return this.mSearchModel.f1548h;
    }

    public double getSumIncome() {
        return this.mSumIncome;
    }

    public double getSumPreferential() {
        return this.mSumPreferential;
    }

    public double getSumSpeeding() {
        return this.mSumSpeeding;
    }

    public String getTitle() {
        if (!TextUtils.isEmpty(this.mSearchModel.f1544a)) {
            return this.mSearchModel.f1544a;
        }
        String date = getDate(true);
        return TextUtils.isEmpty(date) ? BaseApplication.f1092a.getString(com.cxincx.jz.R.string.new_detail_label) : date;
    }

    public boolean isCurrentShowYearData() {
        return this.mCurrentShowYearData;
    }

    public boolean isCustomDate() {
        return this.mCustomDate;
    }

    public boolean isPreferentialMode() {
        DetailFilterModel detailFilterModel;
        DetailQueryModel detailQueryModel = this.mSearchModel;
        return (detailQueryModel == null || (detailFilterModel = detailQueryModel.H) == null || !detailFilterModel.f1467p) ? false : true;
    }

    public boolean isResetAdapter() {
        return this.mResetAdapter;
    }

    public boolean isTopCardClickable() {
        return this.mTopCardClickable;
    }

    public boolean isYearDate() {
        return this.mSearchModel.f1550j;
    }
    public void loadData() {
        j7.c.a("DetailListViewModel loadData");
        com.cxincx.jz.core.util.g.a(new i(this));
    }

    public boolean needShowAvg() {
        return getStartDate() != null && getStartDate().getTime() > 0 && getEndDate() != null && com.cxincx.jz.setting.cycle.m.j(getStartDate(), getEndDate()) > 1;
    }
    public void onNoArguments() {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        this.mSearchModel = detailQueryModel;
        detailQueryModel.f1548h = com.cxincx.jz.core.util.d.n();
        this.mSearchModel.f1549i = com.cxincx.jz.core.util.d.k();
        this.mTopCardClickable = true;
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init2", 0L);
        if (j3 <= 0) {
            DetailQueryModel detailQueryModel = (DetailQueryModel) bundle.getParcelable("init");
            if (detailQueryModel != null) {
                this.mSearchModel = detailQueryModel;
                return;
            } else {
                onNoArguments();
                return;
            }
        }
        DetailEntity detailEntity = (DetailEntity) com.cxincx.jz.core.db.h.n(DetailEntity.class).d(j3);
        if (detailEntity == null) {
            onNoArguments();
            return;
        }
        DetailQueryModel detailQueryModel2 = new DetailQueryModel();
        this.mSearchModel = detailQueryModel2;
        detailQueryModel2.f1548h = com.cxincx.jz.core.util.d.p(detailEntity.time);
        this.mSearchModel.f1549i = com.cxincx.jz.core.util.d.m(detailEntity.time);
        this.mBatchMode = true;
        this.mTopCardClickable = true;
        selectItem(detailEntity);
    }

    public void setCurrentShowYearData(boolean z4) {
        this.mCurrentShowYearData = z4;
    }

    public void setCustomDate(boolean z4) {
        this.mCustomDate = z4;
    }

    public void setEndDate(Date date) {
        this.mSearchModel.f1549i = date;
    }

    public void setKeyWord(String str) {
        this.mKeyWord = str;
        loadData();
    }

    public void setResetAdapter(boolean z4) {
        this.mResetAdapter = z4;
    }

    public void setSearchModel(DetailQueryModel detailQueryModel) {
        this.mSearchModel = detailQueryModel;
    }

    public void setSortByAmount(int i10) {
        this.mSortType = i10;
        if (this.mDetailList != null) {
            if (this.mSearchModel.f1550j) {
                this.mResetAdapter = true;
            }
            this.mGroupList.setValue(transformData());
        }
    }

    public void setStartDate(Date date) {
        this.mSearchModel.f1548h = date;
    }

    public void setYearDate(boolean z4) {
        this.mSearchModel.f1550j = z4;
    }

    public boolean showItemDate() {
        return isSortByAmount() || this.mSearchModel.f1564y;
    }

    public void updateDate(int i10) {
        Date date;
        this.mResetAdapter = true;
        Calendar calendar = Calendar.getInstance();
        if (this.mCustomDate) {
            DetailQueryModel detailQueryModel = this.mSearchModel;
            Date date2 = detailQueryModel.f1548h;
            if (date2 != null && (date = detailQueryModel.f1549i) != null) {
                int iJ = com.cxincx.jz.setting.cycle.m.j(date2, date) * i10;
                calendar.setTime(this.mSearchModel.f1548h);
                calendar.add(5, iJ);
                this.mSearchModel.f1548h = com.cxincx.jz.setting.cycle.m.o(calendar.getTime());
                calendar.setTime(this.mSearchModel.f1549i);
                calendar.add(5, iJ);
                this.mSearchModel.f1549i = com.cxincx.jz.setting.cycle.m.n(calendar.getTime());
            }
        } else {
            DetailQueryModel detailQueryModel2 = this.mSearchModel;
            if (detailQueryModel2.f1550j) {
                calendar.setTime(detailQueryModel2.f1548h);
                calendar.add(1, i10);
                this.mSearchModel.f1548h = com.cxincx.jz.core.util.d.w(calendar, false);
                this.mSearchModel.f1549i = com.cxincx.jz.core.util.d.u(calendar, false);
            } else {
                calendar.setTime(detailQueryModel2.f1548h);
                calendar.add(2, i10);
                this.mSearchModel.f1548h = com.cxincx.jz.core.util.d.o(calendar, false);
                this.mSearchModel.f1549i = com.cxincx.jz.core.util.d.l(calendar, false);
            }
        }
        loadData();
    }
}
