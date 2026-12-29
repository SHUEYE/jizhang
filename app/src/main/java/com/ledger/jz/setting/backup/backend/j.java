// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.setting.backup.backend;

import android.text.TextUtils;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.setting.backup.manager.QuickSyncManager$Data;
import com.ledger.jz.setting.backup.worker.BackupTipService;
import com.hjq.toast.Toaster;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public class j extends c {
    public static boolean c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i4.e f6307a = new i4.e(BaseApplication.f1092a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.ledger.jz.setting.backup.worker.BackupUploadTask f6308b;

    public static boolean y(String str) {
        boolean z4 = (TextUtils.isEmpty(str) || str.equals(com.ledger.jz.core.state.d.q("upload_secret", ""))) ? false : true;
        if (z4) {
            w.t("BackupManager", "need upload secret");
            com.ledger.jz.core.state.d.A(str, "upload_secret");
        }
        return z4;
    }

    public void A(File file, String str) {
        try {
            try {
            this.f6307a.e(file.getName(), "记账备份/账单图片", file, false, true, false);
        } catch (Exception _e) {
            throw new RuntimeException(_e);
        }
        } catch (Exception _e) {
            throw new RuntimeException(_e);
        }
    }
    public void b(i4.a aVar) {
        String str = aVar.f6492f;
        i4.e eVar = this.f6307a;
        eVar.getClass();
        j7.c.a("webdav deleteFile " + str);
        try {
            String str2 = eVar.f6496a.d() + "记账备份/" + str;
            okhttp3.Request req = new okhttp3.Request.Builder().url(str2).delete().build();
            okhttp3.Response resp = new okhttp3.OkHttpClient().newCall(req).execute();
            resp.close();
        } catch (Exception e2) {
            w.H(e2);
        }
    }
    public final void d(XXBaseActivity xXBaseActivity) {
        if (c) {
            Toaster.show(com.ledger.jz.R.string.setting_backup_web_running);
        } else {
            o1.a.w(xXBaseActivity, 5, new a8.e(23, this, xXBaseActivity), null, true);
        }
    }
    public final void f(XXBaseActivity xXBaseActivity, i4.a aVar) {
        BackupTipService.b(xXBaseActivity, true);
        xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.setting_backup_downloading);
        t(xXBaseActivity, aVar);
    }
    public String h(String str, boolean z4) {
        boolean z7;
        long jO = com.ledger.jz.core.state.d.o("quick_sync_time", -1L);
        if (com.ledger.jz.core.state.l.s(str)) {
            z7 = false;
        } else {
            z7 = true;
            str = g(h4.b.B(z4, true));
        }
        boolean z10 = z7;
        if (str == null) {
            if (z4) {
                Toaster.show(com.ledger.jz.R.string.setting_backup_export_failure);
            }
            return null;
        }
        com.ledger.jz.setting.backup.worker.BackupUploadTask fVar = this.f6308b;
        if (fVar != null) {
            com.ledger.jz.core.util.i.t(new o1.c(2, fVar, BaseApplication.f1092a.getString(com.ledger.jz.R.string.setting_backup_uploading)));
        }
        File file = new File(str);
        boolean zE;
        try {
            zE = this.f6307a.e(file.getName(), "记账备份", file, z10, false, z4);
        } catch (Exception _e) {
            throw new RuntimeException(_e);
        }
        if (zE) {
            z(file.getName(), jO, file.getName());
            w();
            v();
            a();
        } else {
            str = null;
        }
        j7.c.a("upload result:" + zE);
        return str;
    }
    public ArrayList j() {
        return this.f6307a.d("记账备份");
    }
    public String l(i4.a aVar) {
        return this.f6307a.b("我的密钥");
    }
    public QuickSyncManager$Data m() {
        return (QuickSyncManager$Data) com.ledger.jz.utils.a.b(QuickSyncManager$Data.class, this.f6307a.b("config"));
    }
    public final boolean n() {
        return c;
    }
    public final boolean o() {
        return this.f6307a.f6496a.a();
    }
    public final boolean p() {
        return com.ledger.jz.core.state.d.y() || com.ledger.jz.core.state.d.x();
    }
    public final void r(boolean z4) {
        c = z4;
    }

    public String s() {
        i4.e eVar = this.f6307a;
        eVar.getClass();
        try {
            o0.a aVarC = eVar.c();
            String str = eVar.f6496a.d() + "记账备份/账单图片/";
            if (aVarC.n(str)) {
                return null;
            }
            aVarC.g(str);
            return null;
        } catch (Exception e2) {
            w.H(e2);
            return null;
        }
    }

    public void t(XXBaseActivity xXBaseActivity, i4.a aVar) {
        com.ledger.jz.core.util.g.f8650a.execute(new c1.a(this, aVar, xXBaseActivity, 3));
    }

    public void u(i4.a aVar, String str) {
        StringBuilder sbW = androidx.appcompat.app.f.w(str, "/");
        sbW.append(aVar.f6492f);
        this.f6307a.a(aVar.f6492f, "记账备份/账单图片", sbW.toString());
    }

    public final void v() {
        try {
            File file = new File(t0.b.j());
            if (!file.exists()) {
                w.K("no image data");
                return;
            }
            j7.c.a("uploadImage start");
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            List listX = x();
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (!file2.isDirectory()) {
                    String name = file2.getName();
                    if (d.a(name)) {
                        if (!k0.a.B(listX)) {
                            Iterator it = ((ArrayList) listX).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (name.equals(((i4.a) it.next()).d)) {
                                        w.K("already exist " + name);
                                        break;
                                    }
                                }
                            }
                        }
                        arrayList.add(file2);
                        break;
                    }
                    w.x("photo no use, skip " + name);
                }
            }
            String strS = s();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                com.ledger.jz.setting.backup.worker.BackupUploadTask fVar = this.f6308b;
                if (fVar != null) {
                    com.ledger.jz.core.util.i.t(new com.ledger.jz.core.util.a(fVar, i10, size));
                }
                A((File) arrayList.get(i10), strS);
            }
            j7.c.a("uploadImage finish");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void w() {
        String strJ = o1.a.j();
        if (y(strJ)) {
            this.f6307a.f("我的密钥", strJ);
        }
    }

    public List x() {
        return this.f6307a.d("记账备份/账单图片");
    }

    public void z(String str, long j3, String str2) {
        this.f6307a.f("config", QuickSyncManager$Data.build(str, str2, j3));
    }
}
