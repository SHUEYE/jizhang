// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package o1;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import com.ledger.base.service.BaseForegroundService;
import com.ledger.jz.detail.search.vm.SearchFilterViewModel;
import com.ledger.jz.detail.search.vm.SearchViewModel;
import com.ledger.jz.detail.setting.vm.DetailCommonRemarkViewModel;
import com.ledger.jz.entity.CommonFilterEntity;
import com.ledger.jz.entity.CommonFilterEntity_;
import com.ledger.jz.entity.CommonRemarkEntity;
import com.ledger.jz.entity.CommonRemarkEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.ImportBillEntity;
import com.ledger.jz.entity.ImportBillEntity_;
import com.ledger.jz.entity.SearchHistoryEntity;
import com.ledger.jz.entity.SearchHistoryEntity_;
import com.ledger.jz.main.budget.vm.BudgetViewModel;
import com.ledger.jz.main.vm.MainViewModel;
import com.ledger.jz.setting.cycle.m;
import com.ledger.jz.setting.export.vm.ImportAccountViewModel;
import com.ledger.jz.setting.export.vm.ImportDetailViewModel;
import com.ledger.jz.setting.export.vm.ImportManageViewModel;

import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7889b;

    public /* synthetic */ i(int i10, Object obj) {
        this.f7888a = i10;
        this.f7889b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7888a) {
            case 0:
            case 8:
                return;
            case 1:
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(CommonFilterEntity.class).l();
                Property<CommonFilterEntity> property = CommonFilterEntity_.bookId;
                long jC = com.ledger.jz.core.state.d.c();
                SearchFilterViewModel searchFilterViewModel = (SearchFilterViewModel) this.f7889b;
                queryBuilderL.equal(property, (((long) (searchFilterViewModel.mFrom + 1)) * 10000000000000000L) + jC);
                queryBuilderL.order(CommonFilterEntity_.order, 1);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                queryD.close();
                searchFilterViewModel.mLiveData.postValue(listR);
                return;
            case 2:
                QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(SearchHistoryEntity.class).l();
                queryBuilderL2.equal(SearchHistoryEntity_.bookId, com.ledger.jz.core.state.d.s().a().id);
                queryBuilderL2.order(SearchHistoryEntity_.order, 1);
                Query queryD2 = queryBuilderL2.build();
                ((SearchViewModel) this.f7889b).mHistory.postValue(queryD2.find(0L, 20L));
                queryD2.close();
                return;
            case 3:
                com.ledger.jz.core.db.h.n(SearchHistoryEntity.class).p((SearchHistoryEntity) this.f7889b);
                return;
            case 4:
                BaseForegroundService baseForegroundService = (BaseForegroundService) this.f7889b;
                if (baseForegroundService.f1110a) {
                    return;
                }
                try {
                    baseForegroundService.stopSelf();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 5:
                QueryBuilder queryBuilderL3 = com.ledger.jz.core.db.h.n(CommonRemarkEntity.class).l();
                queryBuilderL3.order(CommonRemarkEntity_.order, 1);
                Query queryD3 = queryBuilderL3.build();
                List listR2 = queryD3.find();
                queryD3.close();
                ((DetailCommonRemarkViewModel) this.f7889b).mLiveData.postValue(listR2);
                return;
            
            case 7:
                BudgetViewModel budgetViewModel = (BudgetViewModel) this.f7889b;
                budgetViewModel.mLiveData.postValue(BudgetViewModel.loadAllBudget(budgetViewModel.mDateType, budgetViewModel.mDetailType, budgetViewModel.mShowHide, false));
                return;
            case 9:
                MutableLiveData mutableLiveData = ((ImportAccountViewModel) this.f7889b).mLiveData;
                s4.a aVarA = s4.d.a();
                ArrayList arrayList = null;
                if (s4.a.f8965f != null) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        com.ledger.jz.core.db.h.H(new c(7, aVarA, arrayList2));
                        arrayList = arrayList2;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                }
                mutableLiveData.postValue(arrayList);
                return;
            case 10:
                for (t4.a aVar : (List<t4.a>) ((c5.a) this.f7889b).f334e) {
                    com.ledger.jz.setting.auto.billparser.e.k(aVar.f9032a, aVar.c);
                }
                return;
            case 11:
                ImportDetailViewModel importDetailViewModel = (ImportDetailViewModel) this.f7889b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) importDetailViewModel.mSelectSet.getValue();
                ArrayList<DetailEntity> arrayListL = s4.d.a().l();
                if (arrayListL != null) {
                    for (DetailEntity detailEntity : arrayListL) {
                        if (!detailEntity.sameImport) {
                            linkedHashSet.add(detailEntity);
                        }
                    }
                }
                importDetailViewModel.mLiveData.postValue(arrayListL);
                importDetailViewModel.mSelectSet.postValue(linkedHashSet);
                return;
            case 12:
                QueryBuilder queryBuilderL4 = com.ledger.jz.core.db.h.n(ImportBillEntity.class).l();
                queryBuilderL4.order(ImportBillEntity_.id, 1);
                Query queryD4 = queryBuilderL4.build();
                List<ImportBillEntity> listR3 = queryD4.find();
                queryD4.close();
                ArrayList arrayList3 = new ArrayList();
                for (ImportBillEntity importBillEntity : listR3) {
                    long j3 = importBillEntity.id;
                    QueryBuilder queryBuilderL5 = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
                    queryBuilderL5.equal(DetailEntity_.isDelete, false);
                    queryBuilderL5.equal(DetailEntity_.from, 4L);
                    queryBuilderL5.equal(DetailEntity_.cycleId, j3);
                    Query queryD5 = queryBuilderL5.build();
                    long jD = queryD5.count();
                    queryD5.close();
                    importBillEntity.count = jD;
                    if (jD == 0) {
                        com.ledger.jz.core.db.h.n(ImportBillEntity.class).p(importBillEntity);
                    } else {
                        arrayList3.add(importBillEntity);
                    }
                }
                ((ImportManageViewModel) this.f7889b).mLiveData.postValue(arrayList3);
                return;
            
            case 14:
                try {
                    ((MainViewModel) this.f7889b).mNetTimeLiveData.postValue(Long.valueOf(m.m()));
                } catch (Throwable ignored) {
                }
                return;
            default:
                return;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.search.vm.SearchFilterViewModel.a(com.ledger.jz.detail.search.vm.SearchFilterViewModel):int */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.search.vm.SearchViewModel.c(com.ledger.jz.detail.search.vm.SearchViewModel):androidx.lifecycle.MutableLiveData */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.setting.vm.DetailCommonRemarkViewModel.a(com.ledger.jz.detail.setting.vm.DetailCommonRemarkViewModel):androidx.lifecycle.MutableLiveData */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.budget.vm.BudgetViewModel.c(com.ledger.jz.main.budget.vm.BudgetViewModel):androidx.lifecycle.MutableLiveData */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.vm.MainViewModel.a(com.ledger.jz.main.vm.MainViewModel):androidx.lifecycle.MutableLiveData */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.export.vm.ImportAccountViewModel.a(com.ledger.jz.setting.export.vm.ImportAccountViewModel):androidx.lifecycle.MutableLiveData */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.export.vm.ImportDetailViewModel.b(com.ledger.jz.setting.export.vm.ImportDetailViewModel):androidx.lifecycle.MutableLiveData */
    
    /* JADX DEBUG: Multi-variable search result rejected for r1v27, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
}
