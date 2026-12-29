package com.ledger.jz.widget;

import android.graphics.Bitmap;
import com.ledger.jz.base.XXBaseActivity;
import com.hjq.toast.Toaster;
import java.io.File;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends com.ledger.jz.core.db.a {
    public final /* synthetic */ Bitmap.CompressFormat d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2495f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.detail.vm.j f2496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f2497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f2498j;

    public k(Bitmap.CompressFormat compressFormat, int i10, int i11, String str, com.ledger.jz.detail.vm.j jVar, q qVar, XXBaseActivity xXBaseActivity) {
        this.d = compressFormat;
        this.f2494e = i10;
        this.f2495f = i11;
        this.g = str;
        this.f2496h = jVar;
        this.f2497i = qVar;
        this.f2498j = xXBaseActivity;
    }
    public final Object d(Object[] objArr) {
        File fileC;
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        String strJ = t0.b.j();
        Bitmap.CompressFormat compressFormat2 = this.d;
        int i10 = this.f2494e;
        if (i10 <= 0) {
            i10 = -1;
        }
        int i11 = this.f2495f;
        int i12 = i11 > 0 ? i11 : -1;
        String str = this.g;
        String name = null;
        try {
            fileC = t0.c.c(new File(str), i10, i12, compressFormat2, strJ + File.separator + h1.a.p());
        } catch (Throwable e2) {
            w.H(e2 instanceof Exception ? (Exception) e2 : new Exception(e2));
            fileC = null;
        }
        if (fileC != null) {
            name = fileC.getName();
            com.ledger.jz.detail.vm.j jVar = this.f2496h;
            if (jVar != null) {
                jVar.a(str, name);
            }
        }
        return name;
    }
    public final void m(Object obj) {
        String str = (String) obj;
        if (str == null) {
            Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
        } else {
            this.f2497i.b(str);
        }
        this.f2498j.dismissLoadingDialog();
        j7.c.a("compress photo success:" + str);
    }
}
