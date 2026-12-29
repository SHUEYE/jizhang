package com.ledger.jz.entity;

import io.objectbox.annotation.Entity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ShopGroupEntity extends com.ledger.jz.setting.base.i implements Cloneable {
    public long bookId;
    public long id;
    public boolean isDelete = false;
    public String name;
    public long order;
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

    public final Object clone() {
        ShopGroupEntity shopGroupEntity = new ShopGroupEntity();
        shopGroupEntity.name = this.name;
        shopGroupEntity.isDelete = this.isDelete;
        shopGroupEntity.order = this.order;
        shopGroupEntity.bookId = this.bookId;
        return shopGroupEntity;
    }
    public final void d() {
        this.isDelete = true;
    }
    public final void e(long j3) {
        this.order = j3;
    }
    public final List f() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.isDelete, false);
        queryBuilderL.equal(ShopEntity_.bookId, this.bookId);
        queryBuilderL.equal(ShopEntity_.groupId, this.id);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        return listR;
    }
}
