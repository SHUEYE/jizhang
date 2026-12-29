package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class TagGroupEntity extends com.ledger.jz.setting.base.i implements Cloneable {
    transient BoxStore __boxStore;
    public long bookId;
    public long id;
    public String name;
    public long order;

    @Deprecated
    public ToMany<TagEntity> tags = new ToMany<>(this, TagGroupEntity_.tags);
    public boolean isDelete = false;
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
        TagGroupEntity tagGroupEntity = new TagGroupEntity();
        tagGroupEntity.name = this.name;
        tagGroupEntity.isDelete = this.isDelete;
        tagGroupEntity.order = this.order;
        tagGroupEntity.bookId = this.bookId;
        return tagGroupEntity;
    }
    public final void d() {
        this.isDelete = true;
    }
    public final void e(long j3) {
        this.order = j3;
    }
    public final List f() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.isDelete, false);
        queryBuilderL.equal(TagEntity_.bookId, this.bookId);
        queryBuilderL.equal(TagEntity_.groupId, this.id);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        return listR;
    }
}
