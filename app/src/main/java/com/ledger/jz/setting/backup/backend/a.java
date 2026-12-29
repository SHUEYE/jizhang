// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.setting.backup.backend;

import android.text.TextUtils;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.setting.backup.aliyun.AliyunpanFile;
import com.ledger.jz.setting.backup.aliyun.AliyunpanUploadInfo;
import com.ledger.jz.setting.backup.manager.QuickSyncManager$Data;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends j {
    public final void A(File file, String str) {
        com.bumptech.glide.c.i(new a8.e(20, str, file, false), 1000);
    }
    public final void b(i4.a aVar) {
        c4.b.u().m(aVar.f6492f);
    }
    public final String h(String str, boolean z4) {
        boolean z7;
        String str2;
        long jO = com.ledger.jz.core.state.d.o("quick_sync_time", -1L);
        if (l.s(str)) {
            z7 = false;
        } else {
            String strG = g(h4.b.B(z4, true));
            z7 = true;
            str = strG;
        }
        if (str == null) {
            return null;
        }
        com.ledger.jz.setting.backup.worker.BackupUploadTask fVar = this.f6308b;
        if (fVar != null) {
            com.ledger.jz.core.util.i.t(new o1.c(2, fVar, BaseApplication.f1092a.getString(com.ledger.jz.R.string.setting_backup_uploading)));
        }
        File file = new File(str);
        c4.b bVarU = c4.b.u();
        bVarU.getClass();
        w.t("AliyunpanHelper", "uploadFile " + file.getName());
        try {
            AliyunpanUploadInfo aliyunpanUploadInfoK = bVarU.k(bVarU.j("root", "记账备份"), file.getName(), null);
            bVarU.N(aliyunpanUploadInfoK, file, z7);
            w.t("AliyunpanHelper", "upload success");
            str2 = aliyunpanUploadInfoK.file_id;
        } catch (Exception e2) {
            e2.printStackTrace();
            str2 = null;
        }
        if (str2 != null) {
            z(file.getName(), jO, str2);
            w();
            v();
            a();
        } else {
            str = null;
        }
        com.ledger.jz.account.vm.e.g("upload result:", str2);
        return str;
    }
    public final ArrayList j() {
        ArrayList<AliyunpanFile> arrayListS;
        ArrayList arrayList = new ArrayList();
        c4.b bVarU = c4.b.u();
        bVarU.getClass();
        w.t("AliyunpanHelper", "getFileList");
        try {
            arrayListS = bVarU.s(bVarU.r("记账备份"));
        } catch (Exception e2) {
            e2.printStackTrace();
            arrayListS = null;
        }
        if (k0.a.C(arrayListS)) {
            for (AliyunpanFile aliyunpanFile : arrayListS) {
                if (!"config".equals(aliyunpanFile.name)) {
                    arrayList.add(new i4.a(aliyunpanFile));
                }
            }
        }
        return arrayList;
    }
    public final String l(i4.a aVar) {
        if (aVar != null) {
            c4.b.u().getClass();
            return c4.b.o(aVar.f6492f);
        }
        try {
            String strR = c4.b.u().r("记账备份/我的密钥");
            if (TextUtils.isEmpty(strR)) {
                return null;
            }
            c4.b.u().getClass();
            return c4.b.o(strR);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
    public final QuickSyncManager$Data m() {
        try {
            String strR = c4.b.u().r("记账备份/config");
            if (TextUtils.isEmpty(strR)) {
                return null;
            }
            c4.b.u().getClass();
            return (QuickSyncManager$Data) com.ledger.jz.utils.a.b(QuickSyncManager$Data.class, c4.b.o(strR));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
    public final String s() {
        c4.b bVarU = c4.b.u();
        bVarU.getClass();
        w.t("AliyunpanHelper", "createImageDir");
        try {
            return bVarU.j(bVarU.j("root", "记账备份"), "账单图片");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
    public final void t(XXBaseActivity xXBaseActivity, i4.a aVar) {
        c4.b.u().n(aVar.f6492f, new c4.b((Object) this, (Object) xXBaseActivity, (Object) aVar, 15, false));
    }
    public final void u(i4.a aVar, String str) {
        com.bumptech.glide.c.i(new com.ledger.jz.setting.recycle.j(13, aVar), 1100);
    }
    public final void w() {
        String strJ = o1.a.j();
        if (j.y(strJ)) {
            c4.b.u().P("我的密钥", strJ);
        }
    }
    public final List x() {
        ArrayList arrayListS;
        c4.b bVarU = c4.b.u();
        bVarU.getClass();
        w.t("AliyunpanHelper", "getImageList");
        ArrayList arrayList = null;
        try {
            arrayListS = bVarU.s(bVarU.r("记账备份/账单图片"));
        } catch (Exception e2) {
            e2.printStackTrace();
            arrayListS = null;
        }
        if (k0.a.C(arrayListS)) {
            arrayList = new ArrayList();
            Iterator it = arrayListS.iterator();
            while (it.hasNext()) {
                arrayList.add(new i4.a((AliyunpanFile) it.next()));
            }
        }
        return arrayList;
    }
    public final void z(String str, long j3, String str2) {
        c4.b.u().P("config", QuickSyncManager$Data.build(str, str2, j3));
    }
}
