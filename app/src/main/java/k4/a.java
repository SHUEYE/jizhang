package k4;

import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.setting.backup.worker.BackupService;
import com.cxincx.jz.setting.recycle.j;
import com.hjq.toast.Toaster;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.cxincx.jz.setting.backup.backend.c;
import kotlin.reflect.w;
import com.cxincx.jz.core.util.i;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7179b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ BackupService d;

    public a(BackupService backupService, boolean z4, boolean z7, boolean z10) {
        this.d = backupService;
        this.f7178a = z4;
        this.f7179b = z7;
        this.c = z10;
    }
    public final void run() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strE = null;
            if (this.f7178a) {
                w.t("BackupService", "start local backup");
                strE = com.cxincx.jz.setting.backup.backend.c.k(null).e(null);
                if (strE != null) {
                    j7.c.a("local success");
                    com.cxincx.jz.core.state.d.A(Long.valueOf(jCurrentTimeMillis), "last_backup_time");
                }
            }
            if (this.f7179b) {
                android.net.ConnectivityManager cm = (android.net.ConnectivityManager) BaseApplication.f1092a.getSystemService(android.content.Context.CONNECTIVITY_SERVICE);
                android.net.NetworkInfo ni = cm != null ? cm.getActiveNetworkInfo() : null;
                boolean isWifi = ni != null && ni.isConnected() && ni.getType() == android.net.ConnectivityManager.TYPE_WIFI;
                if (!com.cxincx.jz.core.state.d.b("auto_backup_web_wifi", false) || isWifi) {
                    w.t("BackupService", "start web backup");
                    if (com.cxincx.jz.setting.backup.backend.c.k(BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("type", "webdav")).e(strE) != null) {
                        j7.c.a("web success");
                        com.cxincx.jz.core.state.d.A(Long.valueOf(jCurrentTimeMillis), "last_backup_time_web");
                    }
                } else {
                    w.K("no wifi");
                }
            }
            if (this.c) {
                Toaster.show(com.cxincx.jz.R.string.setting_backup_web_export_success);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        i.t(new j(24, this));
    }
}
