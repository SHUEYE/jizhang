package com.ledger.jz.account;

import android.widget.CompoundButton;
import com.ledger.jz.base.XxSettingActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ XxSettingActivity f1141b;

    public /* synthetic */ c(XxSettingActivity xxSettingActivity, int i10) {
        this.f1140a = i10;
        this.f1141b = xxSettingActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.AccountBalanceNotifyActivity.h(com.ledger.jz.account.AccountBalanceNotifyActivity):com.ledger.jz.databinding.AccountBalanceNotifyActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.CreditManageFeeActivity.h(com.ledger.jz.account.CreditManageFeeActivity):com.ledger.jz.databinding.CreditManageFeeActivityBinding */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1140a) {
            case 0:
                ((AccountBalanceNotifyActivity) this.f1141b).mBinding.layoutSetting.setVisibility(z4 ? 0 : 8);
                break;
            case 1:
                ((AccountEditActivity) this.f1141b).mBinding.switchHide.setEnabled(!z4);
                break;
            case 2:
                ((AccountExpireNotifyActivity) this.f1141b).updateView();
                break;
            default:
                ((CreditManageFeeActivity) this.f1141b).mBinding.layoutSetting.setVisibility(z4 ? 0 : 8);
                break;
        }
    }
}
