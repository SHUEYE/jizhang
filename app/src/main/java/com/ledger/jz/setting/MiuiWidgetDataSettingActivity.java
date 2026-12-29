package com.ledger.jz.setting;

import com.ledger.base.activity.BaseViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class MiuiWidgetDataSettingActivity extends AppWidgetDataSettingActivity {
    public void initView(BaseViewModel baseViewModel) {
        super.initView(baseViewModel);
        this.mBinding.layoutPreview.setVisibility(8);
        this.mBinding.layoutNormal.setVisibility(8);
        this.mBinding.tvType3.setVisibility(8);
    }
}
