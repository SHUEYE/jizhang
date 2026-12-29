package com.ledger.jz.main.budget.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.entity.BudgetItemEntity_;
import com.ledger.jz.widget.appwidget.AppWidget;
import da.e;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import k0.a;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetEditViewModel extends BaseViewModel {
    public BudgetItemEntity entity;
    public boolean isEditMode;

    public long[] getAccountIds() {
        return a.H(this.entity.accounts);
    }

    public BudgetItemEntity getEntity() {
        return this.entity;
    }

    public long[] getMemberIds() {
        return a.H(this.entity.members);
    }

    public long[] getShopIds() {
        return a.H(this.entity.shops);
    }

    public long[] getTagIds() {
        return a.H(this.entity.tags);
    }

    public long[] getTypeIds() {
        return a.H(this.entity.itemTypes);
    }

    public boolean isEditMode() {
        return this.isEditMode;
    }
    public void loadData() {
    }
    public void onNoArguments() {
        BudgetItemEntity budgetItemEntity = new BudgetItemEntity();
        this.entity = budgetItemEntity;
        budgetItemEntity.bookId = d.s().a().id;
        this.entity.startDate = com.ledger.jz.core.util.d.n();
        this.entity.endDate = com.ledger.jz.core.util.d.k();
        this.entity.icon = "iw7c_155";
    }

    public void save(String str) {
        BudgetItemEntity budgetItemEntity = this.entity;
        budgetItemEntity.name = str;
        if (budgetItemEntity.isCarryOver) {
            budgetItemEntity.nextCarryOverTime = budgetItemEntity.a(System.currentTimeMillis());
        } else {
            budgetItemEntity.nextCarryOverTime = 0L;
        }
        h.n(BudgetItemEntity.class).j(this.entity);
        if (this.entity.isDefault) {
            AppWidget.b();
        }
        e.b().e(new r3.a());
    }

    public void setAccountIds(long[] jArr) {
        this.entity.accounts = a.K(jArr);
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        if (j3 > 0) {
            BudgetItemEntity budgetItemEntity = (BudgetItemEntity) h.n(BudgetItemEntity.class).d(j3);
            this.entity = budgetItemEntity;
            if (budgetItemEntity != null) {
                this.isEditMode = true;
            } else {
                onNoArguments();
            }
        } else {
            onNoArguments();
        }
        this.entity.detailType = bundle.getInt("init2", 0);
    }

    public void setMemberIds(long[] jArr) {
        this.entity.members = a.K(jArr);
    }

    public void setShopIds(long[] jArr) {
        this.entity.shops = a.K(jArr);
    }

    public void setTagIds(long[] jArr) {
        this.entity.tags = a.K(jArr);
    }

    public void setTypeIds(long[] jArr) {
        this.entity.itemTypes = a.K(jArr);
    }

    public boolean verifySomeName(String str) {
        QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
        queryBuilderL.equal(BudgetItemEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(BudgetItemEntity_.bookId, this.entity.bookId);
        queryBuilderL.notEqual(BudgetItemEntity_.id, this.entity.id);
        int i10 = this.entity.detailType;
        if (i10 != 0) {
            queryBuilderL.equal(BudgetItemEntity_.detailType, i10);
        } else {
            Property<BudgetItemEntity> property = BudgetItemEntity_.detailType;
            f.z(queryBuilderL, property, 0L, property);
        }
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() > 0;
        queryD.close();
        return z4;
    }
}
