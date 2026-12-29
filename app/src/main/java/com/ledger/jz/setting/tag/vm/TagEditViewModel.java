package com.ledger.jz.setting.tag.vm;

import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagEntity_;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.entity.TagGroupEntity_;
import com.ledger.jz.setting.base.BaseEditViewModel;
import com.ledger.jz.setting.recycle.j;
import da.e;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Collections;
import java.util.List;
import k3.f;
import s5.a;

/* JADX INFO: loaded from: classes3.dex */
public class TagEditViewModel extends BaseEditViewModel<TagEntity> {
    public boolean canUseFree() {
        QueryBuilder queryBuilderL = h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.bookId, this.mBookId);
        queryBuilderL.equal(TagEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() < ((long) a.q(3, -3));
        queryD.close();
        return z4;
    }

    /* JADX DEBUG: Method merged with bridge method: createNewEntity(JJLjava/lang/String;)Lcom/ledger/jz/setting/base/h; */
    public TagEntity createNewEntity(long j3, long j4, String str) {
        TagGroupEntity tagGroupEntityR = j4 > 0 ? (TagGroupEntity) h.n(TagGroupEntity.class).d(j4) : null;
        if (tagGroupEntityR == null) {
            tagGroupEntityR = q.r(j3);
        }
        TagEntity tagEntity = new TagEntity();
        tagEntity.color = 1;
        tagEntity.bookId = j3;
        tagEntity.name = str;
        tagEntity.group.setTarget(tagGroupEntityR);
        return tagEntity;
    }

    public List<TagGroupEntity> getAllGroup() {
        QueryBuilder queryBuilderL = h.n(TagGroupEntity.class).l();
        queryBuilderL.equal(TagGroupEntity_.bookId, this.mBookId);
        queryBuilderL.equal(TagGroupEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        List<TagGroupEntity> listR = queryD.find();
        queryD.close();
        Collections.sort(listR);
        return listR;
    }

    /* JADX DEBUG: Method merged with bridge method: loadEntity(J)Lcom/ledger/jz/setting/base/h; */
    public TagEntity loadEntity(long j3) {
        return (TagEntity) h.n(TagEntity.class).d(j3);
    }

    public void save(String str) {
        if (this.mNewCreate) {
            TagEntity tagEntity = (TagEntity) this.mEntity;
            this.mEntity = m.d(this.mBookId, str, tagEntity.color, tagEntity.group.getTarget().id);
        } else {
            ((TagEntity) this.mEntity).name = str;
            h.n(TagEntity.class).j((TagEntity) this.mEntity);
            h.I(new j(17, this));
            e.b().e(new f(1));
        }
        e eVarB = e.b();
        long j3 = ((TagEntity) this.mEntity).id;
        f5.a _ev = new f5.a();
        _ev.c = this.mFrom;
        _ev.f2119b = this.mNewCreate;
        _ev.f2118a = j3;
        eVarB.e(_ev);
    }

    public String verify(String str) {
        QueryBuilder queryBuilderL = h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.isDelete, false);
        queryBuilderL.equal(TagEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(TagEntity_.bookId, this.mBookId);
        if (!this.mNewCreate) {
            queryBuilderL.notEqual(TagEntity_.id, ((TagEntity) this.mEntity).id);
        }
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD == 0) {
            return null;
        }
        return BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_tag_add_error_name);
    }
}
