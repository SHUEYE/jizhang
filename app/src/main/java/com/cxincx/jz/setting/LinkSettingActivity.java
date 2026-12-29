package com.cxincx.jz.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingLinkActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class LinkSettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingLinkActivityBinding mBinding;
    public void initContentView() {
        SettingLinkActivityBinding settingLinkActivityBindingInflate = SettingLinkActivityBinding.inflate(LayoutInflater.from(this));
        this.mBinding = settingLinkActivityBindingInflate;
        setContentView(settingLinkActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutLink.getSwitch().setChecked(com.cxincx.jz.core.state.d.g0);
        this.mBinding.layoutLink.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(17));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
