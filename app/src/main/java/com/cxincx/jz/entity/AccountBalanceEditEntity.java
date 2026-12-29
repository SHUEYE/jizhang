package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AccountBalanceEditEntity {
    public long id;
    public boolean isCheck;

    public AccountBalanceEditEntity() {
    }

    public AccountBalanceEditEntity(long j3, boolean z4) {
        this.id = j3;
        this.isCheck = z4;
    }
}
