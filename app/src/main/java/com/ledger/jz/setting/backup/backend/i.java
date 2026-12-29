package com.ledger.jz.setting.backup.backend;

import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.setting.backup.worker.BackupTipService;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.w;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.ledger.jz.core.util.f {
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f6305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f6306f;
    public final /* synthetic */ j g;

    public i(j jVar, String str, XXBaseActivity xXBaseActivity, Long l7) {
        this.g = jVar;
        this.d = str;
        this.f6305e = xXBaseActivity;
        this.f6306f = l7;
    }
    public final Object d(Object[] objArr) {
        boolean z4 = false;
        String str = this.d;
        if (str != null) {
            boolean zI = h4.b.I(this.f6305e, str, false);
            l.e(str);
            if (zI) {
                o1.a.v(this.f6306f);
                j jVar = this.g;
                try {
                    String strJ = t0.b.j();
                    l.b(strJ);
                    List listX = jVar.x();
                    if (k0.a.C(listX)) {
                        j7.c.a("downloadImage start");
                        ArrayList arrayList = new ArrayList();
                        for (Object _o : (ArrayList) listX) {
                            i4.a aVar = (i4.a) _o;
                            String str2 = aVar.d;
                            if (com.ledger.jz.setting.backup.backend.d.a(str2)) {
                                if (l.s(strJ + "/" + str2)) {
                                    w.K("already exist " + str2);
                                } else {
                                    arrayList.add(aVar);
                                }
                            } else {
                                w.x("photo no use, skip " + str2);
                            }
                        }
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            com.ledger.jz.core.util.i.t(new com.ledger.jz.core.util.a(this, i10, size));
                            jVar.u((i4.a) arrayList.get(i10), strJ);
                        }
                        j7.c.a("downloadImage finish");
                    } else {
                        w.K("no web image");
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            z4 = zI;
        }
        return Boolean.valueOf(z4);
    }
    public final void m(Object obj) {
        this.f6305e.dismissLoadingDialog();
        int i10 = BackupTipService.f2117b;
        da.e.b().e(new k4.b());
        if (!((Boolean) obj).booleanValue()) {
            Toaster.show(com.ledger.jz.R.string.setting_backup_import_failure);
            return;
        }
        Toaster.show(com.ledger.jz.R.string.setting_backup_import_success);
        this.g.getClass();
        com.ledger.jz.setting.backup.backend.c.q();
    }
    public final void n(int i10, int i11) {
        this.f6305e.updateLoadingDialog(BaseApplication.f1092a.getString(com.ledger.jz.R.string.setting_backup_import_image, Integer.valueOf(i10), Integer.valueOf(i11)));
    }
}
