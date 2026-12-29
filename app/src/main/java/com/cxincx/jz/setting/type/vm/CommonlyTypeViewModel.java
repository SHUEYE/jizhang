package com.cxincx.jz.setting.type.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ItemTypeEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class CommonlyTypeViewModel extends BaseViewModel {
    public long mBookId;
    public int mDetailType;
    public final MutableLiveData<List<ItemTypeEntity>> mLiveData = new MutableLiveData<>();
    public boolean mEditChanged = false;

    public long getBookId() {
        return this.mBookId;
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public MutableLiveData<List<ItemTypeEntity>> getLiveData() {
        return this.mLiveData;
    }

    public boolean isEditChanged() {
        return this.mEditChanged;
    }
    public void loadData() {
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        Property<ItemTypeEntity> property = ItemTypeEntity_.commonlyOrder;
        queryBuilderL.greater(property, 0L);
        queryBuilderL.equal(ItemTypeEntity_.detailType, this.mDetailType);
        queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
        long j3 = this.mBookId;
        if (j3 > 1) {
            queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
            f.z(queryBuilderL, property2, j3, property2);
        }
        queryBuilderL.order(property, 0);
        Query queryD = queryBuilderL.build();
        List<ItemTypeEntity> listR = queryD.find();
        queryD.close();
        this.mLiveData.setValue(listR);
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mDetailType = bundle.getInt("init", 0);
        this.mBookId = bundle.getLong("init2", d.c());
    }

    public void setEditChanged(boolean z4) {
        this.mEditChanged = z4;
    }
}
