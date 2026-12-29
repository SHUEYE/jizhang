package com.cxincx.jz.main.blacklist;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import c0.b;
import com.cxincx.jz.z.vm.VipSecretModel;
import o1.h;
import com.cxincx.jz.core.state.d;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static boolean a() {
        VipSecretModel vipSecretModel;
        VipSecretModel vipSecretModelK;
        String strQ = d.q("secret", "");
        if (TextUtils.isEmpty(strQ) || (vipSecretModel = (VipSecretModel) com.cxincx.jz.utils.a.b(VipSecretModel.class, b.e(strQ, l.n()))) == null || TextUtils.isEmpty(vipSecretModel.f2562o)) {
            return true;
        }
        if ((!vipSecretModel.f2562o.contains(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS) && !vipSecretModel.f2562o.contains(ExifInterface.LONGITUDE_WEST)) || (vipSecretModelK = o1.a.k()) == null || vipSecretModelK.type != vipSecretModel.type || !TextUtils.equals(vipSecretModelK.f2562o, vipSecretModel.f2562o)) {
            return true;
        }
        if (!VipSecretModel.b(vipSecretModel.type)) {
            return false;
        }
        try {
            return h.l(vipSecretModel.f2563t, "yyyy-MM-dd HH:mm:ss").getTime() <= 1784107449536L;
        } catch (Exception unused) {
            return true;
        }
    }
}
