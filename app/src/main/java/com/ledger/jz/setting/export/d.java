package com.ledger.jz.setting.export;

import android.content.DialogInterface;
import com.ledger.jz.setting.export.vm.ExportViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2245a;

    public d(e eVar) {
        this.f2245a = eVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        e eVar = this.f2245a;
        ExportFragment.SettingDialog settingDialog = eVar.f2247b;
        ((ExportViewModel) this.f2245a._outer().getViewModel()).setExportImage(i10);
        settingDialog.mBinding.tvExportImg.setText(eVar.f2246a[i10]);
        settingDialog.updateImageTips();
    }
}
