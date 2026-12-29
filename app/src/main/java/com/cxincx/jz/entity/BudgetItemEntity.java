package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Property;
import io.objectbox.annotation.Entity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class BudgetItemEntity implements Comparable<BudgetItemEntity> {
    public static final int MAX_SHOW_HOME_COUNT = 18;
    public static final int TYPE_MONTH = 0;
    public static final int TYPE_WEEK = 2;
    public static final int TYPE_YEAR = 1;
    transient BoxStore __boxStore;
    public List<Long> accounts;
    public double amount;
    public long bookId;
    public Date endDate;
    public String icon;
    public long id;
    public boolean isCarryOver;
    public List<Long> itemTypes;
    public List<Long> members;
    public String name;
    public long nextCarryOverTime;
    public List<Long> shops;
    public double speeding;
    public Date startDate;
    public List<Long> tags;
    public double todaySpeeding;
    public long transferValidTime;
    public ToOne<BudgetGroupEntity> group = new ToOne<>(this, BudgetItemEntity_.group);
    public boolean isRepeat = true;
    public int type = 0;
    public double carryOverAmount = 0.0d;
    public long order = 0;
    public int detailType = 0;
    public boolean showHome = false;
    public boolean isDefault = false;
    public double transferAmount = 0.0d;
    public boolean isHide = false;

    public static BudgetItemEntity c(long j3, boolean z4) {
        BudgetItemEntity budgetItemEntity = new BudgetItemEntity();
        budgetItemEntity.group.setTarget(com.cxincx.jz.core.db.q.p(j3));
        budgetItemEntity.name = "本月预算";
        budgetItemEntity.bookId = j3;
        budgetItemEntity.isDefault = true;
        budgetItemEntity.detailType = 0;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(BudgetEntity.class).l();
        Property<BudgetEntity> property = BudgetEntity_.type;
        queryBuilderL.isNull(property);
        queryBuilderL.or();
        queryBuilderL.equal(property, 0L);
        queryBuilderL.order(BudgetEntity_.id, 1);
        if (j3 > 1) {
            queryBuilderL.equal(BudgetEntity_.bookId, j3);
        } else {
            Property<BudgetEntity> property2 = BudgetEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property2, j3, property2);
        }
        Query queryD = queryBuilderL.build();
        BudgetEntity budgetEntity = (BudgetEntity) queryD.findFirst();
        queryD.close();
        budgetItemEntity.amount = budgetEntity != null ? budgetEntity.limit : com.cxincx.jz.core.util.d.C(d3.b.c("budget"));
        budgetItemEntity.icon = "iw7c_155";
        budgetItemEntity.startDate = com.cxincx.jz.core.util.d.n();
        budgetItemEntity.endDate = com.cxincx.jz.core.util.d.k();
        budgetItemEntity.isRepeat = true;
        if (z4) {
            budgetItemEntity.showHome = true;
        } else {
            budgetItemEntity.showHome = !com.cxincx.jz.core.state.d.s().hideBudget;
        }
        budgetItemEntity.order = -1L;
        return budgetItemEntity;
    }

    public final long a(long j3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j3);
        int i10 = this.type;
        if (i10 == 1) {
            calendar.add(1, 1);
            return com.cxincx.jz.core.util.d.w(calendar, false).getTime();
        }
        if (i10 == 2) {
            calendar.add(5, 7);
            return com.cxincx.jz.core.util.d.s(calendar.getTime()).getTime();
        }
        calendar.add(2, 1);
        return com.cxincx.jz.core.util.d.o(calendar, false).getTime();
    }

    public final long b() {
        int i10 = this.type;
        if (i10 == 2) {
            return com.cxincx.jz.core.util.d.r(new Date()).getTime();
        }
        return i10 == 1 ? com.cxincx.jz.core.util.d.v(new Date()).getTime() : com.cxincx.jz.core.util.d.m(new Date()).getTime();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    public final int compareTo(BudgetItemEntity budgetItemEntity) {
        BudgetItemEntity budgetItemEntity2 = budgetItemEntity;
        if (this.order == 0) {
            this.order = this.id;
        }
        long j3 = this.order;
        if (budgetItemEntity2.order == 0) {
            budgetItemEntity2.order = budgetItemEntity2.id;
        }
        return Long.compare(j3, budgetItemEntity2.order);
    }

    public final double d() {
        return ((!this.isRepeat || System.currentTimeMillis() <= this.transferValidTime) ? com.cxincx.jz.core.util.d.A(this.transferAmount) : 0.0d) + this.carryOverAmount + this.amount;
    }

    public final void e() {
        if (this.isRepeat) {
            int i10 = this.type;
            if (i10 == 1) {
                Date date = new Date();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                this.startDate = com.cxincx.jz.core.util.d.w(calendar, false);
                this.endDate = com.cxincx.jz.core.util.d.v(new Date());
                return;
            }
            if (i10 == 2) {
                this.startDate = com.cxincx.jz.core.util.d.s(new Date());
                this.endDate = com.cxincx.jz.core.util.d.r(new Date());
            } else {
                this.startDate = com.cxincx.jz.core.util.d.n();
                this.endDate = com.cxincx.jz.core.util.d.k();
            }
        }
    }

    public final boolean f(Date date) {
        if (this.isRepeat) {
            return false;
        }
        return date.getTime() < this.startDate.getTime() || date.getTime() > this.endDate.getTime();
    }
}
