package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ImportTypeMapEntity {
    transient BoxStore __boxStore;
    public long bookId;
    public int detailType;
    public long id;
    public ToOne<ItemTypeEntity> itemType;
    public String text;

    public ImportTypeMapEntity() {
        this.itemType = new ToOne<>(this, ImportTypeMapEntity_.itemType);
    }

    public ImportTypeMapEntity(String str, long j3, int i10, ItemTypeEntity itemTypeEntity) {
        ToOne<ItemTypeEntity> toOne = new ToOne<>(this, ImportTypeMapEntity_.itemType);
        this.itemType = toOne;
        this.text = str;
        this.bookId = j3;
        this.detailType = i10;
        toOne.setTarget(itemTypeEntity);
    }
}
