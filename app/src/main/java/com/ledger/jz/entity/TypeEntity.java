package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Property;
import io.objectbox.annotation.Entity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class TypeEntity extends com.ledger.jz.setting.base.i implements Cloneable {
    transient BoxStore __boxStore;
    public long bookId;
    public int detailType;
    public String icon;
    public long id;
    public boolean isDelete;

    @Deprecated
    public ToMany<ItemTypeEntity> items;
    public String name;
    public long order;
    public int tint;

    public enum ICON {
        Food,
        Car,
        Home,
        Investment,
        Medical,
        Money,
        Play,
        Shopping,
        Speeding,
        Baby,
        Store,
        Borrow,
        Income,
        Transfer,
        School
    }

    public TypeEntity() {
        this.items = new ToMany<>(this, TypeEntity_.items);
        this.detailType = 0;
        this.isDelete = false;
        this.order = 0L;
    }

    public TypeEntity(long j3, String str, ICON icon, int i10) {
        this.items = new ToMany<>(this, TypeEntity_.items);
        this.detailType = 0;
        this.isDelete = false;
        this.order = 0L;
        this.name = str;
        this.icon = icon.toString();
        this.detailType = i10;
        this.bookId = j3;
    }

    public TypeEntity(long j3, String str, String str2, int i10) {
        this.items = new ToMany<>(this, TypeEntity_.items);
        this.isDelete = false;
        this.order = 0L;
        this.name = str;
        this.icon = str2;
        this.detailType = i10;
        this.bookId = j3;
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
    public final List f() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(ItemTypeEntity.class).l();
        queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
        queryBuilderL.equal(ItemTypeEntity_.typeId, this.id);
        long j3 = this.bookId;
        if (j3 > 1) {
            queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        return listR;
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final TypeEntity clone() {
        TypeEntity typeEntity = new TypeEntity();
        typeEntity.name = this.name;
        typeEntity.isDelete = this.isDelete;
        typeEntity.order = this.order;
        typeEntity.icon = this.icon;
        typeEntity.bookId = this.bookId;
        typeEntity.tint = this.tint;
        typeEntity.detailType = this.detailType;
        return typeEntity;
    }
}
