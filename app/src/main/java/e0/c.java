package e0;

import a0.d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements c0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6207a;
    public final String a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f6207a) {
            d dVar = a0.c.f2a;
            Context applicationContext = context.getApplicationContext();
            dVar.getClass();
            boolean z4 = false;
            try {
                PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo("com.heytap.openid", 0);
                if (Build.VERSION.SDK_INT < 28 ? !(packageInfo == null || packageInfo.versionCode < 1) : !(packageInfo == null || packageInfo.getLongVersionCode() < 1)) {
                    z4 = true;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
            c0.b.d = z4;
            c0.b.c = true;
            this.f6207a = true;
        }
        boolean z7 = c0.b.c;
        if (!z7) {
            throw new RuntimeException("SDK Need Init First!");
        }
        if (!c0.b.d) {
            return null;
        }
        if (!z7) {
            throw new RuntimeException("SDK Need Init First!");
        }
        d dVar2 = a0.c.f2a;
        Context applicationContext2 = context.getApplicationContext();
        synchronized (dVar2) {
            try {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("Cannot run on MainThread");
                }
                if (dVar2.f3a != null) {
                    try {
                        return dVar2.b(applicationContext2);
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        return "";
                    }
                }
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                if (applicationContext2.bindService(intent, (a0.b) dVar2.f5e, 1)) {
                    synchronized (dVar2.d) {
                        try {
                            dVar2.d.wait(3000L);
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
                if (dVar2.f3a == null) {
                    return "";
                }
                try {
                    return dVar2.b(applicationContext2);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return "";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
