package com.ledger.jz.setting;

import android.os.Bundle;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingMoreActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class SettingMoreActivity extends XxSettingActivity<BaseViewModel> {
    public SettingMoreActivityBinding mBinding;
    public void initContentView() {
        SettingMoreActivityBinding settingMoreActivityBindingInflate = SettingMoreActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingMoreActivityBindingInflate;
        setContentView(settingMoreActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.tvAppWidget.setOnClickListener(new c1(this, 0));
        this.mBinding.ckbScheme.setChecked(com.ledger.jz.core.state.d.b("open_url_scheme", false));
        this.mBinding.ckbScheme.setOnCheckedChangeListener(new com.ledger.jz.detail.selector.h(2, this));
        this.mBinding.tvSchemeDoc.setOnClickListener(new c1(this, 1));
        this.mBinding.tvShortcut.setOnClickListener(new c1(this, 2));
        this.mBinding.switchRemoveRecent.setChecked(com.ledger.jz.core.state.d.f9460p);
        this.mBinding.switchRemoveRecent.setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(20));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
