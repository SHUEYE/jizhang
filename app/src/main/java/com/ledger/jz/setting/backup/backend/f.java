// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.setting.backup.backend;

import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.setting.backup.vm.BackupFragmentViewModel;
import com.ledger.jz.about.FreeEditionActivity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.ledger.jz.core.util.f {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i4.a f6300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f6301f;
    public final /* synthetic */ Object g;

    public f(BackupFragmentViewModel backupFragmentViewModel, i4.a aVar, XXBaseActivity xXBaseActivity) {
        this.d = 1;
        this.g = backupFragmentViewModel;
        this.f6300e = aVar;
        this.f6301f = xXBaseActivity;
    }

    public f(g gVar, XXBaseActivity xXBaseActivity, i4.a aVar) {
        this.d = 0;
        this.g = gVar;
        this.f6301f = xXBaseActivity;
        this.f6300e = aVar;
    }
    public final Object d(Object[] objArr) {
        switch (this.d) {
            case 0:
                return Boolean.valueOf(h4.b.I(this.f6301f, this.f6300e.f6492f, true));
            default:
                return ((BackupFragmentViewModel) this.g).mManager.l(this.f6300e);
        }
    }
    public final void m(Object obj) {
        switch (this.d) {
            case 0:
                this.f6301f.dismissLoadingDialog();
                if (!((Boolean) obj).booleanValue()) {
                    Toaster.show(com.ledger.jz.R.string.setting_backup_import_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.setting_backup_import_success);
                    ((g) this.g).getClass();
                    com.ledger.jz.setting.backup.backend.c.q();
                }
                break;
            default:
                String str = (String) obj;
                XXBaseActivity xXBaseActivity = this.f6301f;
                xXBaseActivity.dismissLoadingDialog();
                if (str == null) {
                    Toaster.show(com.ledger.jz.R.string.setting_backup_get_failure);
                } else {
                    com.ledger.jz.account.vm.b.j(str);
                    FreeEditionActivity.show(xXBaseActivity, str);
                }
                break;
        }
    }
}
