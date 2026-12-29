package com.cxincx.jz.setting.backup;

import android.content.DialogInterface;
import com.cxincx.jz.setting.backup.vm.BackupViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f2105b;

    public /* synthetic */ b(a aVar, int i10) {
        this.f2104a = i10;
        this.f2105b = aVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2104a) {
            case 0:
                BackupActivity backupActivity = this.f2105b.f2103b;
                ((BackupViewModel) backupActivity.getViewModel()).logoutWeb();
                backupActivity.mBinding.switchWebAuto.setChecked(false);
                backupActivity.mBinding.switchQuickSync.setChecked(false);
                backupActivity.updateAccount(false);
                break;
            default:
                com.cxincx.jz.account.vm.b.i(((BackupViewModel) this.f2105b.f2103b.getViewModel()).getSyncConfig().c());
                break;
        }
    }
}
