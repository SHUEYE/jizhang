package com.ledger.jz.setting;

import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.ledger.jz.core.db.a {
    public final /* synthetic */ AppWidgetDataSettingActivity d;

    public f(AppWidgetDataSettingActivity appWidgetDataSettingActivity) {
        this.d = appWidgetDataSettingActivity;
    }
    public final Object d(Object[] objArr) {
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.d;
        ConfigEntity.DataConfig dataConfig = appWidgetDataSettingActivity.mDataConfig;
        double dO = com.ledger.jz.core.db.q.o(dataConfig.f1789a1, dataConfig.getBook());
        ConfigEntity.DataConfig dataConfig2 = appWidgetDataSettingActivity.mDataConfig;
        double dO2 = com.ledger.jz.core.db.q.o(dataConfig2.f1790a2, dataConfig2.getBook());
        ConfigEntity.DataConfig dataConfig3 = appWidgetDataSettingActivity.mDataConfig;
        return new double[]{dO, dO2, com.ledger.jz.core.db.q.o(dataConfig3.a3, dataConfig3.getBook())};
    }
    public final void m(Object obj) {
        double[] dArr = (double[]) obj;
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.d;
        appWidgetDataSettingActivity.mBinding.tvLeftValue.setText(com.ledger.jz.utils.b.g(dArr[0]));
        appWidgetDataSettingActivity.mBinding.tvCenterValue.setText(com.ledger.jz.utils.b.g(dArr[1]));
        appWidgetDataSettingActivity.mBinding.tvRightValue.setText(com.ledger.jz.utils.b.g(dArr[2]));
    }
}
