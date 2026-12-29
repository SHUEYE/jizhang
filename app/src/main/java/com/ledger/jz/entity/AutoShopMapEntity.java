package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AutoShopMapEntity {
    transient BoxStore __boxStore;
    public long id;
    public ToOne<ShopEntity> shop = new ToOne<>(this, AutoShopMapEntity_.shop);
    public String text;
}
