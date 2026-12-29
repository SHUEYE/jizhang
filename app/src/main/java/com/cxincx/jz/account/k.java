package com.cxincx.jz.account;

import android.widget.CompoundButton;
import com.cxincx.jz.account.vm.AccountChartViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements CompoundButton.OnCheckedChangeListener {
    public AccountChartActivity _outer() { return this.f1164a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountChartActivity.SettingDialog f1164a;

    public k(AccountChartActivity.SettingDialog settingDialog) {
        this.f1164a = settingDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        AccountChartActivity.SettingDialog settingDialog = this.f1164a;
        ((AccountChartViewModel) this.f1164a._outer().getViewModel()).setShowDebt(z4);
        AccountChartActivity accountChartActivity = this.f1164a._outer();
        accountChartActivity.updateDebtPie((AccountChartViewModel) accountChartActivity.getViewModel());
    }
}
