package com.cxincx.jz.widget;

import android.graphics.Bitmap;
import com.cxincx.jz.base.XXBaseActivity;
import com.hjq.toast.Toaster;
import java.io.File;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ Bitmap.CompressFormat d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2514f;
    public final /* synthetic */ q g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f2515h;

    public o(Bitmap.CompressFormat compressFormat, int i10, int i11, q qVar, XXBaseActivity xXBaseActivity) {
        this.d = compressFormat;
        this.f2513e = i10;
        this.f2514f = i11;
        this.g = qVar;
        this.f2515h = xXBaseActivity;
    }
    public final Object d(Object[] objArr) {
        File fileC = null;
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        String strJ = t0.b.j();
        Bitmap.CompressFormat compressFormat2 = this.d;
        int i10 = this.f2513e;
        if (i10 <= 0) {
            i10 = -1;
        }
        int i11 = this.f2514f;
        int i12 = i11 > 0 ? i11 : -1;
        File file = new File(h1.a.f6316e);
        try {
            try {
                fileC = t0.c.c(file, i10, i12, compressFormat2, strJ + File.separator + file.getName());
            } catch (Throwable e2) {
                w.H(e2 instanceof Exception ? (Exception) e2 : new Exception(e2));
                fileC = null;
            }
        } catch (Exception unused) {
        }
        com.cxincx.jz.core.state.l.f(file);
        if (fileC != null) {
            return fileC.getName();
        }
        return null;
    }
    public final void m(Object obj) {
        String str = (String) obj;
        h1.a.f6316e = null;
        if (str == null) {
            Toaster.show(com.cxincx.jz.R.string.detail_photo_take_photo_error);
        } else {
            this.g.b(str);
        }
        this.f2515h.dismissLoadingDialog();
        j7.c.a("compress photo success:" + str);
    }
}
