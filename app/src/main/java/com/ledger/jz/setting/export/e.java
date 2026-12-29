package com.ledger.jz.setting.export;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {
    public ExportFragment _outer() { return this.f2247b._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f2246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExportFragment.SettingDialog f2247b;

    public e(ExportFragment.SettingDialog settingDialog, String[] strArr) {
        this.f2247b = settingDialog;
        this.f2246a = strArr;
    }
    public final void onClick(View view) {
        com.ledger.jz.widget.dialog.d.k(this.f2247b._outer().getActivity(), com.ledger.jz.R.array.export_image2, new d(this));
    }
}
