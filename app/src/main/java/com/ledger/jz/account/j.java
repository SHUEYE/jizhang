package com.ledger.jz.account;

import android.widget.CompoundButton;
import com.ledger.jz.account.vm.AccountChartViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements CompoundButton.OnCheckedChangeListener {
    public AccountChartActivity _outer() { return this.f1162a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountChartActivity.SettingDialog f1162a;

    public j(AccountChartActivity.SettingDialog settingDialog) {
        this.f1162a = settingDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        AccountChartActivity.SettingDialog settingDialog = this.f1162a;
        ((AccountChartViewModel) this.f1162a._outer().getViewModel()).setShowAssets(z4);
        AccountChartActivity accountChartActivity = this.f1162a._outer();
        accountChartActivity.updateAssetsPie((AccountChartViewModel) accountChartActivity.getViewModel());
    }
}
