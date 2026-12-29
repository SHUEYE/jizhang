package com.cxincx.jz.main.budget.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import io.objectbox.Cursor;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import java.util.ArrayList;
import java.util.List;
import k0.a;
import com.cxincx.jz.core.util.d;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetTransferViewModel extends BaseViewModel {
    public BudgetItemEntity mFromEntity;
    public List<BudgetItemEntity> mList;
    public String[] mNames;
    public BudgetItemEntity mToEntity;

    public static void updateNextTime() {
        QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
        queryBuilderL.equal(BudgetItemEntity_.isRepeat, true);
        queryBuilderL.greaterOrEqual(BudgetItemEntity_.transferValidTime, System.currentTimeMillis());
        Query queryD = queryBuilderL.build();
        List<BudgetItemEntity> listR = queryD.find();
        queryD.close();
        if (a.C(listR)) {
            for (BudgetItemEntity budgetItemEntity : listR) {
                budgetItemEntity.transferValidTime = budgetItemEntity.b();
                c.a(budgetItemEntity.name + " update transferValidTime " + o1.h.y(budgetItemEntity.transferValidTime));
            }
            h.n(BudgetItemEntity.class).k(listR);
        }
    }

    public BudgetItemEntity getFromEntity() {
        return this.mFromEntity;
    }

    public List<BudgetItemEntity> getList() {
        return this.mList;
    }

    public double getMaxAmount() {
        return d.A(Math.max(0.0d, this.mFromEntity.d() - this.mFromEntity.speeding));
    }

    public String[] getNames() {
        return this.mNames;
    }

    public BudgetItemEntity getToEntity() {
        return this.mToEntity;
    }

    public boolean isSpeedingType() {
        BudgetItemEntity budgetItemEntity = this.mFromEntity;
        return budgetItemEntity == null || budgetItemEntity.detailType == 0;
    }
    public void loadData() {
    }
    public void onNoArguments() {
        if (this.mFromEntity == null) {
            return;
        }
        this.mList = new ArrayList();
        QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
        queryBuilderL.equal(BudgetItemEntity_.bookId, com.cxincx.jz.core.state.d.s().a().id);
        queryBuilderL.equal(BudgetItemEntity_.detailType, this.mFromEntity.detailType);
        queryBuilderL.equal(BudgetItemEntity_.isRepeat, true);
        queryBuilderL.order(BudgetItemEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        for (Object obj : queryD.find()) {
            BudgetItemEntity budgetItemEntity = (BudgetItemEntity) obj;
            BudgetItemEntity budgetItemEntity2 = this.mFromEntity;
            if (!budgetItemEntity2.isRepeat) {
                this.mList.add(budgetItemEntity);
            } else if (budgetItemEntity2.type == budgetItemEntity.type) {
                this.mList.add(budgetItemEntity);
            }
        }
        queryD.setParameter(BudgetItemEntity_.isRepeat, 0L);
        this.mList.addAll(queryD.find());
        queryD.close();
        this.mNames = new String[this.mList.size()];
        int size = this.mList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mNames[i10] = this.mList.get(i10).name;
        }
    }

    public void save(double d) {
        if (this.mFromEntity.isRepeat) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BudgetItemEntity budgetItemEntity = this.mFromEntity;
            if (jCurrentTimeMillis > budgetItemEntity.transferValidTime) {
                budgetItemEntity.transferAmount = 0.0d;
            }
        }
        if (this.mToEntity.isRepeat) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            BudgetItemEntity budgetItemEntity2 = this.mToEntity;
            if (jCurrentTimeMillis2 > budgetItemEntity2.transferValidTime) {
                budgetItemEntity2.transferAmount = 0.0d;
            }
        }
        BudgetItemEntity budgetItemEntity3 = this.mFromEntity;
        budgetItemEntity3.transferAmount -= d;
        this.mToEntity.transferAmount += d;
        if (budgetItemEntity3.isRepeat) {
            budgetItemEntity3.transferValidTime = budgetItemEntity3.b();
        }
        BudgetItemEntity budgetItemEntity4 = this.mToEntity;
        if (budgetItemEntity4.isRepeat) {
            budgetItemEntity4.transferValidTime = budgetItemEntity4.b();
        }
        j8.a aVarN = h.n(BudgetItemEntity.class);
        aVarN.j(this.mFromEntity);
        aVarN.j(this.mToEntity);
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        if (j3 > 0) {
            setFromEntity((BudgetItemEntity) h.n(BudgetItemEntity.class).d(j3));
        }
        onNoArguments();
    }

    public void setFromEntity(BudgetItemEntity budgetItemEntity) {
        this.mFromEntity = budgetItemEntity;
        if (budgetItemEntity != null) {
            budgetItemEntity.e();
            BudgetItemEntity budgetItemEntity2 = this.mFromEntity;
            budgetItemEntity2.speeding = q.i(budgetItemEntity2.startDate, budgetItemEntity2.endDate, a.H(budgetItemEntity2.itemTypes), a.H(this.mFromEntity.accounts), a.H(this.mFromEntity.members), a.H(this.mFromEntity.shops), a.H(this.mFromEntity.tags), this.mFromEntity.detailType, com.cxincx.jz.core.state.d.c());
        }
    }

    public void setToEntity(BudgetItemEntity budgetItemEntity) {
        this.mToEntity = budgetItemEntity;
    }
}
