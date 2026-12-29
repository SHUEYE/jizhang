package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class BudgetEntity implements Comparable<BudgetEntity> {
    public static final int ITEM_TYPE = 2;
    public static final int SUM = 0;
    public static final int TYPE = 1;
    transient BoxStore __boxStore;
    public long bookId;
    public ToOne<ItemTypeEntity> classItemType;
    public ToOne<TypeEntity> classType;
    public String date;
    public long id;
    public double limit;
    public long order;
    public double speeding;
    public int type;

    public BudgetEntity() {
        this.classItemType = new ToOne<>(this, BudgetEntity_.classItemType);
        this.classType = new ToOne<>(this, BudgetEntity_.classType);
        this.type = 0;
        this.order = 0L;
    }

    public BudgetEntity(long j3, double d) {
        this.classItemType = new ToOne<>(this, BudgetEntity_.classItemType);
        this.classType = new ToOne<>(this, BudgetEntity_.classType);
        this.type = 0;
        this.order = 0L;
        this.limit = d;
        this.date = new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(com.ledger.jz.core.util.d.n());
        this.bookId = j3;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    public final int compareTo(BudgetEntity budgetEntity) {
        BudgetEntity budgetEntity2 = budgetEntity;
        if (budgetEntity2.order == 0) {
            budgetEntity2.order = budgetEntity2.id;
        }
        long j3 = budgetEntity2.order;
        if (this.order == 0) {
            this.order = this.id;
        }
        return Long.compare(j3, this.order);
    }
}
