package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class BudgetGroupEntity {
    public long bookId;
    public long id;
    public boolean isDelete = false;
    public String name;
    public long order;
}
