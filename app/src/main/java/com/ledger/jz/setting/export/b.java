package com.ledger.jz.setting.export;

import android.view.View;
import com.ledger.jz.setting.export.ExportFragment.SettingDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExportFragment f2242a;

    public b(ExportFragment exportFragment) {
        this.f2242a = exportFragment;
    }
    public final void onClick(View view) {
        ExportFragment exportFragment = this.f2242a;
        exportFragment.new SettingDialog(exportFragment.getContext(), null).show();
    }
}
