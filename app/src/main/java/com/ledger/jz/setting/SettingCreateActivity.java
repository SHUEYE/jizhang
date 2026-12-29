package com.ledger.jz.setting;

import android.os.Bundle;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingBillActivityBinding;
import com.ledger.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public class SettingCreateActivity extends XxSettingActivity<BaseViewModel> {
    public SettingBillActivityBinding mBinding;
    public void initContentView() {
        SettingBillActivityBinding settingBillActivityBindingInflate = SettingBillActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingBillActivityBindingInflate;
        setContentView(settingBillActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        if (com.ledger.jz.core.state.d.R == -1) {
            this.mBinding.layoutLongClick.setText(getString(com.ledger.jz.R.string.no_set));
        } else {
            this.mBinding.layoutLongClick.setText(getResources().getStringArray(com.ledger.jz.R.array.setting_long_click)[com.ledger.jz.core.state.d.R]);
        }
        this.mBinding.layoutLongClick.setOnClickListener(new w0(this, 0));
        this.mBinding.layoutFabPosition.setText(getResources().getStringArray(com.ledger.jz.R.array.fab_position)[com.ledger.jz.core.state.d.f9443b]);
        this.mBinding.layoutFabPosition.setOnClickListener(new w0(this, 1));
        this.mBinding.tvDetailCreate.setOnClickListener(new w0(this, 2));
        this.mBinding.layoutBx.setOnClickListener(new w0(this, 3));
        this.mBinding.layoutLink.setOnClickListener(new w0(this, 4));
        this.mBinding.tvCurrency.setOnClickListener(new w0(this, 5));
        this.mBinding.tvCurrency.setVisibility(com.ledger.jz.core.state.d.O ? 8 : 0);
        this.mBinding.layoutRemark.getSwitch().setChecked(AppConfigEntity.a("voice_remark", true));
        this.mBinding.layoutRemark.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(18));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
