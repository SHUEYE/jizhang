package com.cxincx.jz.chart.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.ChartSummaryEntity;

/* JADX INFO: loaded from: classes3.dex */
public class ChartSummaryViewModel extends BaseViewModel {
    public ChartSummaryEntity mEntity;

    public ChartSummaryEntity getEntity() {
        return this.mEntity;
    }
    public void loadData() {
    }

    public void save() {
        this.mEntity.time = System.currentTimeMillis();
        h.n(ChartSummaryEntity.class).j(this.mEntity);
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mEntity = (ChartSummaryEntity) bundle.getParcelable("init");
    }
}
