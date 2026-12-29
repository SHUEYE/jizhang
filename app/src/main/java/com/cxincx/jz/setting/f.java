package com.cxincx.jz.setting;

import com.cxincx.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ AppWidgetDataSettingActivity d;

    public f(AppWidgetDataSettingActivity appWidgetDataSettingActivity) {
        this.d = appWidgetDataSettingActivity;
    }
    public final Object d(Object[] objArr) {
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.d;
        ConfigEntity.DataConfig dataConfig = appWidgetDataSettingActivity.mDataConfig;
        double dO = com.cxincx.jz.core.db.q.o(dataConfig.f1789a1, dataConfig.getBook());
        ConfigEntity.DataConfig dataConfig2 = appWidgetDataSettingActivity.mDataConfig;
        double dO2 = com.cxincx.jz.core.db.q.o(dataConfig2.f1790a2, dataConfig2.getBook());
        ConfigEntity.DataConfig dataConfig3 = appWidgetDataSettingActivity.mDataConfig;
        return new double[]{dO, dO2, com.cxincx.jz.core.db.q.o(dataConfig3.a3, dataConfig3.getBook())};
    }
    public final void m(Object obj) {
        double[] dArr = (double[]) obj;
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.d;
        appWidgetDataSettingActivity.mBinding.tvLeftValue.setText(com.cxincx.jz.utils.b.g(dArr[0]));
        appWidgetDataSettingActivity.mBinding.tvCenterValue.setText(com.cxincx.jz.utils.b.g(dArr[1]));
        appWidgetDataSettingActivity.mBinding.tvRightValue.setText(com.cxincx.jz.utils.b.g(dArr[2]));
    }
}
