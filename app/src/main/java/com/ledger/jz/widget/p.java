package com.ledger.jz.widget;

import android.content.ClipData;
import android.graphics.Bitmap;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.hjq.toast.Toaster;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends com.ledger.jz.core.db.a {
    public final /* synthetic */ ClipData d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap.CompressFormat f2517f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.detail.vm.j f2519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f2520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f2521k;

    public p(ClipData clipData, int i10, Bitmap.CompressFormat compressFormat, int i11, int i12, com.ledger.jz.detail.vm.j jVar, q qVar, XXBaseActivity xXBaseActivity) {
        this.d = clipData;
        this.f2516e = i10;
        this.f2517f = compressFormat;
        this.g = i11;
        this.f2518h = i12;
        this.f2519i = jVar;
        this.f2520j = qVar;
        this.f2521k = xXBaseActivity;
    }
    public final Object d(Object[] objArr) {
        File fileC;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            ClipData clipData = this.d;
            if (i10 >= clipData.getItemCount() || i10 >= this.f2516e) {
                break;
            }
            String strP;
            try {
                strP = com.ledger.jz.core.state.d.p(BaseApplication.f1092a, clipData.getItemAt(i10).getUri());
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
            if (strP == null) {
                Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
            } else {
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                String strJ = t0.b.j();
                Bitmap.CompressFormat compressFormat2 = this.f2517f;
                int i11 = this.g;
                if (i11 <= 0) {
                    i11 = -1;
                }
                int i12 = this.f2518h;
                int i13 = i12 > 0 ? i12 : -1;
                try {
                    fileC = t0.c.c(new File(strP), i11, i13, compressFormat2, strJ + File.separator + (new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + "_" + i10 + ".jpg"));
                } catch (Throwable e2) {
                    w.H(e2 instanceof Exception ? (Exception) e2 : new Exception(e2));
                    fileC = null;
                }
                if (fileC != null) {
                    String name = fileC.getName();
                    arrayList.add(name);
                    com.ledger.jz.detail.vm.j jVar = this.f2519i;
                    if (jVar != null) {
                        jVar.a(strP, name);
                    }
                }
            }
            i10++;
        }
        return arrayList;
    }
    public final void m(Object obj) {
        List list = (List) obj;
        if (list == null || list.isEmpty()) {
            Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
        } else {
            this.f2520j.d(list);
        }
        this.f2521k.dismissLoadingDialog();
        j7.c.a("compress photo success:" + list);
    }
}
