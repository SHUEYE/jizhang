package com.ledger.jz.setting.backup.worker;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import com.ledger.base.service.BaseForegroundService;
import com.hjq.toast.Toaster;
import d3.b;
import da.e;
import k4.a;
import kotlin.collections.c0;
import kotlin.reflect.w;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class BackupService extends BaseForegroundService {
    public static void b(Context context, boolean z4) {
        boolean z7;
        boolean z10 = false;
        boolean zB = d.b("auto_backup", false);
        boolean zY = d.y();
        boolean z11 = true;
        if (z4) {
            if (!zB && !zY) {
                Toaster.show(com.ledger.jz.R.string.setting_backup_auto_export_none);
                return;
            }
            z7 = true;
        } else {
            if (!zB && !zY) {
                w.L("BackupService", "no open");
                return;
            }
            long jL = ((long) (d.l("backup_hour", 12) * 3600)) * 1000;
            long jO = d.o("last_backup_time", 0L);
            long jO2 = d.o("last_backup_time_web", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z12 = !zB || Math.abs(jCurrentTimeMillis - jO) < jL;
            boolean z13 = !zY || Math.abs(jCurrentTimeMillis - jO2) < jL;
            if (z12 && z13) {
                w.L("BackupService", "skip all");
                return;
            }
            if (z13) {
                w.L("BackupService", "skipWeb");
                z11 = false;
                z10 = true;
            } else if (z12) {
                w.L("BackupService", "skipLocal");
            } else {
                z10 = true;
            }
            z7 = z11;
            z11 = z10;
        }
        c(context, z4, z11, z7);
    }

    public static void c(Context context, boolean z4, boolean z7, boolean z10) {
        try {
            Intent intent = new Intent(context, (Class<?>) BackupService.class);
            intent.putExtra("init", z4);
            intent.putExtra("init2", z7);
            intent.putExtra("init3", z10);
            ContextCompat.startForegroundService(context, intent);
        } catch (Exception e2) {
            b.f(e2);
        }
    }
    public final void a(Intent intent) {
        e.b().e(new f4.b(true));
        try {
            startForeground(-5, c0.o());
        } catch (SecurityException e2) {
            w.H(e2);
        } catch (Exception e5) {
            b.f(e5);
        }
        if (intent == null) {
            stopSelf();
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("init", false);
        g.f8650a.execute(new a(this, intent.getBooleanExtra("init2", false), intent.getBooleanExtra("init3", false), booleanExtra));
    }
    public final void onDestroy() {
        e.b().e(new f4.b(false));
        super.onDestroy();
    }
}
