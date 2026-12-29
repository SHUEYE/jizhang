package com.cxincx.jz.setting.backup.backend;

import android.text.TextUtils;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.w;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6302a;

    public static ArrayList u(String str) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                arrayList.add(new i4.a(file2));
            }
        }
        return arrayList;
    }
    public final void b(i4.a aVar) {
        if (aVar == null || aVar.f6492f == null) {
            return;
        }
        String ownManual = h4.b.B(true, false);
        String ownAuto = h4.b.B(false, false);
        if (aVar.f6492f.startsWith(ownManual) || aVar.f6492f.startsWith(ownAuto)) {
            File target = new File(aVar.f6492f);
            if (target.exists()) {
                target.delete();
            }
        }
    }
    public final void c(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b((i4.a) it.next());
        }
    }
    public final void d(XXBaseActivity xXBaseActivity) {
        if (f6302a) {
            Toaster.show(com.cxincx.jz.R.string.setting_backup_local_running);
        } else if (!XXPermissions.isGranted(xXBaseActivity, Permission.MANAGE_EXTERNAL_STORAGE)) {
            com.cxincx.jz.widget.dialog.d.g(xXBaseActivity, com.cxincx.jz.R.string.permission_tip_title, com.cxincx.jz.R.string.setting_backup_permission_tip, com.cxincx.jz.R.string.tip_confirm, new com.cxincx.jz.setting.auto.accessibility.f(24, this, xXBaseActivity, false));
        } else {
            xXBaseActivity.showLoadingDialog(com.cxincx.jz.R.string.setting_backup_exporting);
            new c5.a(6, this, xXBaseActivity).f(new Void[0]);
        }
    }
    public final void f(XXBaseActivity xXBaseActivity, i4.a aVar) {
        xXBaseActivity.showLoadingDialog(com.cxincx.jz.R.string.setting_backup_importing);
        new f(this, xXBaseActivity, aVar).f(new Void[0]);
    }
    public final String h(String str, boolean z4) {
        try {
            String strG = g(h4.b.B(z4, false));
            if (strG == null) {
                return strG;
            }
            t();
            s();
            a();
            return strG;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
    public final ArrayList j() {
        String strB = h4.b.B(true, false);
        String strB2 = h4.b.B(false, false);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(u(strB));
        arrayList.addAll(u(strB2));
        return arrayList;
    }
    public final String l(i4.a aVar) {
        File file = new File(aVar.f6492f);
        if (!file.exists()) {
            return null;
        }
        try {
            return com.cxincx.jz.core.db.a.p(new FileInputStream(file));
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }
    public final boolean n() {
        return f6302a;
    }
    public final boolean o() {
        return XXPermissions.isGranted(BaseApplication.f1092a, Permission.MANAGE_EXTERNAL_STORAGE);
    }
    public final boolean p() {
        return com.cxincx.jz.core.state.d.b("auto_backup", false);
    }
    public final void r(boolean z4) {
        f6302a = z4;
    }

    public final void s() {
        try {
            String strJ = t0.b.j();
            if (l.s(strJ)) {
                w.t("BackupManager", "local exportImage start");
                String strD = h4.b.D();
                File fileB = l.b(strD);
                if (fileB != null) {
                    try {
                        File file = new File(strD + File.separator + ".nomedia");
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    t2.a.a(new File(strJ), fileB, new e(strD, 0));
                    w.t("BackupManager", "local exportImage success");
                }
            }
        } catch (Exception e5) {
            w.t("BackupManager", "local exportImage fail:" + e5);
        }
    }

    public final void t() {
        if (o1.a.f7875i) {
            String strJ = o1.a.j();
            if (TextUtils.isEmpty(strJ)) {
                return;
            }
            try {
                String strB = h4.b.B(false, false);
                l.b(strB);
                File file = new File(strB + File.separator + "我的密钥");
                if (file.exists()) {
                    file.delete();
                }
                if (file.createNewFile()) {
                    FileOutputStream fileOutputStream = null;
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        fileOutputStream.write(strJ.getBytes());
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    } finally {
                        com.cxincx.jz.core.db.a.b(fileOutputStream);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }
}
