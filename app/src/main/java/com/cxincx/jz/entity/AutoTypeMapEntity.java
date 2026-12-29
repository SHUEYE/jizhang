package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AutoTypeMapEntity {
    transient BoxStore __boxStore;
    public long id;
    public ToOne<ItemTypeEntity> itemType;
    public String text;

    public AutoTypeMapEntity() {
        this.itemType = new ToOne<>(this, AutoTypeMapEntity_.itemType);
    }

    public AutoTypeMapEntity(String str, ItemTypeEntity itemTypeEntity) {
        ToOne<ItemTypeEntity> toOne = new ToOne<>(this, AutoTypeMapEntity_.itemType);
        this.itemType = toOne;
        this.text = str;
        toOne.setTarget(itemTypeEntity);
    }
}
