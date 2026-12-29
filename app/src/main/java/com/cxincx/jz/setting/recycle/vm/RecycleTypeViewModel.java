package com.cxincx.jz.setting.recycle.vm;

import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountBookEntity_;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleTypeViewModel extends BaseViewModel {
    public final MutableLiveData<long[]> mData = new MutableLiveData<>();

    public static long getDeleteDetailCount() {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, true);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD;
    }

    public MutableLiveData<long[]> getData() {
        return this.mData;
    }
    public void loadData() {
        QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, true);
        queryBuilderL.notEqual(AccountEntity_.deleteState, 2L);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        QueryBuilder queryBuilderL2 = h.n(DetailEntity.class).l();
        Property<DetailEntity> property = DetailEntity_.isDelete;
        queryBuilderL2.equal(property, true);
        Query queryD2 = queryBuilderL2.build();
        long jD2 = queryD2.count();
        queryD2.close();
        QueryBuilder queryBuilderL3 = h.n(DetailEntity.class).l();
        queryBuilderL3.equal(property, true);
        queryBuilderL3.equal(DetailEntity_.detailType, 4L);
        queryBuilderL3.equal(DetailEntity_.from, 5L);
        Query queryD3 = queryBuilderL3.build();
        long jD3 = jD2 - queryD3.count();
        queryD3.close();
        QueryBuilder queryBuilderL4 = h.n(AccountBookEntity.class).l();
        queryBuilderL4.equal(AccountBookEntity_.isDelete, true);
        Query queryD4 = queryBuilderL4.build();
        long[] jArr = {jD, jD3, queryD4.count()};
        queryD4.close();
        this.mData.setValue(jArr);
    }
}
