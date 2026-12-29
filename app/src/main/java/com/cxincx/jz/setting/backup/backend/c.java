// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.backup.backend;

import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.backup.manager.QuickSyncManager$Data;
import com.umeng.analytics.pro.bv;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static c k(String str) {
        if ("ali".equals(str)) {
            return new com.cxincx.jz.setting.backup.RemovedCloudBackend();
        }
        return "webdav".equals(str) ? new j() : new g();
    }

    public static void q() {
        da.e.b().e(new k3.g());
        da.e.b().e(new com.cxincx.jz.core.event.d(AppConfigEntity.b("bottom_bar_style", 0)));
    }

    public final void a() {
        if (com.cxincx.jz.core.state.d.s().notAutoBackupManage) {
            return;
        }
        int iB = AppConfigEntity.b("backup_max_count", 50);
        List listI = i();
        if (listI != null) {
            ArrayList<i4.a> arrayList = (ArrayList) listI;
            if (arrayList.size() > iB + 1) {
                ArrayList arrayList2 = new ArrayList();
                int i10 = 0;
                for (i4.a aVar : arrayList) {
                    if (aVar.c != com.cxincx.jz.R.drawable.ic_vip_active && (i10 = i10 + 1) > iB) {
                        arrayList2.add(aVar);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                c(arrayList2);
            }
        }
    }

    public abstract void b(i4.a aVar);

    public void c(ArrayList arrayList) {
        com.cxincx.jz.core.util.g.f8650a.execute(new a8.e(21, this, arrayList));
    }

    public abstract void d(XXBaseActivity xXBaseActivity);

    public final String e(String str) {
        if (n() || !p() || !o()) {
            return null;
        }
        r(true);
        String strH = h(str, false);
        r(false);
        return strH;
    }

    public abstract void f(XXBaseActivity xXBaseActivity, i4.a aVar);

    public final String g(String str) {
        String string;
        synchronized (c.class) {
            try {
                w.t("BackupManager", "exportDbFile start");
                String strC = h4.b.C();
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                String str2 = File.separator;
                sb.append(str2);
                sb.append(strC);
                string = sb.toString();
                String str3 = h4.b.B(false, true) + str2 + bv.aC + com.bumptech.glide.c.d(BaseApplication.f1092a) + "_db2";
                l.b(str);
                File file = new File(str3);
                if (file.exists()) {
                    file.delete();
                }
                boolean[] zArr = {false};
                long[] jArr = new long[1];
                com.cxincx.jz.core.db.h.I(new com.cxincx.jz.setting.backup.worker.BackupDatabaseCopy(file, zArr, jArr));
                j7.c.a("copy time: " + jArr[0] + " path:" + str3);
                StringBuilder sb2 = new StringBuilder();
                sb2.append((jArr[0] / 1000) + 1);
                sb2.append("s内 ");
                sb2.append(zArr[0] ? "成功" : "失败");
                d3.b.b("copy_time", "copy", sb2.toString());
                if (zArr[0]) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    zArr[0] = com.cxincx.jz.utils.b.t(file, string, l.m());
                    jArr[0] = System.currentTimeMillis() - jCurrentTimeMillis;
                    j7.c.a("zip time: " + jArr[0] + " path:" + string);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append((jArr[0] / 1000) + 1);
                    sb3.append("s内 ");
                    sb3.append(zArr[0] ? "成功" : "失败");
                    d3.b.b("copy_time", "zip", sb3.toString());
                }
                if (file.exists()) {
                    file.delete();
                }
                w.t("BackupManager", "exportDbFile finish:" + zArr[0] + " " + string);
                if (!zArr[0]) {
                    string = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public abstract String h(String str, boolean z4);

    public final List i() {
        if (!o() || com.cxincx.jz.utils.a.f2408b) {
            return null;
        }
        ArrayList arrayListJ = j();
        if (arrayListJ != null && !arrayListJ.isEmpty()) {
            Iterator it = arrayListJ.iterator();
            while (it.hasNext()) {
                Object obj = it.next();
                if (obj instanceof i4.a) {
                    i4.a item = (i4.a) obj;
                    if ("我的密钥".equals(item.d) || item.c == com.cxincx.jz.R.drawable.ic_vip_active) {
                        it.remove();
                    }
                }
            }
            if (!arrayListJ.isEmpty()) {
                Collections.sort(arrayListJ, new com.airbnb.lottie.parser.moshi.c(11));
            }
        }
        return arrayListJ;
    }

    public abstract ArrayList j();

    public abstract String l(i4.a aVar);

    public QuickSyncManager$Data m() {
        return null;
    }

    public abstract boolean n();

    public abstract boolean o();

    public abstract boolean p();

    public abstract void r(boolean z4);
}
