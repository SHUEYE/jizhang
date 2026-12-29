package com.ledger.jz.main.budget.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.BudgetEntity;
import com.ledger.jz.entity.BudgetEntity_;
import com.ledger.jz.entity.BudgetItemEntity;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.List;
import k0.a;
import o1.i;
import com.ledger.jz.core.util.g;
import s3.b;
import s3.c;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetViewModel extends BaseViewModel {
    public static final String KEY_INDEX = "budget_date_index";
    public static final String KEY_TAB = "budget_tab_index";
    public static final int TYPE_ALL = -2;
    public static final int TYPE_CUSTOM = -1;
    public static final int TYPE_MONTH = 0;
    public static final int TYPE_WEEK = 2;
    public static final int TYPE_YEAR = 1;
    public boolean mSortMode;
    public final MutableLiveData<List<b>> mLiveData = new MutableLiveData<>();
    public int mDetailType = 0;
    public int mDateType = -2;
    public boolean mShowHide = false;

    public static boolean hasOldBudgetData() {
        QueryBuilder queryBuilderL = h.n(BudgetEntity.class).l();
        Property<BudgetEntity> property = BudgetEntity_.type;
        queryBuilderL.equal(property, 1L);
        queryBuilderL.or();
        queryBuilderL.equal(property, 2L);
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() > 0;
        queryD.close();
        return z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<b> loadAllBudget(int i10, int i11, boolean z4, boolean z7) {
        ArrayList arrayList = new ArrayList();
        h.H(new c(i10, i11, z7, z4, arrayList));
        return arrayList;
    }

    @NonNull
    public static List<BudgetItemEntity> loadItemList(int i10, int i11, boolean z4, boolean z7) {
        ArrayList arrayList = new ArrayList();
        List<b> listLoadAllBudget = loadAllBudget(i10, i11, z4, z7);
        if (a.C(listLoadAllBudget)) {
            for (int i12 = 0; i12 < listLoadAllBudget.size(); i12++) {
                arrayList.addAll(listLoadAllBudget.get(i12).f1093a);
            }
        }
        return arrayList;
    }

    public int getDateType() {
        return this.mDateType;
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public MutableLiveData<List<b>> getLiveData() {
        return this.mLiveData;
    }

    public boolean isSortMode() {
        return this.mSortMode;
    }
    public void loadData() {
        g.a(new i(7, this));
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mDetailType = bundle.getInt("init", 0);
        boolean z4 = bundle.getBoolean("init2", false);
        this.mShowHide = z4;
        if (z4) {
            return;
        }
        this.mDateType = AppConfigEntity.b(KEY_INDEX + this.mDetailType, -2);
    }

    public void setDateType(int i10) {
        if (this.mDateType != i10) {
            this.mDateType = i10;
            if (!this.mShowHide) {
                AppConfigEntity.d(Integer.valueOf(this.mDateType), KEY_INDEX + this.mDetailType);
            }
            loadData();
        }
    }

    public void setSortMode(boolean z4) {
        this.mSortMode = z4;
    }
}
