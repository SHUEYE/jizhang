package a0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Path;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.z;
import kotlin.jvm.internal.k;
import kotlin.text.s;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5e;

    public d(int i10) {
        switch (i10) {
            case 1:
                this.f3a = new Path();
                this.f4b = new Path();
                this.c = new Path();
                this.d = null;
                break;
            case 2:
            default:
                this.f3a = null;
                this.f4b = null;
                this.c = null;
                this.d = new Object();
                this.f5e = new b(this);
                break;
            case 3:
                this.f5e = new LinkedHashMap();
                this.f4b = "GET";
                this.c = null;
                break;
        }
    }


    public String b(Context context) {
        Signature[] signatureArr;
        if (TextUtils.isEmpty((String) this.f4b)) {
            this.f4b = context.getPackageName();
        }
        if (TextUtils.isEmpty((String) this.c)) {
            String string = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo((String) this.f4b, 64).signatures;
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b10 : bArrDigest) {
                            sb.append(Integer.toHexString((b10 & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (NoSuchAlgorithmException e5) {
                    e5.printStackTrace();
                }
            }
            this.c = string;
        }
        return "";
    }


    public void d(String str, String value) {
    }


    public void f(String url) {
        this.f3a = url;
    }
}
