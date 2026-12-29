package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ItemTypeAccountMapEntity {
    transient BoxStore __boxStore;
    public ToOne<AccountEntity> account = new ToOne<>(this, ItemTypeAccountMapEntity_.account);
    public long id;
}
