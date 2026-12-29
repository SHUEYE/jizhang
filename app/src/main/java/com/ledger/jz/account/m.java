package com.ledger.jz.account;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f1168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountChartActivity.SettingDialog f1169b;

    public m(AccountChartActivity.SettingDialog settingDialog, String[] strArr) {
        this.f1169b = settingDialog;
        this.f1168a = strArr;
    }
    public final void onClick(View view) {
        com.ledger.jz.widget.dialog.d.q(view, this.f1168a, 5, new l(this));
    }
}
