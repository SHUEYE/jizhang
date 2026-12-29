package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ShopEntity extends com.ledger.jz.setting.base.h implements Cloneable {
    transient BoxStore __boxStore;
    public long bookId;
    public ToOne<ShopGroupEntity> group;
    public String icon;
    public long id;
    public boolean isDelete;
    public String name;
    public long order;

    public ShopEntity() {
        this.group = new ToOne<>(this, ShopEntity_.group);
        this.bookId = 1L;
        this.isDelete = false;
    }

    public ShopEntity(String str, long j3, long j4) {
        this.group = new ToOne<>(this, ShopEntity_.group);
        this.isDelete = false;
        this.name = str;
        this.bookId = j3;
        this.order = System.currentTimeMillis();
        if (j4 >= 0) {
            this.group.setTargetId(j4);
        }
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
    public final ShopEntity clone() {
        ShopEntity shopEntity = new ShopEntity();
        shopEntity.name = this.name;
        shopEntity.isDelete = this.isDelete;
        shopEntity.order = this.order;
        shopEntity.icon = this.icon;
        shopEntity.bookId = this.bookId;
        ToOne<ShopGroupEntity> toOne = this.group;
        if (toOne != null) {
            shopEntity.group.setTarget(toOne.getTarget());
        }
        return shopEntity;
    }
}
