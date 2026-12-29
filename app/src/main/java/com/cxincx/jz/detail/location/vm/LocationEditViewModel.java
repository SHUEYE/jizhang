package com.cxincx.jz.detail.location.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.LocationEntity;
import com.cxincx.jz.entity.LocationEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LocationEditViewModel extends BaseViewModel {
    public LocationEntity mEditEntity;

    public LocationEntity getEditEntity() {
        return this.mEditEntity;
    }
    public void loadData() {
    }

    public void save(String str, String str2, boolean z4) {
        if (!z4) {
            LocationEntity locationEntity = this.mEditEntity;
            locationEntity.address = str;
            locationEntity.addressDetail = str2;
            h.n(LocationEntity.class).j(this.mEditEntity);
            return;
        }
        QueryBuilder queryBuilderL = h.n(LocationEntity.class).l();
        queryBuilderL.equal(LocationEntity_.latitude, this.mEditEntity.latitude, 1.0E-5d);
        queryBuilderL.equal(LocationEntity_.longitude, this.mEditEntity.longitude, 1.0E-5d);
        Query queryD = queryBuilderL.build();
        List<LocationEntity> listR = queryD.find();
        queryD.close();
        for (LocationEntity locationEntity2 : listR) {
            locationEntity2.address = str;
            locationEntity2.addressDetail = str2;
        }
        h.n(LocationEntity.class).k(listR);
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        if (j3 > 0) {
            this.mEditEntity = (LocationEntity) h.n(LocationEntity.class).d(j3);
        }
    }
}
