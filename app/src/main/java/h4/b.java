package h4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.ledger.jz.core.db.e;
import com.ledger.jz.core.db.g;
import com.ledger.jz.core.db.h;
import com.bumptech.glide.c;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.setting.push.worker.CreateWorker;
import com.ledger.jz.widget.appwidget.AppWidget;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.statistics.SdkVersion;
import io.objectbox.BoxStore;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.c0;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;
import kotlin.text.m;
import com.ledger.jz.core.event.j;
import com.ledger.jz.core.event.o;
import com.ledger.jz.core.event.t;
import com.ledger.jz.core.util.i;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static String A() {
        String strReplace = Build.MODEL.replace(" ", "").replace("_", "");
        String strQ = d.q("backup_device_name", strReplace);
        return TextUtils.isEmpty(strQ) ? strReplace : strQ;
    }

    public static String B(boolean z4, boolean z7) {
        if (z7) {
            return BaseApplication.f1092a.getCacheDir().getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(BaseApplication.f1092a.getString(com.ledger.jz.R.string.app_name));
        sb.append(str);
        sb.append("数据备份");
        sb.append(str);
        sb.append(z4 ? "主动备份" : "自动备份");
        return sb.toString();
    }

    public static String C() {
        return bv.aC + c.d(BaseApplication.f1092a) + "_" + A() + "_" + new SimpleDateFormat("yyyy-MM-dd_HHmmss", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())) + "_d" + h.q() + "b2.lch";
    }

    public static String D() {
        StringBuilder sb = new StringBuilder();
        sb.append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(BaseApplication.f1092a.getString(com.ledger.jz.R.string.app_name));
        sb.append(str);
        sb.append("数据备份");
        return f.q(sb, str, "账单图片");
    }

    public static int E(String str) {
        if (!TextUtils.isEmpty(str) && str.contains(bv.aC) && str.contains("_")) {
            try {
                String strSubstring = str.substring(str.indexOf(bv.aC));
                String strSubstring2 = strSubstring.substring(strSubstring.indexOf(bv.aC) + 1, strSubstring.indexOf("_"));
                if (strSubstring2.contains("-")) {
                    strSubstring2 = strSubstring2.substring(0, strSubstring2.indexOf("-"));
                }
                return Integer.parseInt(strSubstring2.replace(".", ""));
            } catch (Exception e2) {
                d3.b.f(e2);
            }
        }
        return 0;
    }

    public static String F(int i10) {
        if (i10 == 2) {
            return "生意账本";
        }
        if (i10 == 1) {
            return "空白账本";
        }
        if (i10 == 3) {
            return "旅行账本";
        }
        if (i10 == 4) {
            return "人情账本";
        }
        if (i10 == 5) {
            return "宝宝账本";
        }
        return i10 == 6 ? "汽车账本" : "日常账本";
    }

    public static String H(HashMap map, String str) {
        String strB;
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < arrayList.size() - 1; i10++) {
            String str2 = (String) arrayList.get(i10);
            sb.append(t(str2, (String) map.get(str2), false));
            sb.append("&");
        }
        String str3 = (String) f.d(arrayList, 1);
        sb.append(t(str3, (String) map.get(str3), false));
        String string = sb.toString();
        try {
            PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(s5.b.a(str)));
            Signature signature = Signature.getInstance("SHA256WithRSA");
            signature.initSign(privateKeyGeneratePrivate);
            signature.update(string.getBytes("UTF-8"));
            strB = s5.b.b(signature.sign());
        } catch (Exception e2) {
            e2.printStackTrace();
            strB = null;
        }
        String strEncode = "";
        if (TextUtils.isEmpty(strB)) {
            return "";
        }
        try {
            strEncode = URLEncoder.encode(strB, "UTF-8");
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
        }
        return f.C("sign=", strEncode);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x025b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #5 {, blocks: (B:4:0x000c, B:6:0x0023, B:8:0x002c, B:21:0x0045, B:26:0x004f, B:28:0x005a, B:29:0x005d, B:70:0x01d1, B:72:0x01d5, B:73:0x01da, B:75:0x01e7, B:77:0x025b, B:79:0x0265, B:81:0x0274, B:84:0x0288, B:89:0x0291, B:91:0x0295, B:92:0x029a, B:93:0x02a3, B:17:0x003e, B:18:0x0041, B:14:0x0036, B:7:0x0028, B:13:0x0033, B:30:0x0066, B:32:0x00a8, B:39:0x00b8, B:41:0x00c9, B:43:0x00cf, B:45:0x00d2, B:47:0x00ef, B:49:0x00f5, B:50:0x0113, B:53:0x0119, B:57:0x0122, B:58:0x0140, B:61:0x0145, B:62:0x0149, B:64:0x0153, B:68:0x018c, B:69:0x018f, B:87:0x028d, B:88:0x0290, B:38:0x00b4), top: B:106:0x000c, inners: #1, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f A[Catch: all -> 0x004c, TRY_ENTER, TryCatch #5 {, blocks: (B:4:0x000c, B:6:0x0023, B:8:0x002c, B:21:0x0045, B:26:0x004f, B:28:0x005a, B:29:0x005d, B:70:0x01d1, B:72:0x01d5, B:73:0x01da, B:75:0x01e7, B:77:0x025b, B:79:0x0265, B:81:0x0274, B:84:0x0288, B:89:0x0291, B:91:0x0295, B:92:0x029a, B:93:0x02a3, B:17:0x003e, B:18:0x0041, B:14:0x0036, B:7:0x0028, B:13:0x0033, B:30:0x0066, B:32:0x00a8, B:39:0x00b8, B:41:0x00c9, B:43:0x00cf, B:45:0x00d2, B:47:0x00ef, B:49:0x00f5, B:50:0x0113, B:53:0x0119, B:57:0x0122, B:58:0x0140, B:61:0x0145, B:62:0x0149, B:64:0x0153, B:68:0x018c, B:69:0x018f, B:87:0x028d, B:88:0x0290, B:38:0x00b4), top: B:106:0x000c, inners: #1, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005a A[Catch: all -> 0x004c, TryCatch #5 {, blocks: (B:4:0x000c, B:6:0x0023, B:8:0x002c, B:21:0x0045, B:26:0x004f, B:28:0x005a, B:29:0x005d, B:70:0x01d1, B:72:0x01d5, B:73:0x01da, B:75:0x01e7, B:77:0x025b, B:79:0x0265, B:81:0x0274, B:84:0x0288, B:89:0x0291, B:91:0x0295, B:92:0x029a, B:93:0x02a3, B:17:0x003e, B:18:0x0041, B:14:0x0036, B:7:0x0028, B:13:0x0033, B:30:0x0066, B:32:0x00a8, B:39:0x00b8, B:41:0x00c9, B:43:0x00cf, B:45:0x00d2, B:47:0x00ef, B:49:0x00f5, B:50:0x0113, B:53:0x0119, B:57:0x0122, B:58:0x0140, B:61:0x0145, B:62:0x0149, B:64:0x0153, B:68:0x018c, B:69:0x018f, B:87:0x028d, B:88:0x0290, B:38:0x00b4), top: B:106:0x000c, inners: #1, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0149 A[Catch: all -> 0x011d, PHI: r5
  0x0149: PHI (r5v15 boolean) = (r5v14 boolean), (r5v14 boolean), (r5v14 boolean), (r5v21 boolean), (r5v22 boolean) binds: [B:40:0x00c7, B:42:0x00cd, B:44:0x00d0, B:56:0x0120, B:51:0x0116] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {all -> 0x011d, blocks: (B:30:0x0066, B:32:0x00a8, B:39:0x00b8, B:41:0x00c9, B:43:0x00cf, B:45:0x00d2, B:47:0x00ef, B:49:0x00f5, B:50:0x0113, B:53:0x0119, B:57:0x0122, B:58:0x0140, B:61:0x0145, B:62:0x0149, B:64:0x0153, B:68:0x018c, B:69:0x018f, B:87:0x028d, B:88:0x0290, B:38:0x00b4, B:31:0x00a5, B:37:0x00b1), top: B:108:0x0066, outer: #5, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0153 A[Catch: all -> 0x011d, TryCatch #7 {all -> 0x011d, blocks: (B:30:0x0066, B:32:0x00a8, B:39:0x00b8, B:41:0x00c9, B:43:0x00cf, B:45:0x00d2, B:47:0x00ef, B:49:0x00f5, B:50:0x0113, B:53:0x0119, B:57:0x0122, B:58:0x0140, B:61:0x0145, B:62:0x0149, B:64:0x0153, B:68:0x018c, B:69:0x018f, B:87:0x028d, B:88:0x0290, B:38:0x00b4, B:31:0x00a5, B:37:0x00b1), top: B:108:0x0066, outer: #5, inners: #2, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0188  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d5 A[Catch: all -> 0x004c, TryCatch #5 {, blocks: (B:4:0x000c, B:6:0x0023, B:8:0x002c, B:21:0x0045, B:26:0x004f, B:28:0x005a, B:29:0x005d, B:70:0x01d1, B:72:0x01d5, B:73:0x01da, B:75:0x01e7, B:77:0x025b, B:79:0x0265, B:81:0x0274, B:84:0x0288, B:89:0x0291, B:91:0x0295, B:92:0x029a, B:93:0x02a3, B:17:0x003e, B:18:0x0041, B:14:0x0036, B:7:0x0028, B:13:0x0033, B:30:0x0066, B:32:0x00a8, B:39:0x00b8, B:41:0x00c9, B:43:0x00cf, B:45:0x00d2, B:47:0x00ef, B:49:0x00f5, B:50:0x0113, B:53:0x0119, B:57:0x0122, B:58:0x0140, B:61:0x0145, B:62:0x0149, B:64:0x0153, B:68:0x018c, B:69:0x018f, B:87:0x028d, B:88:0x0290, B:38:0x00b4), top: B:106:0x000c, inners: #1, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e7 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #5 {, blocks: (B:4:0x000c, B:6:0x0023, B:8:0x002c, B:21:0x0045, B:26:0x004f, B:28:0x005a, B:29:0x005d, B:70:0x01d1, B:72:0x01d5, B:73:0x01da, B:75:0x01e7, B:77:0x025b, B:79:0x0265, B:81:0x0274, B:84:0x0288, B:89:0x0291, B:91:0x0295, B:92:0x029a, B:93:0x02a3, B:17:0x003e, B:18:0x0041, B:14:0x0036, B:7:0x0028, B:13:0x0033, B:30:0x0066, B:32:0x00a8, B:39:0x00b8, B:41:0x00c9, B:43:0x00cf, B:45:0x00d2, B:47:0x00ef, B:49:0x00f5, B:50:0x0113, B:53:0x0119, B:57:0x0122, B:58:0x0140, B:61:0x0145, B:62:0x0149, B:64:0x0153, B:68:0x018c, B:69:0x018f, B:87:0x028d, B:88:0x0290, B:38:0x00b4), top: B:106:0x000c, inners: #1, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0265 A[Catch: all -> 0x004c, Exception -> 0x0287, TryCatch #3 {Exception -> 0x0287, blocks: (B:77:0x025b, B:79:0x0265, B:81:0x0274), top: B:102:0x025b, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0274 A[Catch: all -> 0x004c, Exception -> 0x0287, TRY_LEAVE, TryCatch #3 {Exception -> 0x0287, blocks: (B:77:0x025b, B:79:0x0265, B:81:0x0274), top: B:102:0x025b, outer: #5 }] */
    public static synchronized boolean I(Context context, String str, boolean z4) {
        boolean z7;
        File file;
        h9.a aVar;
        boolean z10;
        String strD;
        String strJ;
        File fileB;
        int iE;
        File[] fileArrListFiles;
        boolean zS;
        int i10 = 2;
        int i11 = 1;
        synchronized (b.class) {
            j7.c.a("importData " + str);
            if (!str.contains(".lch")) {
                z7 = false;
                if (!z7) {
                    w.K("path invalid");
                    return false;
                }
                o1.a.t();
                BoxStore boxStore = h.f309a;
                if (w.c) {
                    w.K("jz startClose");
                }
                h.c.writeLock().lock();
                h.b();
                String str2 = BaseApplication.f1092a.getCacheDir() + "/backup" + System.currentTimeMillis();
                file = new File(str2);
                com.ledger.jz.core.state.l.b(str2);
                String strM = com.ledger.jz.core.state.l.m();
                com.ledger.jz.utils.b.v(str, str2);
                aVar = new h9.a(str, strM.toCharArray());
                try {
                    try {
                    aVar.d(str2);
                } catch (Exception _e) {
                    throw new RuntimeException(_e);
                }
                } catch (Exception _e) {
                    throw new RuntimeException(_e);
                }
                com.ledger.jz.utils.b.h(aVar);
                z10 = true;
                j7.c.a("importDb success? " + z10);
                if (z10) {
                    com.ledger.jz.core.state.l.d(file);
                    h.x(BaseApplication.f1092a);
                    if (z10) {
                        j7.c.a("import db, fix data");
                        h.c();
                        h.I(new com.ledger.jz.core.db.f());
                        h.I(new e(i10));
                        h.I(new g());
                        h.k();
                        com.ledger.jz.setting.currency.c.m(true);
                        iE = E(new File(str).getName());
                        if (iE > 0) {
                            h.h();
                        }
                        h.e();
                        h.m();
                        h.g();
                        h.j();
                        h.f();
                        h.l();
                        h.i();
                        i.i();
                        m.m();
                        com.ledger.jz.core.db.c.b();
                        d.t();
                        d.u();
                        com.ledger.jz.core.state.l.f9475a = -1;
                        h.d();
                        i.g();
                        i.j();
                        i.h();
                        m.l();
                        m.k();
                        t0.a.h();
                        t0.b.d();
                        com.ledger.jz.core.db.c.a();
                    }
                    if (w.c) {
                        w.K("jz finishClose");
                    }
                    h.c.writeLock().unlock();
                    o1.a.c = false;
                    if (z10) {
                        b3.a.c();
                        q3.a.a();
                        CreateWorker.putRequest();
                        da.e.b().e(new t());
                        da.e.b().e(new com.ledger.jz.core.event.f());
                        da.e.b().e(new e3.b());
                        da.e.b().e(new e3.c());
                        da.e.b().e(new k3.g());
                        da.e.b().e(new o());
                        da.e.b().e(new j());
                        da.e.b().e(new com.ledger.jz.core.event.b());
                        AppWidget.b();
                        com.ledger.jz.setting.cycle.m.y();
                        c.j();
                    }
                    if (z4) {
                        strD = D();
                        if (com.ledger.jz.core.state.l.s(strD)) {
                            j7.c.a("importImage start");
                            strJ = t0.b.j();
                            fileB = com.ledger.jz.core.state.l.b(strJ);
                            if (fileB != null) {
                                try { t2.a.a(new File(strD), fileB, new com.ledger.jz.setting.backup.backend.e(strJ, i11)); } catch (Exception _e) { throw new RuntimeException(_e); }
                                j7.c.a("importImage success");
                            }
                        }
                    }
                    return z10;
                }
                com.ledger.jz.core.state.l.d(file);
                h.x(BaseApplication.f1092a);
                if (z10) {
                    j7.c.a("import db, fix data");
                    h.c();
                    h.I(new com.ledger.jz.core.db.f());
                    h.I(new e(i10));
                    h.I(new g());
                    h.k();
                    com.ledger.jz.setting.currency.c.m(true);
                    iE = E(new File(str).getName());
                    if (iE > 0) {
                        h.h();
                    }
                    h.e();
                    h.m();
                    h.g();
                    h.j();
                    h.f();
                    h.l();
                    h.i();
                    i.i();
                    m.m();
                    com.ledger.jz.core.db.c.b();
                    d.t();
                    d.u();
                    com.ledger.jz.core.state.l.f9475a = -1;
                    h.d();
                    i.g();
                    i.j();
                    i.h();
                    m.l();
                    m.k();
                    t0.a.h();
                    t0.b.d();
                    com.ledger.jz.core.db.c.a();
                }
                if (w.c) {
                    w.K("jz finishClose");
                }
                h.c.writeLock().unlock();
                o1.a.c = false;
                if (z10) {
                    b3.a.c();
                    q3.a.a();
                    CreateWorker.putRequest();
                    da.e.b().e(new t());
                    da.e.b().e(new com.ledger.jz.core.event.f());
                    da.e.b().e(new e3.b());
                    da.e.b().e(new e3.c());
                    da.e.b().e(new k3.g());
                    da.e.b().e(new o());
                    da.e.b().e(new j());
                    da.e.b().e(new com.ledger.jz.core.event.b());
                    AppWidget.b();
                    com.ledger.jz.setting.cycle.m.y();
                    c.j();
                }
                if (z4) {
                    strD = D();
                    if (com.ledger.jz.core.state.l.s(strD)) {
                        j7.c.a("importImage start");
                        strJ = t0.b.j();
                        fileB = com.ledger.jz.core.state.l.b(strJ);
                        if (fileB != null) {
                            try { t2.a.a(new File(strD), fileB, new com.ledger.jz.setting.backup.backend.e(strJ, i11)); } catch (Exception _e) { throw new RuntimeException(_e); }
                            j7.c.a("importImage success");
                        }
                    }
                }
                return z10;
            }
            h9.a aVar2 = new h9.a(str);
            try {
                try {
                    zS = aVar2.s();
                    com.ledger.jz.utils.b.h(aVar2);
                } catch (Throwable th) {
                    com.ledger.jz.utils.b.h(aVar2);
                    throw th;
                }
            } catch (Exception e2) {
                w.H(e2);
                com.ledger.jz.utils.b.h(aVar2);
                zS = false;
            }
            if (zS) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (!z7) {
                w.K("path invalid");
                return false;
            }
            o1.a.t();
            BoxStore boxStore2 = h.f309a;
            if (w.c) {
                w.K("jz startClose");
            }
            h.c.writeLock().lock();
            try {
                h.b();
                String str3 = BaseApplication.f1092a.getCacheDir() + "/backup" + System.currentTimeMillis();
                file = new File(str3);
                com.ledger.jz.core.state.l.b(str3);
                String strM2 = com.ledger.jz.core.state.l.m();
                com.ledger.jz.utils.b.v(str, str3);
                aVar = new h9.a(str, strM2.toCharArray());
                try {
                    try {
                        aVar.d(str3);
                        com.ledger.jz.utils.b.h(aVar);
                        z10 = true;
                    } catch (Exception e5) {
                        w.H(e5);
                        com.ledger.jz.utils.b.h(aVar);
                        z10 = false;
                    }
                    j7.c.a("importDb success? " + z10);
                    if (!z10 || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
                        z10 = false;
                        com.ledger.jz.core.state.l.d(file);
                        h.x(BaseApplication.f1092a);
                        if (z10) {
                            j7.c.a("import db, fix data");
                            h.c();
                            h.I(new com.ledger.jz.core.db.f());
                            h.I(new e(i10));
                            h.I(new g());
                            h.k();
                            com.ledger.jz.setting.currency.c.m(true);
                            iE = E(new File(str).getName());
                            if (iE > 0 && iE < 230) {
                                h.h();
                            }
                            h.e();
                            h.m();
                            h.g();
                            h.j();
                            h.f();
                            h.l();
                            h.i();
                            i.i();
                            m.m();
                            com.ledger.jz.core.db.c.b();
                            d.t();
                            d.u();
                            com.ledger.jz.core.state.l.f9475a = -1;
                            h.d();
                            i.g();
                            i.j();
                            i.h();
                            m.l();
                            m.k();
                            t0.a.h();
                            t0.b.d();
                            com.ledger.jz.core.db.c.a();
                        }
                        if (w.c) {
                            w.K("jz finishClose");
                        }
                        h.c.writeLock().unlock();
                        o1.a.c = false;
                        if (z10) {
                            b3.a.c();
                            q3.a.a();
                            CreateWorker.putRequest();
                            da.e.b().e(new t());
                            da.e.b().e(new com.ledger.jz.core.event.f());
                            da.e.b().e(new e3.b());
                            da.e.b().e(new e3.c());
                            da.e.b().e(new k3.g());
                            da.e.b().e(new o());
                            da.e.b().e(new j());
                            da.e.b().e(new com.ledger.jz.core.event.b());
                            AppWidget.b();
                            com.ledger.jz.setting.cycle.m.y();
                            c.j();
                        }
                        if (z4) {
                            try {
                                strD = D();
                                if (com.ledger.jz.core.state.l.s(strD)) {
                                    j7.c.a("importImage start");
                                    strJ = t0.b.j();
                                    fileB = com.ledger.jz.core.state.l.b(strJ);
                                    if (fileB != null) {
                                        try { t2.a.a(new File(strD), fileB, new com.ledger.jz.setting.backup.backend.e(strJ, i11)); } catch (Exception _e) { throw new RuntimeException(_e); }
                                        j7.c.a("importImage success");
                                    }
                                }
                            } catch (Exception e10) {
                                d3.b.f(e10);
                            }
                        }
                        return z10;
                    }
                    String name = fileArrListFiles[0].getName();
                    j7.c.a("importDb success " + name);
                    if (name.startsWith(bv.aC)) {
                        if (M(context, name)) {
                            try {
                                t2.a.b(fileArrListFiles[0], new File(BaseApplication.f1092a.getFilesDir() + "/objectbox/objectbox/data.mdb"), false);
                                z10 = true;
                            } catch (Exception e11) {
                                d3.b.f(e11);
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                    } else {
                        try {
                            t2.a.b(fileArrListFiles[0], new File(BaseApplication.f1092a.getFilesDir() + "/objectbox/objectbox/data.mdb"), false);
                            z10 = true;
                        } catch (Exception e12) {
                            d3.b.f(e12);
                            z10 = false;
                        }
                    }
                    com.ledger.jz.core.state.l.d(file);
                    h.x(BaseApplication.f1092a);
                    if (z10) {
                        j7.c.a("import db, fix data");
                        h.c();
                        h.I(new com.ledger.jz.core.db.f());
                        h.I(new e(i10));
                        h.I(new g());
                        h.k();
                        com.ledger.jz.setting.currency.c.m(true);
                        iE = E(new File(str).getName());
                        if (iE > 0) {
                            h.h();
                        }
                        h.e();
                        h.m();
                        h.g();
                        h.j();
                        h.f();
                        h.l();
                        h.i();
                        i.i();
                        m.m();
                        com.ledger.jz.core.db.c.b();
                        d.t();
                        d.u();
                        com.ledger.jz.core.state.l.f9475a = -1;
                        h.d();
                        i.g();
                        i.j();
                        i.h();
                        m.l();
                        m.k();
                        t0.a.h();
                        t0.b.d();
                        com.ledger.jz.core.db.c.a();
                    }
                    if (w.c) {
                        w.K("jz finishClose");
                    }
                    h.c.writeLock().unlock();
                    o1.a.c = false;
                    if (z10) {
                        b3.a.c();
                        q3.a.a();
                        CreateWorker.putRequest();
                        da.e.b().e(new t());
                        da.e.b().e(new com.ledger.jz.core.event.f());
                        da.e.b().e(new e3.b());
                        da.e.b().e(new e3.c());
                        da.e.b().e(new k3.g());
                        da.e.b().e(new o());
                        da.e.b().e(new j());
                        da.e.b().e(new com.ledger.jz.core.event.b());
                        AppWidget.b();
                        com.ledger.jz.setting.cycle.m.y();
                        c.j();
                    }
                    if (z4) {
                        strD = D();
                        if (com.ledger.jz.core.state.l.s(strD)) {
                            j7.c.a("importImage start");
                            strJ = t0.b.j();
                            fileB = com.ledger.jz.core.state.l.b(strJ);
                            if (fileB != null) {
                                try { t2.a.a(new File(strD), fileB, new com.ledger.jz.setting.backup.backend.e(strJ, i11)); } catch (Exception _e) { throw new RuntimeException(_e); }
                                j7.c.a("importImage success");
                            }
                        }
                    }
                    return z10;
                } catch (Throwable th2) {
                    com.ledger.jz.utils.b.h(aVar);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (w.c) {
                    w.K("jz finishClose");
                }
                h.c.writeLock().unlock();
                throw (th3 instanceof RuntimeException) ? (RuntimeException) th3 : new RuntimeException(th3);
            }
        }
    }

    public static List K(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        k.d(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static String L(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return sb.toString().trim();
            }
            sb.append(line);
        }
    }

    public static boolean M(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.contains(bv.aC) && str.contains("_")) {
                int i10 = -1;
                try {
                    String[] strArrSplit = str.replace(".lch", "").split("_");
                    if (strArrSplit[strArrSplit.length - 1].startsWith("d") && strArrSplit[strArrSplit.length - 1].contains("b")) {
                        Matcher matcher = Pattern.compile("b(\\d+)").matcher(strArrSplit[strArrSplit.length - 1]);
                        if (matcher.find() && (i10 = Integer.parseInt(matcher.group(1))) > 0 && 2 >= i10) {
                            w.E("db version match [" + str + "] version:" + i10 + " app version:2");
                            return true;
                        }
                    }
                } catch (Exception e2) {
                    d3.b.f(e2);
                }
                w.K("db version no match [" + str + "] version:" + i10 + " app version:2");
                try {
                    String strSubstring = str.substring(str.indexOf(bv.aC));
                    String strSubstring2 = strSubstring.substring(strSubstring.indexOf(bv.aC) + 1, strSubstring.indexOf("_"));
                    if (strSubstring2.contains("-")) {
                        strSubstring2 = strSubstring2.substring(0, strSubstring2.indexOf("-"));
                    }
                    int i11 = Integer.parseInt(strSubstring2.replace(".", ""));
                    String strD = c.d(BaseApplication.f1092a);
                    if (strD.contains("-")) {
                        strD = strD.substring(0, strD.indexOf("-"));
                    }
                    if (Integer.parseInt(strD.replace(".", "")) < i11) {
                        i.t(new c1.a(context, strSubstring2, strD));
                    }
                } catch (Exception e5) {
                    d3.b.f(e5);
                }
            }
            return true;
        }
        return false;
    }

    public static String a() {
        int i10 = b1.c.f240a;
        String strC = c0.c("ro.aliyun.clouduuid");
        if (TextUtils.isEmpty(strC)) {
            strC = c0.c("ro.sys.aliyun.clouduuid");
        }
        if (TextUtils.isEmpty(strC)) {
            try {
                strC = (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", null).invoke(null, null);
            } catch (Exception unused) {
                strC = "";
            }
        }
        if (!b1.c.b(strC)) {
            return strC;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bArrE = f1.b.e(iCurrentTimeMillis);
        byte[] bArrE2 = f1.b.e(iNanoTime);
        byte[] bArrE3 = f1.b.e(iNextInt);
        byte[] bArrE4 = f1.b.e(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrE, 0, bArr, 0, 4);
        System.arraycopy(bArrE2, 0, bArr, 4, 4);
        System.arraycopy(bArrE3, 0, bArr, 8, 4);
        System.arraycopy(bArrE4, 0, bArr, 12, 4);
        return com.ledger.jz.setting.cycle.m.i(bArr);
    }

    public static String b(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (activeNetworkInfo = (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return "0";
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            return SdkVersion.MINI_VERSION;
        }
        if (type != 1) {
            return "0";
        }
        try {
            boolean z4 = 1 != ((TelephonyManager) context.getSystemService("phone")).getSimState();
            boolean z7 = ContextCompat.checkSelfPermission(context, "android.permission.CHANGE_NETWORK_STATE") == 0;
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return (z4 && z7 && ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue()) ? ExifInterface.GPS_MEASUREMENT_3D : ExifInterface.GPS_MEASUREMENT_2D;
        } catch (Throwable th) {
            f1.b.d(th);
            return ExifInterface.GPS_MEASUREMENT_2D;
        }
    }

    public static void c(j8.f fVar) {
        j8.b bVarC = fVar.c("DetailEntity");
        bVarC.e(6, 3306076651199015785L);
        bVarC.f(52, 930020913734547657L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 963548076827445793L);
        dVarG.b(1);
        bVarC.g(10, "time", null, null).c(2, 6397875044795884741L);
        bVarC.g(5, "detailType", null, null).c(13, 5165685621981881486L);
        bVarC.g(8, "amount", null, null).c(4, 2351893412473864065L);
        bVarC.g(5, "baseCurrency", null, null).c(45, 4044934177268901170L);
        bVarC.g(5, "currency", null, null).c(5, 4082939172903588213L);
        bVarC.g(8, "currencyAmount", null, null).c(33, 8785019155570469804L);
        bVarC.g(8, "accountAmount", null, null).c(48, 4274086826937087439L);
        bVarC.g(8, "accountAmount2", null, null).c(49, 6447295368917235168L);
        bVarC.g(8, "baseCurrencyAmount", null, null).c(46, 5118304146634448056L);
        bVarC.g(7, "currencyRate", null, null).c(44, 5796648761718936443L);
        bVarC.g(1, "isReimbursement", null, null).c(6, 120541014976246473L);
        bVarC.g(5, "bx", null, null).c(23, 2884283957278022426L);
        bVarC.g(9, "remark", null, null).c(7, 7908238825861619423L);
        bVarC.g(1, "isDelete", null, null).c(16, 2868156818970614170L);
        bVarC.g(9, "amountDisplay", null, null).c(19, 1822379261625736019L);
        bVarC.g(9, "amountRawDisplay", null, null).c(42, 330030323833905773L);
        bVarC.g(9, "itemTypeName", null, null).c(20, 4397542303362938880L);
        bVarC.g(9, "typeName", null, null).c(21, 246964426888466630L);
        bVarC.g(9, "tagName", null, null).c(29, 3675951604108230601L);
        bVarC.g(9, "shopName", null, null).c(38, 6852141785682897943L);
        bVarC.g(5, "from", null, null).c(22, 7450854650485620378L);
        bVarC.g(6, "cycleId", null, null).c(24, 5183937233797661404L);
        bVarC.g(8, "refundAmount", null, null).c(25, 9071839071920160534L);
        bVarC.g(8, "refundCurrencyAmount", null, null).c(34, 5349720889658824257L);
        bVarC.g(6, "refundAccountId", null, null).c(26, 7689960194188045283L);
        bVarC.g(9, "img", null, null).c(27, 4556042029275184339L);
        bVarC.g(5, "installment", null, null).c(31, 6295071371227200092L);
        bVarC.g(1, "isPre", null, null).c(32, 5715063576867531247L);
        bVarC.g(1, "isNotInclude", null, null).c(35, 3529191921095905121L);
        bVarC.g(8, "preferentialAmount", null, null).c(36, 4297414167482755441L);
        bVarC.g(8, "bxAmount", null, null).c(41, 4338335765774597204L);
        bVarC.g(8, "bxCurrencyAmount", null, null).c(40, 3084670191936471711L);
        bVarC.g(10, "borrowDate", null, null).c(47, 4591352421087905762L);
        bVarC.g(6, "lastUpdateTime", null, null).c(52, 930020913734547657L);
        j8.d dVarG2 = bVarC.g(9, "memberAmount", null, null);
        dVarG2.c(43, 5413904563012231646L);
        dVarG2.b(2);
        j8.d dVarG3 = bVarC.g(11, "typeId", "TypeEntity", "type");
        dVarG3.c(14, 3149181273301602829L);
        dVarG3.a();
        dVarG3.f6701k = 1544;
        dVarG3.d(13, 1894338062990891380L);
        j8.d dVarG4 = bVarC.g(11, "itemTypeId", "ItemTypeEntity", "itemType");
        dVarG4.c(15, 5293709508458396985L);
        dVarG4.a();
        dVarG4.f6701k = 1544;
        dVarG4.d(14, 4091417389778042505L);
        j8.d dVarG5 = bVarC.g(11, "accountId", "AccountEntity", "account");
        dVarG5.c(11, 8420908769697128492L);
        dVarG5.a();
        dVarG5.f6701k = 1544;
        dVarG5.d(5, 4600551260729675819L);
        j8.d dVarG6 = bVarC.g(11, "account2Id", "AccountEntity", "account2");
        dVarG6.c(17, 5576150577810890352L);
        dVarG6.a();
        dVarG6.f6701k = 1544;
        dVarG6.d(18, 9137522967771026777L);
        j8.d dVarG7 = bVarC.g(11, "accountBookId", "AccountBookEntity", "accountBook");
        dVarG7.c(12, 2698311366946532007L);
        dVarG7.a();
        dVarG7.f6701k = 1544;
        dVarG7.d(6, 655316897011790088L);
        j8.d dVarG8 = bVarC.g(11, "shopId", "ShopEntity", "shop");
        dVarG8.c(37, 4252948427699759051L);
        dVarG8.a();
        dVarG8.f6701k = 1544;
        dVarG8.d(44, 745939435001797548L);
        j8.d dVarG9 = bVarC.g(11, "linkId", "DetailLinkEntity", "link");
        dVarG9.c(50, 8671552527147859208L);
        dVarG9.a();
        dVarG9.f6701k = 1544;
        dVarG9.d(53, 3040366452980226324L);
        j8.d dVarG10 = bVarC.g(11, "locationId", "LocationEntity", "location");
        dVarG10.c(51, 8410476908655956553L);
        dVarG10.a();
        dVarG10.f6701k = 1544;
        dVarG10.d(54, 7306173949134609793L);
        bVarC.h(1840270202017877473L, 1, 7, "members", 6711906191062480628L);
        bVarC.h(8219026893402253740L, 5, 26, "tags", 4766479297615064941L);
        bVarC.b();
    }

    public static void d(j8.f fVar) {
        j8.b bVarC = fVar.c("ImportTypeMapEntity");
        bVarC.e(24, 3800283853666657408L);
        bVarC.f(5, 1436202959827116414L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 2079041044748810030L);
        dVarG.b(1);
        bVarC.g(9, "text", null, null).c(2, 3151526289806993542L);
        bVarC.g(6, "bookId", null, null).c(4, 4566346951449307140L);
        bVarC.g(5, "detailType", null, null).c(5, 1436202959827116414L);
        j8.d dVarG2 = bVarC.g(11, "itemTypeId", "ItemTypeEntity", "itemType");
        dVarG2.c(3, 7650531254996142854L);
        dVarG2.a();
        dVarG2.f6701k = 1544;
        dVarG2.d(32, 1086460813053107295L);
        bVarC.b();
    }

    public static void e(j8.f fVar) {
        j8.b bVarC = fVar.c("ItemTypeAccountMapEntity");
        bVarC.e(22, 8732871461434186158L);
        bVarC.f(3, 6677379322133086864L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 2827884628920830307L);
        dVarG.b(129);
        j8.d dVarG2 = bVarC.g(11, "accountId", "AccountEntity", "account");
        dVarG2.c(3, 6677379322133086864L);
        dVarG2.a();
        dVarG2.f6701k = 1544;
        dVarG2.d(29, 7768552966828737480L);
        bVarC.b();
    }

    public static void f(j8.f fVar) {
        j8.b bVarC = fVar.c("ItemTypeEntity");
        bVarC.e(13, 8552623574151560204L);
        bVarC.f(13, 1622550678116187518L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 5366956120986744006L);
        dVarG.b(1);
        bVarC.g(9, "name", null, null).c(2, 1470522764402109609L);
        bVarC.g(6, "useCount", null, null).c(3, 6255973533446286496L);
        bVarC.g(5, "detailType", null, null).c(7, 554326745426016531L);
        bVarC.g(1, "isDelete", null, null).c(8, 458214546206186236L);
        bVarC.g(6, "order", null, null).c(9, 4453379991310956931L);
        bVarC.g(6, "bookId", null, null).c(10, 4065553581196032416L);
        bVarC.g(9, "icon", null, null).c(11, 2462327603377650116L);
        bVarC.g(5, "tint", null, null).c(12, 7214036801281104530L);
        bVarC.g(6, "commonlyOrder", null, null).c(13, 1622550678116187518L);
        j8.d dVarG2 = bVarC.g(11, "typeId", "TypeEntity", "type");
        dVarG2.c(5, 6100994270046554272L);
        dVarG2.a();
        dVarG2.f6701k = 1544;
        dVarG2.d(15, 1425580884588472155L);
        bVarC.b();
    }

    public static void g(j8.f fVar) {
        j8.b bVarC = fVar.c("ItemTypeMemberMapEntity");
        bVarC.e(25, 6147978149916983705L);
        bVarC.f(1, 32879471066182247L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 32879471066182247L);
        dVarG.b(129);
        bVarC.h(7181407031110646725L, 4, 7, "members", 6711906191062480628L);
        bVarC.b();
    }

    public static void h(j8.f fVar) {
        j8.b bVarC = fVar.c("ItemTypeShopMapEntity");
        bVarC.e(43, 8344691559744749984L);
        bVarC.f(2, 18239090187486849L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 4839346676116877218L);
        dVarG.b(129);
        j8.d dVarG2 = bVarC.g(11, "shopId", "ShopEntity", "shop");
        dVarG2.c(2, 18239090187486849L);
        dVarG2.a();
        dVarG2.f6701k = 1544;
        dVarG2.d(48, 6976428695111145499L);
        bVarC.b();
    }

    public static void i(j8.f fVar) {
        j8.b bVarC = fVar.c("LocationEntity");
        bVarC.e(55, 8548196686709344582L);
        bVarC.f(5, 7487943047594227724L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 7400617122043524089L);
        dVarG.b(1);
        bVarC.g(8, "latitude", null, null).c(2, 6460913170474911472L);
        bVarC.g(8, "longitude", null, null).c(3, 4622802337813396387L);
        bVarC.g(9, "address", null, null).c(4, 8405407970254911823L);
        bVarC.g(9, "addressDetail", null, null).c(5, 7487943047594227724L);
        bVarC.b();
    }

    public static void j(j8.f fVar) {
        j8.b bVarC = fVar.c("MemberEntity");
        bVarC.e(7, 6711906191062480628L);
        bVarC.f(10, 1715755103190511776L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 5437676737594371759L);
        dVarG.b(1);
        bVarC.g(9, "name", null, null).c(2, 1690702158698512642L);
        bVarC.g(1, "isDelete", null, null).c(6, 2744028876214769318L);
        bVarC.g(1, "isDefault", null, null).c(7, 87117967744724078L);
        bVarC.g(6, "order", null, null).c(8, 7047907379542657725L);
        bVarC.g(9, "icon", null, null).c(9, 7240040571693026013L);
        bVarC.g(6, "bookId", null, null).c(10, 1715755103190511776L);
        bVarC.b();
    }

    public static void k(j8.f fVar) {
        j8.b bVarC = fVar.c("PraiseEntity");
        bVarC.e(49, 5356343355591931819L);
        bVarC.f(6, 3093091923138327884L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 9070285095243359344L);
        dVarG.b(1);
        bVarC.g(9, "device", null, null).c(2, 2956007916906279865L);
        bVarC.g(1, "praise", null, null).c(3, 2403941279005600166L);
        bVarC.g(10, "date", null, null).c(5, 3159381852618253511L);
        bVarC.g(5, "count", null, null).c(6, 3093091923138327884L);
        bVarC.b();
    }

    public static void l(j8.f fVar) {
        j8.b bVarC = fVar.c("SearchHistoryEntity");
        bVarC.e(27, 5310404997503591734L);
        bVarC.f(5, 3089228853102206565L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 1611568156911156752L);
        dVarG.b(1);
        bVarC.g(6, "bookId", null, null).c(2, 403671532060564263L);
        bVarC.g(9, "text", null, null).c(3, 2931282490834730216L);
        bVarC.g(9, "filter", null, null).c(4, 7206834545200239674L);
        bVarC.g(6, "order", null, null).c(5, 3089228853102206565L);
        bVarC.b();
    }

    public static void m(j8.f fVar) {
        j8.b bVarC = fVar.c("ShopEntity");
        bVarC.e(36, 7798185417772968438L);
        bVarC.f(7, 8192610480667790376L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 6487553594361926254L);
        dVarG.b(1);
        bVarC.g(6, "bookId", null, null).c(5, 3538214776781257148L);
        bVarC.g(9, "name", null, null).c(2, 8393761757624737435L);
        bVarC.g(1, "isDelete", null, null).c(3, 1788447848074731444L);
        bVarC.g(6, "order", null, null).c(4, 7329003726555576291L);
        bVarC.g(9, "icon", null, null).c(6, 8393188316824187901L);
        j8.d dVarG2 = bVarC.g(11, "groupId", "ShopGroupEntity", "group");
        dVarG2.c(7, 8192610480667790376L);
        dVarG2.a();
        dVarG2.f6701k = 1544;
        dVarG2.d(49, 7119528044366906366L);
        bVarC.b();
    }

    public static void n(j8.f fVar) {
        j8.b bVarC = fVar.c("ShopGroupEntity");
        bVarC.e(45, 2297633626917183508L);
        bVarC.f(5, 338413934819068773L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 297852097772133048L);
        dVarG.b(1);
        bVarC.g(9, "name", null, null).c(2, 8714481540535346196L);
        bVarC.g(1, "isDelete", null, null).c(3, 3300021092538495147L);
        bVarC.g(6, "bookId", null, null).c(4, 4640481702577623771L);
        bVarC.g(6, "order", null, null).c(5, 338413934819068773L);
        bVarC.b();
    }

    public static void o(j8.f fVar) {
        j8.b bVarC = fVar.c("SmsEntity");
        bVarC.e(30, 6583818460674511282L);
        bVarC.f(6, 325184701722323846L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 3797911271496741125L);
        dVarG.b(1);
        bVarC.g(9, "content", null, null).c(2, 1152990936823914607L);
        bVarC.g(1, "read", null, null).c(4, 5846360370559934052L);
        bVarC.g(6, "time", null, null).c(6, 325184701722323846L);
        bVarC.b();
    }

    public static void p(j8.f fVar) {
        j8.b bVarC = fVar.c("TagEntity");
        bVarC.e(26, 4766479297615064941L);
        bVarC.f(9, 1062389547323845976L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 5171232589096602142L);
        dVarG.b(1);
        bVarC.g(9, "name", null, null).c(2, 7680934385933902035L);
        bVarC.g(1, "isDelete", null, null).c(3, 7898570844653058712L);
        bVarC.g(6, "bookId", null, null).c(4, 4806562039718073736L);
        bVarC.g(6, "order", null, null).c(5, 7837601529327280050L);
        bVarC.g(5, "color", null, null).c(6, 7851561693509158330L);
        bVarC.g(1, "isMark", null, null).c(8, 5979348281639601169L);
        bVarC.g(6, "markOrder", null, null).c(9, 1062389547323845976L);
        j8.d dVarG2 = bVarC.g(11, "groupId", "TagGroupEntity", "group");
        dVarG2.c(7, 2184449283196850837L);
        dVarG2.a();
        dVarG2.f6701k = 1544;
        dVarG2.d(47, 4293042393976894452L);
        bVarC.b();
    }

    public static void q(j8.f fVar) {
        j8.b bVarC = fVar.c("TagGroupEntity");
        bVarC.e(42, 6994658569493894281L);
        bVarC.f(6, 3828235125273194587L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 7786251028072215587L);
        dVarG.b(1);
        bVarC.g(9, "name", null, null).c(2, 51125733909083752L);
        bVarC.g(1, "isDelete", null, null).c(3, 2682874395111175066L);
        bVarC.g(6, "bookId", null, null).c(4, 6738828532980221139L);
        bVarC.g(6, "order", null, null).c(5, 402877754357732652L);
        bVarC.h(8415416939935592505L, 15, 26, "tags", 4766479297615064941L);
        bVarC.b();
    }

    public static void r(j8.f fVar) {
        j8.b bVarC = fVar.c("TemplateEntity");
        bVarC.e(32, 2249306406944282161L);
        bVarC.f(24, 635925858254156807L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 1026717002056695087L);
        dVarG.b(1);
        bVarC.g(1, "isAuto", null, null).c(2, 1474346764398053404L);
        bVarC.g(9, "name", null, null).c(3, 7629372660721254855L);
        bVarC.g(6, "bookId", null, null).c(21, 1786450563647374162L);
        bVarC.g(6, "order", null, null).c(4, 8565054376923353952L);
        bVarC.g(5, "detailType", null, null).c(5, 4501700075309959743L);
        bVarC.g(5, "currency", null, null).c(7, 3997258249342476701L);
        bVarC.g(8, "currencyAmount", null, null).c(8, 5629378381044593327L);
        bVarC.g(1, "isReimbursement", null, null).c(9, 7443504379859828109L);
        bVarC.g(5, "bx", null, null).c(10, 8584672640556880326L);
        bVarC.g(9, "remark", null, null).c(11, 5793732230733884502L);
        bVarC.g(1, "isPre", null, null).c(12, 863727722024530628L);
        bVarC.g(8, "handingFeeAmount", null, null).c(18, 8309907605378608628L);
        bVarC.g(1, "outIncludeHandlingFee", null, null).c(19, 6066877788878613076L);
        bVarC.g(8, "interest", null, null).c(20, 8831449996997630768L);
        bVarC.g(1, "isNotInclude", null, null).c(22, 4391116617067302456L);
        bVarC.g(8, "preferentialAmount", null, null).c(24, 635925858254156807L);
        j8.d dVarG2 = bVarC.g(11, "itemTypeId", "ItemTypeEntity", "itemType");
        dVarG2.c(14, 6356666484855562320L);
        dVarG2.a();
        dVarG2.f6701k = 1544;
        dVarG2.d(39, 1498396665426310385L);
        j8.d dVarG3 = bVarC.g(11, "accountId", "AccountEntity", "account");
        dVarG3.c(15, 5385232857157984269L);
        dVarG3.a();
        dVarG3.f6701k = 1544;
        dVarG3.d(40, 1217047538399097220L);
        j8.d dVarG4 = bVarC.g(11, "account2Id", "AccountEntity", "account2");
        dVarG4.c(16, 19337016879471304L);
        dVarG4.a();
        dVarG4.f6701k = 1544;
        dVarG4.d(41, 3792201171595858843L);
        j8.d dVarG5 = bVarC.g(11, "shopId", "ShopEntity", "shop");
        dVarG5.c(23, 7015093011196259041L);
        dVarG5.a();
        dVarG5.f6701k = 1544;
        dVarG5.d(46, 691510717655887342L);
        bVarC.h(3628342678003174026L, 10, 7, "members", 6711906191062480628L);
        bVarC.h(7411324886876340907L, 11, 26, "tags", 4766479297615064941L);
        bVarC.b();
    }

    public static void s(j8.f fVar) {
        j8.b bVarC = fVar.c("TypeEntity");
        bVarC.e(14, 4942945811255255631L);
        bVarC.f(8, 7979425370924402172L);
        bVarC.d();
        j8.d dVarG = bVarC.g(6, "id", null, null);
        dVarG.c(1, 7996451112012404394L);
        dVarG.b(1);
        bVarC.g(9, "name", null, null).c(2, 7522958519241258291L);
        bVarC.g(9, "icon", null, null).c(4, 7501288132292095099L);
        bVarC.g(5, "tint", null, null).c(8, 7979425370924402172L);
        bVarC.g(5, "detailType", null, null).c(3, 6108651113960023635L);
        bVarC.g(1, "isDelete", null, null).c(5, 9090156626423508596L);
        bVarC.g(6, "order", null, null).c(6, 3302675299750153688L);
        bVarC.g(6, "bookId", null, null).c(7, 2308916766598357040L);
        bVarC.b();
    }

    public static String t(String str, String str2, boolean z4) {
        StringBuilder sbW = f.w(str, "=");
        if (z4) {
            try {
                sbW.append(URLEncoder.encode(str2, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
                sbW.append(str2);
            }
        } else {
            sbW.append(str2);
        }
        return sbW.toString();
    }

    public static String u(HashMap map) {
        ArrayList arrayList = new ArrayList(map.keySet());
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < arrayList.size() - 1; i10++) {
            String str = (String) arrayList.get(i10);
            sb.append(t(str, (String) map.get(str), true));
            sb.append("&");
        }
        String str2 = (String) f.d(arrayList, 1);
        sb.append(t(str2, (String) map.get(str2), true));
        return sb.toString();
    }

    public static HashMap v(String str) {
        HashMap map = new HashMap();
        map.put("app_id", com.ledger.jz.core.state.l.i());
        map.put("biz_content", "{\"out_trade_no\":\"" + str + "\"}");
        map.put("charset", "utf-8");
        map.put("method", "alipay.trade.query");
        map.put("sign_type", "RSA2");
        map.put("timestamp", o1.h.y(System.currentTimeMillis()));
        map.put(cl.f5028n, "1.0");
        return map;
    }

    public static String w(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        String str2;
        com.ledger.jz.account.vm.e.g("request: ", str);
        InputStream inputStream = null;
        String strL = null;
        inputStream = null;
        inputStream = null;
        inputStream = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.connect();
                    inputStream = httpURLConnection.getInputStream();
                    strL = L(inputStream);
                    w.I(str, strL);
                    return strL;
                } catch (Exception e2) {
                    w.x(e2.toString());
                    return strL;
                } finally {
                    com.ledger.jz.core.db.a.b(inputStream);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            } catch (Exception e10) {
                w.x(e10.toString());
                return null;
            }
        } catch (Exception e11) {
            w.x(e11.toString());
            return null;
        }
    }

    public static String z(int i10) {
        if (i10 == 2) {
            return "home17";
        }
        if (i10 == 1) {
            return "home1";
        }
        if (i10 == 3) {
            return "home4";
        }
        if (i10 == 4) {
            return "home13";
        }
        if (i10 == 5) {
            return "home8";
        }
        return i10 == 6 ? "home10" : "home0";
    }

    public abstract String[] G(Class cls);

    public abstract boolean J(Class cls);

    public abstract Method x(Class cls, Field field);

    public abstract Constructor y(Class cls);
}
