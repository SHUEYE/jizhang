package com.cxincx.jz.setting;

import android.os.Bundle;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingNotifyActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public class SettingNotifyActivity extends XxSettingActivity<BaseViewModel> {
    public SettingNotifyActivityBinding mBinding;
    public void initContentView() {
        SettingNotifyActivityBinding settingNotifyActivityBindingInflate = SettingNotifyActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingNotifyActivityBindingInflate;
        setContentView(settingNotifyActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutNotify.setOnClickListener(new com.cxincx.jz.book.a(16, this));
        String[] stringArray = getResources().getStringArray(com.cxincx.jz.R.array.setting_notify_create_time);
        int i10 = 1;
        this.mBinding.switchNotifyCredit.setChecked(AppConfigEntity.a("notify_credit", true));
        this.mBinding.switchNotifyCredit.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(21));
        this.mBinding.switchNotifyCredit.setSubTitle(getString(com.cxincx.jz.R.string.setting_notify_create_sub_title, stringArray[AppConfigEntity.b("notify_credit_time", 6)]));
        this.mBinding.switchNotifyCredit.setOnClickListener(new d1(this, stringArray, 0));
        this.mBinding.switchNotifyBorrow.setChecked(AppConfigEntity.a("notify_borrow", true));
        this.mBinding.switchNotifyBorrow.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(22));
        this.mBinding.switchNotifyBorrow.setSubTitle(getString(com.cxincx.jz.R.string.setting_notify_create_sub_title, stringArray[AppConfigEntity.b("notify_borrow_time", 6)]));
        this.mBinding.switchNotifyBorrow.setOnClickListener(new d1(this, stringArray, i10));
        this.mBinding.layoutNotifyCreate.getSwitch().setChecked(!o1.a.f7875i ? false : AppConfigEntity.a("notify_create", false));
        this.mBinding.layoutNotifyCreate.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.main.budget.g(this, stringArray, i10));
        this.mBinding.layoutNotifyCreate.setSubTitle(getString(com.cxincx.jz.R.string.setting_notify_create_sub_title, stringArray[AppConfigEntity.b("notify_create_time", 20)]));
        this.mBinding.layoutNotifyCreate.setOnClickListener(new d1(this, stringArray, 2));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
