package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AutoAccountMapEntity {
    transient BoxStore __boxStore;
    public ToOne<AccountEntity> account;
    public long id;
    public String text;

    public AutoAccountMapEntity() {
        this.account = new ToOne<>(this, AutoAccountMapEntity_.account);
    }

    public AutoAccountMapEntity(String str, AccountEntity accountEntity) {
        ToOne<AccountEntity> toOne = new ToOne<>(this, AutoAccountMapEntity_.account);
        this.account = toOne;
        this.text = str;
        toOne.setTarget(accountEntity);
    }
}
