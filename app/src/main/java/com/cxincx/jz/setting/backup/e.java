package com.cxincx.jz.setting.backup;

import android.view.View;
import com.cxincx.jz.setting.backup.vm.BackupFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BackupFragment f2109a;

    public e(BackupFragment backupFragment) {
        this.f2109a = backupFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        boolean z4 = false;
        i4.a aVar = (i4.a) obj;
        boolean zEquals = "我的密钥".equals(aVar.d);
        BackupFragment backupFragment = this.f2109a;
        if (zEquals) {
            ((BackupFragmentViewModel) backupFragment.getViewModel()).activeBySecret(backupFragment.getXxActivity(), aVar);
        } else if (h4.b.M(backupFragment.getActivity(), aVar.f6491e)) {
            com.cxincx.jz.widget.dialog.d.f(backupFragment.getActivity(), backupFragment.getString(com.cxincx.jz.R.string.setting_backup_import), backupFragment.getString((backupFragment.mAdapter.getItemCount() <= 2 || !aVar.f6493h) ? com.cxincx.jz.R.string.backup_web_import_msg : com.cxincx.jz.R.string.backup_web_import_msg2, aVar.d), backupFragment.getString(com.cxincx.jz.R.string.action_confirm), new com.cxincx.jz.setting.auto.accessibility.f(10, this, aVar, z4));
        }
    }
}
