// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package h1;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.app.f;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.account.vm.b;
import com.ledger.jz.account.vm.e;
import com.ledger.jz.account.w;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.vm.j;
import com.ledger.jz.setting.cycle.m;
import com.ledger.jz.widget.g;
import com.ledger.jz.widget.k;
import com.ledger.jz.widget.o;
import com.ledger.jz.widget.p;
import com.ledger.jz.widget.q;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.cl;
import j7.d;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Cipher;
import kotlin.collections.c0;
import kotlin.collections.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f6315b = "";
    public static String c = "";
    public static String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f6316e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f6317f = null;
    public static String g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDENksAVqDoz5SMCZq0bsZwE+I3NjrANyTTwUVSf1+ec1PfPB4tiocEpYJFCYju9MIbawR8ivECbUWjpffZq5QllJg+19CB7V5rYGcEnb/M7CS3lFF2sNcRFJUtXUUAqyR3/l7PmpxTwObZ4DLG258dhE2vFlVGXjnuLs+FI2hg4QIDAQAB";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f6318h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6319a;

    /* JADX DEBUG: Marked for inline */
    
    public /* synthetic */ a(int i10) {
        this.f6319a = i10;
    }

    public static File a() {
        StringBuilder sb = new StringBuilder();
        sb.append(BaseApplication.f1092a.getCacheDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("images");
        sb.append(str);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdir();
        }
        return new File(file, p());
    }


    public static synchronized void g(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        k(arrayList);
    }


    public static synchronized void i(String str, String str2, String str3) {
        f6315b = str;
        c = str2;
        d = str3;
    }

    public static synchronized void j(Throwable th) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        } else {
            string = "";
        }
        arrayList.add(string);
        k(arrayList);
    }

    public static synchronized void k(ArrayList arrayList) {
        try {
            if (!b.c(c) && !b.c(d)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(d);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    stringBuffer.append(", " + ((String) it.next()));
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f6315b);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f6315b, c);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileWriter fileWriter = ((long) stringBuffer.length()) + file2.length() <= 51200 ? new FileWriter(file2, true) : new FileWriter(file2);
                    fileWriter.write(stringBuffer.toString());
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean l(d dVar) {
        List list = (List) ((Map) dVar.f6679b).get("msp-gzip");
        return Boolean.valueOf(list == null ? null : TextUtils.join(",", list)).booleanValue();
    }


    public static String p() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".jpg";
    }

    public static Object q(Application application, String str, String str2, Object obj) {
        if (obj == null) {
            obj = "";
        }
        SharedPreferences sharedPreferences = application.getSharedPreferences(str, 0);
        if (obj instanceof String) {
            return sharedPreferences.getString(str2, (String) obj);
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(sharedPreferences.getInt(str2, ((Integer) obj).intValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str2, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(sharedPreferences.getFloat(str2, ((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(sharedPreferences.getLong(str2, ((Long) obj).longValue()));
        }
        return obj instanceof Double ? Double.valueOf(Double.parseDouble(sharedPreferences.getString(str2, obj.toString()))) : obj;
    }

    public static String r(String str) {
        if (f6317f == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(BaseApplication.f1092a.getFilesDir().getPath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append("images");
            sb.append(str2);
            f6317f = sb.toString();
        }
        return f.q(new StringBuilder(), f6317f, str);
    }



    public static boolean u(String[] strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(t(str))) {
                return true;
            }
        }
        return false;
    }

    public static void v(XXBaseActivity xXBaseActivity, int i10, int i11, Intent intent, q qVar, int i12, int i13, Bitmap.CompressFormat compressFormat, boolean z4, int i14, j jVar) {
        if (i11 == -1) {
            if (i10 == 5001 && f6316e != null) {
                j7.c.a("take photo success:" + f6316e);
                xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.loading);
                new o(compressFormat, i12, i13, qVar, xXBaseActivity).f(new Void[0]);
                return;
            }
            if (i10 != 5002 || intent == null) {
                return;
            }
            if (z4 && intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.loading);
                new p(clipData, i14, compressFormat, i12, i13, jVar, qVar, xXBaseActivity).f(new Void[0]);
                return;
            }
            String strP;
            try {
                strP = com.ledger.jz.core.state.d.p(BaseApplication.f1092a, intent.getData());
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
            e.g("alarm success:", strP);
            if (strP == null) {
                Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
            } else {
                xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.loading);
                new k(compressFormat, i12, i13, strP, jVar, qVar, xXBaseActivity).f(new Void[0]);
            }
        }
    }

    public static void w(Activity activity, boolean z4) {
        if (XXPermissions.isGranted(activity, Permission.MANAGE_EXTERNAL_STORAGE)) {
            c0.i(activity, z4);
        } else {
            com.ledger.jz.widget.dialog.d.g(activity, com.ledger.jz.R.string.permission_tip_title, com.ledger.jz.R.string.detail_photo_permission_tip, com.ledger.jz.R.string.tip_confirm, new w(activity, z4, 4));
        }
    }

    public static void x(Application application, String str, String str2, Object obj) {
        if (obj == null) {
            obj = "";
        }
        SharedPreferences.Editor editorEdit = application.getSharedPreferences(str, 0).edit();
        if (obj instanceof String) {
            editorEdit.putString(str2, (String) obj);
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str2, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(str2, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str2, ((Long) obj).longValue());
        } else {
            editorEdit.putString(str2, obj.toString());
        }
        editorEdit.apply();
    }

    public static void y(Application application, String str, String str2) {
        SharedPreferences.Editor editorEdit = application.getSharedPreferences(str, 0).edit();
        editorEdit.remove(str2);
        editorEdit.apply();
    }

    public static void z(Activity activity) {
        if (!XXPermissions.isGranted(activity, Permission.CAMERA) && f1.b.p()) {
            com.ledger.jz.widget.dialog.d.g(activity, com.ledger.jz.R.string.permission_tip_title, com.ledger.jz.R.string.setting_camera_permission_tip, com.ledger.jz.R.string.tip_confirm, new com.ledger.jz.widget.l(activity, 1));
        } else {
            f6316e = null;
            XXPermissions.with(activity).permission(Permission.CAMERA).request(new g(1, activity));
        }
    }

    

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:177:0x024c */
    /* JADX WARN: Code duplicated, block: B:104:0x025f  */
    /* JADX WARN: Code duplicated, block: B:110:0x029b A[Catch: all -> 0x02b0, Exception -> 0x02b3, TryCatch #5 {Exception -> 0x02b3, blocks: (B:108:0x028b, B:110:0x029b, B:112:0x02a6, B:113:0x02aa), top: B:189:0x028b }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02a6 A[Catch: all -> 0x02b0, Exception -> 0x02b3, TryCatch #5 {Exception -> 0x02b3, blocks: (B:108:0x028b, B:110:0x029b, B:112:0x02a6, B:113:0x02aa), top: B:189:0x028b }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:137:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f9 A[Catch: JSONException -> 0x0318, TryCatch #30 {JSONException -> 0x0318, blocks: (B:140:0x02e7, B:143:0x02f9, B:145:0x030a), top: B:221:0x02e7 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x030a A[Catch: JSONException -> 0x0318, TRY_LEAVE, TryCatch #30 {JSONException -> 0x0318, blocks: (B:140:0x02e7, B:143:0x02f9, B:145:0x030a), top: B:221:0x02e7 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x030f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0326  */
    /* JADX WARN: Code duplicated, block: B:194:0x0322 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x02c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x033c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0337 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x02e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0243 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v79, types: [byte[]] */

    

    public HashMap e(boolean z4, String str) {
        switch (this.f6319a) {
            case 2:
                HashMap map = new HashMap();
                map.put("des-mode", "CBC");
                return map;
            case 3:
                HashMap map2 = new HashMap();
                map2.put("msp-gzip", String.valueOf(z4));
                map2.put("content-type", "application/octet-stream");
                map2.put("des-mode", "CBC");
                return map2;
            case 4:
                return new HashMap();
            default:
                HashMap map3 = new HashMap();
                map3.put("msp-gzip", String.valueOf(z4));
                map3.put("Operation-Type", "alipay.msp.cashier.dispatch.bytes");
                map3.put("content-type", "application/octet-stream");
                map3.put("Version", "2.0");
                map3.put("AppId", "TAOBAO");
                String strF = "";
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split("&");
                    if (strArrSplit.length != 0) {
                        String strN = null;
                        String strN2 = null;
                        String strN3 = null;
                        String strN4 = null;
                        for (String str2 : strArrSplit) {
                            if (TextUtils.isEmpty(strN)) {
                                strN = !str2.contains("biz_type") ? null : kotlin.reflect.w.n(str2);
                            }
                            if (TextUtils.isEmpty(strN2)) {
                                strN2 = !str2.contains("biz_no") ? null : kotlin.reflect.w.n(str2);
                            }
                            if (TextUtils.isEmpty(strN3)) {
                                strN3 = (!str2.contains("trade_no") || str2.startsWith("out_trade_no")) ? null : kotlin.reflect.w.n(str2);
                            }
                            if (TextUtils.isEmpty(strN4)) {
                                strN4 = !str2.contains("app_userid") ? null : kotlin.reflect.w.n(str2);
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        if (!TextUtils.isEmpty(strN)) {
                            sb.append("biz_type=" + strN + ";");
                        }
                        if (!TextUtils.isEmpty(strN2)) {
                            sb.append("biz_no=" + strN2 + ";");
                        }
                        if (!TextUtils.isEmpty(strN3)) {
                            sb.append("trade_no=" + strN3 + ";");
                        }
                        if (!TextUtils.isEmpty(strN4)) {
                            sb.append("app_userid=" + strN4 + ";");
                        }
                        String string = sb.toString();
                        strF = string.endsWith(";") ? f.f(1, 0, string) : string;
                    }
                }
                map3.put("Msp-Param", strF);
                map3.put("des-mode", "CBC");
                return map3;
        }
    }


    

    public static String t(String str) {
        if (str == null || str.isEmpty()) return "";
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String val = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
            if (val != null) return val;
        } catch (Exception ignored) {}
        return "";
    }

}
