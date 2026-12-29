package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ItemTypeShopMapEntity {
    transient BoxStore __boxStore;
    public long id;
    public ToOne<ShopEntity> shop = new ToOne<>(this, ItemTypeShopMapEntity_.shop);
}
