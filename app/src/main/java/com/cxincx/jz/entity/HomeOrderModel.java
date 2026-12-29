package com.cxincx.jz.entity;

import androidx.annotation.Keep;
import com.cxincx.base.activity.BaseApplication;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class HomeOrderModel implements Comparable<HomeOrderModel> {
    public int order;
    public int type;

    public HomeOrderModel() {
    }

    public HomeOrderModel(int i10, int i11) {
        this.type = i10;
        this.order = i11;
    }

    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    public int compareTo(HomeOrderModel homeOrderModel) {
        return this.order - homeOrderModel.order;
    }

    public String getName() {
        return BaseApplication.f1092a.getResources().getStringArray(com.cxincx.jz.R.array.setting_home_order)[this.type];
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int i10) {
        this.order = i10;
    }
}
