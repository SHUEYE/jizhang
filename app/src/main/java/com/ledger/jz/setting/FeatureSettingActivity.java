package com.ledger.jz.setting;

import android.os.Bundle;
import androidx.appcompat.widget.SwitchCompat;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingFeatureActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class FeatureSettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingFeatureActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyVip(SwitchCompat switchCompat, boolean z4, Runnable runnable) {
        if (z4) {
            runnable.run();
        } else {
            o1.a.w(this, 27, runnable, new com.ledger.jz.chart.g(6, switchCompat), true);
        }
    }
    public void initContentView() {
        SettingFeatureActivityBinding settingFeatureActivityBindingInflate = SettingFeatureActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingFeatureActivityBindingInflate;
        setContentView(settingFeatureActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.switchMember.getSwitch().setChecked(!com.ledger.jz.core.state.d.K);
        this.mBinding.switchMember.getSwitch().setOnCheckedChangeListener(new i0(this, 0));
        this.mBinding.switchShop.getSwitch().setChecked(!com.ledger.jz.core.state.d.L);
        this.mBinding.switchShop.getSwitch().setOnCheckedChangeListener(new i0(this, 1));
        this.mBinding.switchTag.getSwitch().setChecked(!com.ledger.jz.core.state.d.M);
        this.mBinding.switchTag.getSwitch().setOnCheckedChangeListener(new i0(this, 2));
        this.mBinding.switchBudget.setChecked(!com.ledger.jz.core.state.d.v());
        this.mBinding.switchBudget.setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(12));
        this.mBinding.switchBook.setChecked(!com.ledger.jz.core.state.d.I);
        this.mBinding.switchBook.setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(13));
        this.mBinding.switchCurrency.getSwitch().setChecked(!com.ledger.jz.core.state.d.O);
        this.mBinding.switchCurrency.getSwitch().setOnCheckedChangeListener(new i0(this, 3));
        this.mBinding.switchPreferential.getSwitch().setChecked(!com.ledger.jz.core.state.d.P);
        this.mBinding.switchPreferential.getSwitch().setOnCheckedChangeListener(new i0(this, 4));
        this.mBinding.switchIncomeBig.setChecked(com.ledger.jz.core.state.d.Q);
        this.mBinding.switchIncomeBig.setOnCheckedChangeListener(new i0(this, 5));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
