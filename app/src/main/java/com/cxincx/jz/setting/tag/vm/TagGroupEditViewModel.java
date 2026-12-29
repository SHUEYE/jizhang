package com.cxincx.jz.setting.tag.vm;

import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.m;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.TagGroupEntity;
import com.cxincx.jz.entity.TagGroupEntity_;
import com.cxincx.jz.setting.base.BaseEditViewModel;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class TagGroupEditViewModel extends BaseEditViewModel<TagGroupEntity> {
    /* JADX DEBUG: Method merged with bridge method: createNewEntity(JJLjava/lang/String;)Lcom/cxincx/jz/setting/base/h; */
    public TagGroupEntity createNewEntity(long j3, long j4, String str) {
        TagGroupEntity tagGroupEntity = new TagGroupEntity();
        tagGroupEntity.bookId = j3;
        tagGroupEntity.name = str;
        return tagGroupEntity;
    }

    /* JADX DEBUG: Method merged with bridge method: loadEntity(J)Lcom/cxincx/jz/setting/base/h; */
    public TagGroupEntity loadEntity(long j3) {
        return (TagGroupEntity) h.n(TagGroupEntity.class).d(j3);
    }

    public void save(String str) {
        if (this.mNewCreate) {
            this.mEntity = m.e(this.mBookId, str);
        } else {
            ((TagGroupEntity) this.mEntity).name = str;
            h.n(TagGroupEntity.class).j((TagGroupEntity) this.mEntity);
        }
    }

    public String verify(String str) {
        QueryBuilder queryBuilderL = h.n(TagGroupEntity.class).l();
        queryBuilderL.equal(TagGroupEntity_.isDelete, false);
        queryBuilderL.equal(TagGroupEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(TagGroupEntity_.bookId, this.mBookId);
        if (!this.mNewCreate) {
            queryBuilderL.notEqual(TagGroupEntity_.id, ((TagGroupEntity) this.mEntity).id);
        }
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD == 0) {
            return null;
        }
        return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.detail_tag_group_add_error_name);
    }
}
