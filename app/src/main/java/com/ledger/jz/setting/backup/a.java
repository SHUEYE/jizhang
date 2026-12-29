package com.ledger.jz.setting.backup;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.View;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.setting.auto.s;
import com.ledger.jz.setting.backup.vm.BackupViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import com.ledger.jz.core.util.DeviceUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BackupActivity f2103b;

    public /* synthetic */ a(BackupActivity backupActivity, int i10) {
        this.f2102a = i10;
        this.f2103b = backupActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        String str;
        int i10 = 1;
        int i11 = 0;
        BackupActivity backupActivity = this.f2103b;
        switch (this.f2102a) {
            case 0:
                com.ledger.jz.widget.dialog.d.j(backupActivity.getActivity(), com.ledger.jz.R.string.setting_backup_device_name, h4.b.A(), com.ledger.jz.R.string.setting_backup_device_name_hint, 16, new com.ledger.jz.main.home.f(11, this));
                break;
            case 1:
                com.ledger.jz.widget.dialog.d.k(backupActivity.getActivity(), com.ledger.jz.R.array.setting_backup_count, new s(3, this));
                break;
            case 2:
                BackupDialog.showDialog(backupActivity.getActivity(), false);
                break;
            case 3:
                com.ledger.jz.widget.dialog.d.k(backupActivity.getActivity(), com.ledger.jz.R.array.setting_backup_export, new s(4, this));
                break;
            case 4:
                com.ledger.jz.widget.dialog.d.v(backupActivity.getActivity(), com.ledger.jz.R.string.setting_backup_export_local_path, com.ledger.jz.R.string.backup_local_path, true);
                break;
            case 5:
                if (!((BackupViewModel) backupActivity.getViewModel()).isLoginWeb()) {
                    backupActivity.startActivity(new Intent(backupActivity.getActivity(), (Class<?>) BackupLoginActivity.class));
                } else {
                    MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.ledger.jz.widget.dialog.d.a(backupActivity.getActivity());
                    materialAlertDialogBuilderA.setTitle(com.ledger.jz.R.string.backup_logout);
                    materialAlertDialogBuilderA.setMessage((CharSequence) backupActivity.getString(com.ledger.jz.R.string.backup_logout_msg, ((BackupViewModel) backupActivity.getViewModel()).getSyncConfig().c()));
                    materialAlertDialogBuilderA.setPositiveButton(com.ledger.jz.R.string.backup_logout_btn, (DialogInterface.OnClickListener) new b(this, i11));
                    materialAlertDialogBuilderA.setNeutralButton(com.ledger.jz.R.string.backup_logout_copy, (DialogInterface.OnClickListener) new b(this, i10));
                    materialAlertDialogBuilderA.show();
                }
                break;
            case 6:
                if (!((BackupViewModel) backupActivity.getViewModel()).isLoginWeb()) {
                    Toaster.show(com.ledger.jz.R.string.backup_web_no_login);
                    backupActivity.startActivity(new Intent(backupActivity.getActivity(), (Class<?>) BackupLoginActivity.class));
                } else {
                    o1.a.w(backupActivity.getActivity(), 5, new com.ledger.jz.chart.g(16, this), null, true);
                }
                break;
            case 7:
                if (backupActivity.mBinding.switchQuickSync.c.isChecked()) {
                    backupActivity.mBinding.switchQuickSync.setChecked(false);
                } else if (!DeviceUtil.isOnline(BaseApplication.f1092a)) {
                    BaseApplication baseApplication = BaseApplication.f1092a;
                    int i12 = n2.f.base_network_not_connect;
                    try {
                        str = (String) baseApplication.getPackageManager().getApplicationLabel(baseApplication.getPackageManager().getApplicationInfo(baseApplication.getPackageName(), 0));
                    } catch (PackageManager.NameNotFoundException unused) {
                        str = "";
                    }
                    Toaster.show((CharSequence) baseApplication.getString(i12, str));
                } else {
                    com.ledger.jz.widget.dialog.d.g(backupActivity.getActivity(), com.ledger.jz.R.string.setting_backup_quick_sync_tip_title, com.ledger.jz.R.string.setting_backup_quick_sync_tip, com.ledger.jz.R.string.setting_backup_quick_sync_btn, new s(5, this));
                }
                break;
            default:
                com.ledger.jz.widget.dialog.d.k(backupActivity.getActivity(), com.ledger.jz.R.array.setting_backup_hour, new s(6, this));
                break;
        }
    }
}
