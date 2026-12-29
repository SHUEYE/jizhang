package com.ledger.jz.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingLinkActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class LinkSettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingLinkActivityBinding mBinding;
    public void initContentView() {
        SettingLinkActivityBinding settingLinkActivityBindingInflate = SettingLinkActivityBinding.inflate(LayoutInflater.from(this));
        this.mBinding = settingLinkActivityBindingInflate;
        setContentView(settingLinkActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutLink.getSwitch().setChecked(com.ledger.jz.core.state.d.g0);
        this.mBinding.layoutLink.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(17));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
