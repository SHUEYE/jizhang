package com.ledger.jz.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingBxActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class BxSettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingBxActivityBinding mBinding;
    public void initContentView() {
        SettingBxActivityBinding settingBxActivityBindingInflate = SettingBxActivityBinding.inflate(LayoutInflater.from(this));
        this.mBinding = settingBxActivityBindingInflate;
        setContentView(settingBxActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutBx.getSwitch().setChecked(!com.ledger.jz.core.state.d.s().bxNotInclude);
        this.mBinding.layoutBx.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(3));
        this.mBinding.layoutBxShow.getSwitch().setChecked(!com.ledger.jz.core.state.d.s().bxNotShow);
        this.mBinding.layoutBxShow.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(4));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
