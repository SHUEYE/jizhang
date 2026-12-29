package com.ledger.jz.setting.tag.vm;

import com.ledger.jz.setting.auto.billparser.d;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.h;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagEntity_;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.entity.TagGroupEntity_;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.recycle.j;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k0.a;
import t0.c;

/* JADX INFO: loaded from: classes3.dex */
public class TagManageViewModel extends BaseManageViewModel<TagGroupEntity, TagEntity> {
    public boolean mSingleMode;
    public int mCurrentGroupPosition = 0;
    public long mInitTypeId = -1;
    public final MutableLiveData<List<TagEntity>> mTagList = new MutableLiveData<>();
    public void copyToOtherBook(Collection<TagEntity> collection, long j3) {
        c.f(collection, j3, true);
    }

    public void deleteTag(TagEntity tagEntity) {
        tagEntity.isDelete = true;
        h.n(TagEntity.class).j(tagEntity);
    }

    public void deleteType(TagGroupEntity tagGroupEntity) {
        h.I(new j(18, tagGroupEntity));
        ((List) this.mGroupLiveData.getValue()).remove(tagGroupEntity);
    }

    public int getCurrentGroupPosition() {
        return this.mCurrentGroupPosition;
    }

    public List<TagEntity> getItemData(TagGroupEntity tagGroupEntity) {
        if (tagGroupEntity == null) {
            return new ArrayList();
        }
        List<TagEntity> listF = tagGroupEntity.f();
        Collections.sort(listF);
        return listF;
    }

    public MutableLiveData<List<TagEntity>> getTagList() {
        return this.mTagList;
    }

    public void group(long j3) {
        HashSet hashSet = (HashSet) this.mSelectSet.getValue();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TagEntity) it.next()).group.setTargetId(j3);
        }
        h.n(TagEntity.class).k(hashSet);
        selectNone();
        Toaster.show(com.ledger.jz.R.string.detail_tag_group_success);
        loadData();
    }
    public boolean hasGroup() {
        return true;
    }

    public boolean isSingleMode() {
        return this.mSingleMode;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void loadData() {
        QueryBuilder queryBuilderL = h.n(TagGroupEntity.class).l();
        queryBuilderL.equal(TagGroupEntity_.isDelete, false);
        queryBuilderL.equal(TagGroupEntity_.bookId, this.mBookId);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        Collections.sort(listR);
        if (this.mInitTypeId > 0) {
            if (a.C(listR)) {
                for (int i10 = 0; i10 < listR.size(); i10++) {
                    if (((TagGroupEntity) listR.get(i10)).id == this.mInitTypeId) {
                        this.mCurrentGroupPosition = i10;
                        break;
                    }
                }
            }
            this.mInitTypeId = -1L;
        }
        this.mGroupLiveData.setValue((List<TagGroupEntity>) listR);
        this.mChildLiveData.setValue(getAllChildModel());
        if (a.C(this.mTagList.getValue())) {
            ArrayList arrayList = new ArrayList();
            List list = (List) this.mChildLiveData.getValue();
            if (a.C(list)) {
                for (TagEntity tagEntity : this.mTagList.getValue()) {
                    if (list.contains(tagEntity)) {
                        arrayList.add((TagEntity) list.get(list.indexOf(tagEntity)));
                    }
                }
            }
            this.mTagList.setValue(arrayList);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: moveDetail(Lcom/ledger/jz/setting/base/h;Lcom/ledger/jz/setting/base/h;Z)V */
    public void moveDetail(TagEntity tagEntity, TagEntity tagEntity2, boolean z4) {
        h.I(new d(this, tagEntity, tagEntity2, z4, 3));
    }

    public void removeTag(TagEntity tagEntity) {
        List<TagEntity> value = this.mTagList.getValue();
        if (value.contains(tagEntity)) {
            value.remove(tagEntity);
            this.mTagList.setValue(value);
        }
    }
    public List<TagEntity> searchKeyword(String str) {
        long j3 = this.mBookId;
        QueryBuilder queryBuilderL = h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.isDelete, false);
        queryBuilderL.equal(TagEntity_.bookId, j3);
        queryBuilderL.order(TagEntity_.order, 0);
        if (!TextUtils.isEmpty(str)) {
            queryBuilderL.contains(TagEntity_.name, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
        }
        Query queryD = queryBuilderL.build();
        List<TagEntity> listR = queryD.find();
        if (a.C(listR)) {
            Collections.sort(listR);
        }
        queryD.close();
        return listR;
    }

    public void selectTag(TagEntity tagEntity) {
        List<TagEntity> value = this.mTagList.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (this.mSingleMode) {
            value.clear();
            value.add(tagEntity);
            this.mTagList.setValue(value);
        } else if (value.contains(tagEntity)) {
            Toaster.show(com.ledger.jz.R.string.detail_tag_already_add);
        } else {
            value.add(tagEntity);
            this.mTagList.setValue(value);
        }
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        this.mInitTypeId = bundle.getLong("init4", -1L);
    }

    public void setCurrentGroupPosition(int i10) {
        this.mCurrentGroupPosition = i10;
    }

    public void setInitTypeId(long j3) {
        this.mInitTypeId = j3;
    }

    public void setSingleMode(boolean z4) {
        this.mSingleMode = z4;
    }
    public void updateChildToDB(Collection<TagEntity> collection) {
        h.n(TagEntity.class).k(collection);
    }
}
