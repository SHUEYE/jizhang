package com.ledger.jz.setting.export;

import android.content.DialogInterface;
import android.view.View;
import com.ledger.jz.setting.export.vm.ExportConfig;
import com.ledger.jz.setting.export.vm.ExportViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements View.OnClickListener {
    public ExportFragment _outer() { return this.f2250a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExportFragment.SettingDialog f2250a;

    public g(ExportFragment.SettingDialog settingDialog) {
        this.f2250a = settingDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        ExportFragment.SettingDialog settingDialog = this.f2250a;
        ExportConfig exportConfig = ((ExportViewModel) this.f2250a._outer().getViewModel()).getExportConfig();
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.ledger.jz.widget.dialog.d.a(this.f2250a._outer().getActivity());
        materialAlertDialogBuilderA.setTitle(com.ledger.jz.R.string.setting_export_element_dialog);
        materialAlertDialogBuilderA.setMultiChoiceItems(com.ledger.jz.R.array.export_config, new boolean[]{exportConfig.book, exportConfig.date, exportConfig.type, exportConfig.itemType, exportConfig.amount, exportConfig.account, exportConfig.preferential, exportConfig.refund, exportConfig.currency, exportConfig.shop, exportConfig.member, exportConfig.bx, exportConfig.include, exportConfig.budget, exportConfig.tag, exportConfig.remark, exportConfig.picture, exportConfig.link}, (DialogInterface.OnMultiChoiceClickListener) new f(this, exportConfig));
        materialAlertDialogBuilderA.setPositiveButton(com.ledger.jz.R.string.action_close, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.show();
    }
}
