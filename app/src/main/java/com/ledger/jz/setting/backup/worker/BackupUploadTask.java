package com.ledger.jz.setting.backup.worker;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.entity.j0;
import com.hjq.toast.Toaster;
/** Backup-only extraction of a formerly merged purchase/backup callback. */
public final class BackupUploadTask extends com.ledger.jz.core.util.f {
    private final com.ledger.jz.setting.backup.backend.j manager;
    private final XXBaseActivity activity;
    public BackupUploadTask(int ignoredLegacyMode, Object manager, Object activity) {
        this.manager=(com.ledger.jz.setting.backup.backend.j)manager;this.activity=(XXBaseActivity)activity;
    }
    @Override public Object d(Object[] values) { return Boolean.valueOf(manager.h(null,true)!=null); }
    @Override public void m(Object result) {
        activity.dismissLoadingDialog();
        da.e.b().e(new k4.b());
        if(Boolean.TRUE.equals(result)) {
            Toaster.show(com.ledger.jz.R.string.setting_backup_web_export_success_web);
            da.e.b().e(new j0(24));
        }
    }
    public void n(int done,int total) { activity.updateLoadingDialog(BaseApplication.f1092a.getString(com.ledger.jz.R.string.setting_backup_export_image,done,total)); }
    public void o(String message) { activity.updateLoadingDialog(message); }
}
