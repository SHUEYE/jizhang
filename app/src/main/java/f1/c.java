package f1;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import com.bumptech.glide.d;
import com.cxincx.jz.entity.j0;
import com.cxincx.jz.setting.cycle.m;
import com.umeng.analytics.pro.bv;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final Object g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static c f6241h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j0 f6243b;
    public String c;
    private static final class PrefStore {
        public SharedPreferences f822b;
        public SharedPreferences.Editor c;
        PrefStore(Context ctx, String name) {
            if (ctx != null) {
                this.f822b = ctx.getSharedPreferences(name, 0);
            }
        }
        String b(String key) {
            return f822b != null ? f822b.getString(key, "") : "";
        }
        void f(String key) {
            if (f822b != null) {
                if (c == null) c = f822b.edit();
                c.remove(key);
            }
        }
        void e() {
            if (c != null) {
                c.commit();
                c = null;
            }
        }
    }

    public PrefStore d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PrefStore f6244e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6242a = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Pattern f6245f = Pattern.compile("[^0-9a-zA-Z=/+]+");

    static {
        f.q(new StringBuilder(".UTSystemConfig"), File.separator, "Global");
    }

    public c(Context context) {
        this.f6243b = null;
        this.c = "xx_utdid_key";
        this.d = null;
        this.f6244e = null;
        this.f6244e = new PrefStore(context, "Alvin2");
        this.d = new PrefStore(context, "ContextData");
        this.f6243b = new j0(22);
        this.c = String.format("K_%d", Integer.valueOf(b1.c.a("xx_utdid_key")));
        String.format("D_%d", Integer.valueOf(b1.c.a("xx_utdid_domain")));
    }

    public static c a(Context context) {
        if (context != null && f6241h == null) {
            synchronized (g) {
                try {
                    if (f6241h == null) {
                        c cVar = new c(context);
                        f6241h = cVar;
                        cVar.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6241h;
    }

    public final void b() {
        boolean z4;
        PrefStore cVar = this.f6244e;
        if (cVar != null) {
            if (b1.c.b(cVar.b("UTDID2"))) {
                String strB = cVar.b("UTDID");
                if (!b1.c.b(strB)) {
                    d(strB);
                }
            }
            boolean z7 = true;
            if (b1.c.b(cVar.b("DID"))) {
                z4 = false;
            } else {
                cVar.f("DID");
                z4 = true;
            }
            if (!b1.c.b(cVar.b("EI"))) {
                cVar.f("EI");
                z4 = true;
            }
            if (b1.c.b(cVar.b("SI"))) {
                z7 = z4;
            } else {
                cVar.f("SI");
            }
            if (z7) {
                cVar.e();
            }
        }
    }

    public final boolean c(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = f.f(1, 0, str);
            }
            if (24 == str.length() && !this.f6245f.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public final void d(String str) {
        PrefStore cVar;
        SharedPreferences sharedPreferences;
        if (c(str)) {
            if (str.endsWith("\n")) {
                str = f.f(1, 0, str);
            }
            if (str.length() != 24 || (cVar = this.f6244e) == null) {
                return;
            }
            if (!b1.c.b("UTDID2")) {
                if (((SharedPreferences.Editor) cVar.c) == null && (sharedPreferences = (SharedPreferences) cVar.f822b) != null) {
                    cVar.c = sharedPreferences.edit();
                }
                SharedPreferences.Editor editor = (SharedPreferences.Editor) cVar.c;
                if (editor != null) {
                    editor.putString("UTDID2", str);
                }
            }
            cVar.e();
        }
    }

    public final byte[] e() throws NoSuchAlgorithmException, InvalidKeyException, IOException {
        String strA;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bArrE = b.e(iCurrentTimeMillis);
        byte[] bArrE2 = b.e(iNextInt);
        byteArrayOutputStream.write(bArrE, 0, 4);
        byteArrayOutputStream.write(bArrE2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            strA = h4.b.a();
        } catch (Exception unused) {
            strA = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(b.e(b1.c.a(strA)), 0, 4);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(z.d(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        byteArrayOutputStream.write(b.e(b1.c.a(m.i(mac.doFinal(byteArray)))));
        return byteArrayOutputStream.toByteArray();
    }

    public final synchronized String f() {
        PrefStore cVar;
        SharedPreferences sharedPreferences;
        String strH = h();
        this.f6242a = strH;
        if (!TextUtils.isEmpty(strH)) {
            return this.f6242a;
        }
        try {
            byte[] bArrE = e();
            if (bArrE != null) {
                String strI = m.i(bArrE);
                this.f6242a = strI;
                d(strI);
                this.f6243b.getClass();
                String strB = d.b(m.i(bArrE));
                if (strB != null && (cVar = this.d) != null) {
                    String str = this.c;
                    if (!strB.equals(cVar.b(str))) {
                        if (!b1.c.b(str) && !str.equals(bv.aG)) {
                            if (((SharedPreferences.Editor) cVar.c) == null && (sharedPreferences = (SharedPreferences) cVar.f822b) != null) {
                                cVar.c = sharedPreferences.edit();
                            }
                            SharedPreferences.Editor editor = (SharedPreferences.Editor) cVar.c;
                            if (editor != null) {
                                editor.putString(str, strB);
                            }
                        }
                        cVar.e();
                    }
                }
                return this.f6242a;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public final synchronized String g() {
        String str = this.f6242a;
        if (str != null) {
            return str;
        }
        return f();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public final synchronized String h() {
        String strB;
        PrefStore cVar;
        SharedPreferences sharedPreferences;
        PrefStore cVar2 = this.f6244e;
        if (cVar2 != null) {
            strB = cVar2.b("UTDID2");
            if (b1.c.b(strB)) {
                strB = null;
            } else {
                this.f6243b.getClass();
                if (d.b(strB) == null) {
                    strB = null;
                }
            }
        } else {
            strB = null;
        }
        if (!c(strB)) {
            String strB2 = this.d.b(this.c);
            if (!b1.c.b(strB2)) {
                String strF = strB2;
                if (!c(strF)) {
                    this.f6243b.getClass();
                    strF = strB2;
                }
                if (c(strF) && !b1.c.b(strF)) {
                    this.f6242a = strF;
                    d(strF);
                    return this.f6242a;
                }
            }
            return null;
        }
        this.f6243b.getClass();
        String strB3 = d.b(strB);
        if (strB3 != null && (cVar = this.d) != null) {
            String str = this.c;
            if (!strB3.equals(cVar.b(str))) {
                if (!b1.c.b(str) && !str.equals(bv.aG)) {
                    if (((SharedPreferences.Editor) cVar.c) == null && (sharedPreferences = (SharedPreferences) cVar.f822b) != null) {
                        cVar.c = sharedPreferences.edit();
                    }
                    SharedPreferences.Editor editor = (SharedPreferences.Editor) cVar.c;
                    if (editor != null) {
                        editor.putString(str, strB3);
                    }
                }
                cVar.e();
            }
        }
        this.f6242a = strB;
        return strB;
    }
}
