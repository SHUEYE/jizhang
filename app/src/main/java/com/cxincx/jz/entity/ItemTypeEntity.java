package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ItemTypeEntity extends com.cxincx.jz.setting.base.h implements Cloneable {
    transient BoxStore __boxStore;
    public long bookId;
    public long commonlyOrder;
    public int detailType;
    public String icon;
    public long id;
    public boolean isDelete;
    public String name;
    public long order;
    public int tint;
    public ToOne<TypeEntity> type;
    public long useCount;

    public ItemTypeEntity() {
        this.type = new ToOne<>(this, ItemTypeEntity_.type);
        this.detailType = 0;
        this.isDelete = false;
        this.order = 0L;
        this.commonlyOrder = 0L;
    }

    public ItemTypeEntity(long j3, String str, int i10) {
        this.type = new ToOne<>(this, ItemTypeEntity_.type);
        this.isDelete = false;
        this.order = 0L;
        this.commonlyOrder = 0L;
        this.name = str;
        this.detailType = i10;
        this.bookId = j3;
        this.icon = str;
    }

    public ItemTypeEntity(long j3, String str, int i10, long j4) {
        this.type = new ToOne<>(this, ItemTypeEntity_.type);
        this.isDelete = false;
        this.order = 0L;
        this.commonlyOrder = 0L;
        this.name = str;
        this.useCount = j4;
        this.detailType = i10;
        this.bookId = j3;
        this.icon = str;
    }

    public ItemTypeEntity(long j3, String str, int i10, String str2) {
        this.type = new ToOne<>(this, ItemTypeEntity_.type);
        this.isDelete = false;
        this.order = 0L;
        this.commonlyOrder = 0L;
        this.name = str;
        this.detailType = i10;
        this.bookId = j3;
        this.icon = str2;
    }

    public ItemTypeEntity(String str) {
        this.type = new ToOne<>(this, ItemTypeEntity_.type);
        this.detailType = 0;
        this.isDelete = false;
        this.order = 0L;
        this.commonlyOrder = 0L;
        this.name = str;
        this.icon = str;
    }
    public final long a() {
        return this.id;
    }
    public final String b() {
        return this.name;
    }
    public final long c() {
        if (this.order == 0) {
            this.order = this.id;
        }
        return this.order;
    }
    public final void d() {
        this.isDelete = true;
    }
    public final void e(long j3) {
        this.order = j3;
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ItemTypeEntity clone() {
        ItemTypeEntity itemTypeEntity = new ItemTypeEntity();
        itemTypeEntity.name = this.name;
        itemTypeEntity.isDelete = this.isDelete;
        itemTypeEntity.order = this.order;
        itemTypeEntity.icon = this.icon;
        itemTypeEntity.bookId = this.bookId;
        itemTypeEntity.tint = this.tint;
        itemTypeEntity.detailType = this.detailType;
        itemTypeEntity.useCount = this.useCount;
        itemTypeEntity.commonlyOrder = this.commonlyOrder;
        ToOne<TypeEntity> toOne = this.type;
        if (toOne != null) {
            itemTypeEntity.type.setTarget(toOne.getTarget());
        }
        return itemTypeEntity;
    }

    public final boolean g() {
        if (this.detailType == 3) {
            return "还款".equals(this.name) || "收款".equals(this.name);
        }
        return false;
    }
}
