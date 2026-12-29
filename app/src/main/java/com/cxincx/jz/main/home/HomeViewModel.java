package com.cxincx.jz.main.home;

import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.m;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.AutoDraftEntity;
import com.cxincx.jz.entity.AutoDraftEntity_;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.SmsEntity;
import com.cxincx.jz.entity.SmsEntity_;
import com.cxincx.jz.main.budget.vm.BudgetViewModel;
import com.cxincx.jz.setting.recycle.vm.RecycleTypeViewModel;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class HomeViewModel extends BaseViewModel {
    public static final int BACKUP_TIP_HIDE = 0;
    public static final int BACKUP_TIP_SHOW_ALIYUNPAN_INVALID = 3;
    public static final int BACKUP_TIP_SHOW_NO_AUTO = 1;
    public static final int BACKUP_TIP_SHOW_NO_WEB_AUTO = 2;
    public boolean mHideBudgetMore;
    public final MutableLiveData<List<DetailEntity>> mDetailList = new MutableLiveData<>();
    public final MutableLiveData<w3.b> mTodayData = new MutableLiveData<>();
    public final MutableLiveData<i> mMonthDataModel = new MutableLiveData<>();
    public final MutableLiveData<String> mBxData = new MutableLiveData<>();
    public final MutableLiveData<Long> mSmsData = new MutableLiveData<>();
    public final MutableLiveData<Long> mDraftData = new MutableLiveData<>();
    public final MutableLiveData<String> mPreIncomeData = new MutableLiveData<>();
    public final MutableLiveData<String> mPreSpeedingData = new MutableLiveData<>();
    public final MutableLiveData<String> mCycleData = new MutableLiveData<>();
    public final MutableLiveData<Boolean> mRecycleTip = new MutableLiveData<>();
    public final MutableLiveData<List<BudgetItemEntity>> mBudgetItemList = new MutableLiveData<>();
    public final MutableLiveData<Void> mLoadData = new MutableLiveData<>();

    /* JADX INFO: Access modifiers changed from: private */
    public void loadRecycleCount() {
        this.mRecycleTip.postValue(Boolean.valueOf(RecycleTypeViewModel.getDeleteDetailCount() > 500));
    }

    public void deleteEntity(int i10) {
        List<DetailEntity> value = this.mDetailList.getValue();
        if (value == null) {
            return;
        }
        m.g(value.get(i10), true);
    }

    public int getBackupGuide() {
        List<DetailEntity> value = getDetailList().getValue();
        if (value != null && value.size() >= 3) {
            boolean zB = com.cxincx.jz.core.state.d.b("auto_backup", false);
            boolean z4 = (com.cxincx.jz.core.state.d.y() || com.cxincx.jz.core.state.d.x()) && new i4.d().a();
            if (!zB && !z4) {
                return 1;
            }
            if (!z4 && o1.a.f7875i) {
                if (com.cxincx.jz.core.state.d.b("backup_tip_need_show_web", true)) {
                    return 2;
                }
            }
        }
        return 0;
    }

    public MutableLiveData<List<BudgetItemEntity>> getBudgetItemList() {
        return this.mBudgetItemList;
    }

    public MutableLiveData<String> getBxData() {
        return this.mBxData;
    }

    public MutableLiveData<String> getCycleData() {
        return this.mCycleData;
    }

    public MutableLiveData<List<DetailEntity>> getDetailList() {
        return this.mDetailList;
    }

    public MutableLiveData<Long> getDraftData() {
        return this.mDraftData;
    }

    public MutableLiveData<Void> getLoadData() {
        return this.mLoadData;
    }

    public MutableLiveData<i> getMonthDataModel() {
        return this.mMonthDataModel;
    }

    public MutableLiveData<String> getPreIncomeData() {
        return this.mPreIncomeData;
    }

    public MutableLiveData<String> getPreSpeedingData() {
        return this.mPreSpeedingData;
    }

    public MutableLiveData<Boolean> getRecycleTip() {
        return this.mRecycleTip;
    }

    public MutableLiveData<Long> getSmsData() {
        return this.mSmsData;
    }

    public MutableLiveData<w3.b> getTodayData() {
        return this.mTodayData;
    }

    public boolean isHideBudgetMore() {
        return this.mHideBudgetMore;
    }

    public void loadBudgetData() {
        if (com.cxincx.jz.core.state.d.v() || com.cxincx.jz.core.state.d.s().hideBudgetItem || com.cxincx.jz.utils.a.f2408b) {
            this.mBudgetItemList.postValue(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(BudgetViewModel.loadItemList(-2, 0, false, true));
        arrayList.addAll(BudgetViewModel.loadItemList(-2, 1, false, true));
        arrayList.addAll(BudgetViewModel.loadItemList(-2, 2, false, true));
        this.mBudgetItemList.postValue(arrayList);
    }
    public void loadData() {
        com.cxincx.jz.core.util.g.a(new com.cxincx.jz.chart.g(3, this));
    }

    public void loadDraftData() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AutoDraftEntity.class).l();
        queryBuilderL.equal(AutoDraftEntity_.read, false);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        this.mDraftData.postValue(Long.valueOf(jD));
    }

    public void loadMonthData() {
        i iVar = new i();
        iVar.c = q.n(com.cxincx.jz.core.state.d.s().b().f1791h1);
        iVar.f2006b = q.n(com.cxincx.jz.core.state.d.s().b().h2);
        iVar.f2005a = q.n(com.cxincx.jz.core.state.d.s().b().f1792h3);
        this.mMonthDataModel.postValue(iVar);
    }

    public void loadRecentList() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        q.S(queryBuilderL);
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        com.cxincx.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.equal(DetailEntity_.accountBookId, com.cxincx.jz.core.state.d.s().a().id);
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listS = queryD.find(0L, Math.min(AppConfigEntity.b("home_detail_count", 4), 6));
        queryD.close();
        if (com.cxincx.jz.utils.a.f2408b) {
            this.mDetailList.postValue(new ArrayList());
            return;
        }
        for (int i10 = 0; i10 < listS.size(); i10++) {
            listS.get(i10).z();
        }
        this.mDetailList.postValue(listS);
    }

    public void loadSmsData() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(SmsEntity.class).l();
        queryBuilderL.equal(SmsEntity_.read, false);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        this.mSmsData.postValue(Long.valueOf(jD));
    }

    public void loadTodayData() {
        w3.b bVar = new w3.b();
        Date date = new Date();
        long time = date.getTime();
        StringBuilder sb = new StringBuilder();
        sb.append(o1.h.p(time));
        sb.append(" ");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        int i10 = calendar.get(7);
        if (o1.h.f7887b == null) {
            o1.h.f7887b = BaseApplication.f1092a.getResources().getStringArray(n2.b.base_week_arr);
        }
        sb.append(o1.h.f7887b[i10 - 1]);
        bVar.f9222a = sb.toString();
        Date dateO = com.cxincx.jz.setting.cycle.m.o(date);
        Date dateN = com.cxincx.jz.setting.cycle.m.n(date);
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        Property<DetailEntity> property = DetailEntity_.isDelete;
        queryBuilderL.equal(property, false);
        Property<DetailEntity> property2 = DetailEntity_.accountBookId;
        queryBuilderL.equal(property2, com.cxincx.jz.core.state.d.s().a().id);
        Property<DetailEntity> property3 = DetailEntity_.time;
        queryBuilderL.between(property3, dateO, dateN);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD > 0 && !com.cxincx.jz.utils.a.f2408b) {
            QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
            queryBuilderL2.equal(property, false);
            Property<DetailEntity> property4 = DetailEntity_.isPre;
            queryBuilderL2.equal(property4, false);
            queryBuilderL2.or();
            queryBuilderL2.isNull(property4);
            queryBuilderL2.equal(property2, com.cxincx.jz.core.state.d.s().a().id);
            Property<DetailEntity> property5 = DetailEntity_.detailType;
            queryBuilderL2.equal(property5, 1L);
            Property<DetailEntity> property6 = DetailEntity_.isNotInclude;
            queryBuilderL2.isNull(property6);
            queryBuilderL2.or();
            queryBuilderL2.equal(property6, false);
            Property<DetailEntity> property7 = DetailEntity_.bx;
            queryBuilderL2.isNull(property7);
            queryBuilderL2.or();
            queryBuilderL2.equal(property7, 0L);
            queryBuilderL2.between(property3, dateO, dateN);
            Query queryD2 = queryBuilderL2.build();
            Property<DetailEntity> property8 = DetailEntity_.amount;
            double dB = (queryD2).property(property8).sumDouble();
            Property<DetailEntity> property9 = DetailEntity_.refundAmount;
            double dB2 = dB - (queryD2).property(property9).sumDouble();
            queryD2.setParameter(property5, 0L);
            double dB3 = (queryD2).property(property8).sumDouble() - (queryD2).property(property9).sumDouble();
            queryD2.close();
            bVar.c = dB2;
            bVar.f9223b = dB3;
            bVar.d = true;
        }
        this.mTodayData.postValue(bVar);
    }

    public void setHideBudgetMore(boolean z4) {
        this.mHideBudgetMore = z4;
    }
}
