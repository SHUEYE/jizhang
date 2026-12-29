package com.ledger.jz.setting.auto;

import android.os.Bundle;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.databinding.SettingAutoAccountActivityBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.entity.AccountEntity;

/* JADX INFO: loaded from: classes3.dex */
public class AutoAccountSettingActivity extends SelectDialogWrapActivity<BaseViewModel> {
    public SettingAutoAccountActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccount() {
        AccountEntity target = com.ledger.jz.core.state.d.s().defaultAccount.getTarget();
        if (target == null || target.isDelete) {
            this.mBinding.tvAccount.setText(com.ledger.jz.R.string.auto_account_default_none);
            this.mBinding.tvClear.setVisibility(8);
        } else {
            this.mBinding.tvAccount.setText(target.name);
            this.mBinding.tvClear.setVisibility(0);
        }
    }
    public void initContentView() {
        SettingAutoAccountActivityBinding settingAutoAccountActivityBindingInflate = SettingAutoAccountActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingAutoAccountActivityBindingInflate;
        setContentView(settingAutoAccountActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        updateAccount();
        this.mBinding.tvAccount.setOnClickListener(new a(this, 0));
        this.mBinding.tvClear.setOnClickListener(new a(this, 1));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
