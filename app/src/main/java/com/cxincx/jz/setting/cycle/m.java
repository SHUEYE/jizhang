package com.cxincx.jz.setting.cycle;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.exifinterface.media.ExifInterface;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailLinkEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.bv;
import com.cxincx.jz.core.util.DeviceUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import org.apache.log4j.Level;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f2183a;

    public static void A(Date date, Date date2) {
        if (date == null || date2 == null || date.getTime() <= date2.getTime()) {
            return;
        }
        long time = date2.getTime();
        date2.setTime(n(date).getTime());
        date.setTime(o(new Date(time)).getTime());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[Catch: all -> 0x0044, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x002f, B:23:0x0041), top: B:30:0x0006 }] */
    public static String a(String str, String str2) throws Throwable {
        Throwable th;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                File file = new File(str, str2);
                if (!file.exists()) {
                    return null;
                }
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    } catch (IOException unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return sb.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader == null) {
                            throw th;
                        }
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (Throwable unused2) {
                            throw th;
                        }
                    }
                }
                bufferedReader2.close();
                return sb.toString();
            } catch (Throwable unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
        if (bufferedReader != null) {
            bufferedReader.close();
        }
        return sb.toString();
    }

    public static JSONObject b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            JSONObject[] jSONObjectArr = {jSONObject, jSONObject2};
            for (int i10 = 0; i10 < 2; i10++) {
                JSONObject jSONObject4 = jSONObjectArr[i10];
                if (jSONObject4 != null) {
                    Iterator<String> itKeys = jSONObject4.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject3.put(next, jSONObject4.get(next));
                    }
                }
            }
        } catch (JSONException e2) {
            f1.b.d(e2);
        }
        return jSONObject3;
    }

    public static void c(Context context, String str, HashMap map) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        if (editorEdit != null) {
            for (Object obj : map.keySet()) {
                String str2 = (String) obj;
                editorEdit.putString(str2, (String) map.get(str2));
            }
            editorEdit.commit();
        }
    }

    public static void d(JSONObject jSONObject, String str, Boolean bool) throws JSONException {
        if (bool == null) {
            jSONObject.remove(str);
        } else {
            jSONObject.put(str, bool);
        }
    }

    public static byte[] e(Cipher cipher, String str) {
        SecureRandom secureRandom = new SecureRandom();
        int blockSize = cipher.getBlockSize();
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(secureRandom.nextDouble());
        }
        int i10 = blockSize * 2;
        byte[] bArr = new byte[i10];
        byte[] bArr2 = new byte[blockSize];
        secureRandom.nextBytes(bArr2);
        for (int i11 = 1; i11 < i10; i11++) {
            byte bCodePointAt = (byte) (str.codePointAt(i11 % str.length()) & 127);
            bArr[i11] = bCodePointAt;
            if (i11 >= blockSize) {
                bArr[i11] = (byte) (bArr[0] & bCodePointAt);
            }
        }
        System.arraycopy(bArr, blockSize, bArr2, 0, blockSize);
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00db, code lost:
    
        if (r7 != 4) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    // RECOVERY_MANUAL_f
    // Recovered from classes3.dex / com/cxincx/jz/setting/cycle/m.smali:f([B)[B.
    // JADX 1.5.7 field b1.a.f237b is smali field b1.a.b (the original decode table).
    // Verified restoration copied from java-methods/com/cxincx/jz/setting/cycle/m.java; raw DEX member names.
    // Restoration source copied from java-methods/com/cxincx/jz/setting/cycle/m.java; raw DEX member names. See current build validation report.
    public static byte[] f(byte[] input) {
    int length = input.length;
    int capacity = length * 3 / 4;
    byte[] output = new byte[capacity];
    int[] decode = b1.a.f237b;
    int position = 0;
    int state = 0;
    int value = 0;
    int written = 0;

    while (position < length) {
        // Preserve the original four-character fast path and byte-write order.
        if (state == 0) {
            while (position + 4 <= length) {
                value = (decode[input[position] & 255] << 18)
                        | (decode[input[position + 1] & 255] << 12)
                        | (decode[input[position + 2] & 255] << 6)
                        | decode[input[position + 3] & 255];
                if (value < 0) break;
                output[written + 2] = (byte) value;
                output[written + 1] = (byte) (value >> 8);
                output[written] = (byte) (value >> 16);
                written += 3;
                position += 4;
            }
            if (position >= length) break;
        }

        int digit = decode[input[position++] & 255];
        switch (state) {
            case 0:
                if (digit >= 0) {
                    value = digit;
                    state = 1;
                } else if (digit != -1) {
                    throw new IllegalArgumentException("bad base-64");
                }
                break;
            case 1:
                if (digit >= 0) {
                    value = (value << 6) | digit;
                    state = 2;
                } else if (digit != -1) {
                    throw new IllegalArgumentException("bad base-64");
                }
                break;
            case 2:
                if (digit >= 0) {
                    value = (value << 6) | digit;
                    state = 3;
                } else if (digit == -2) {
                    output[written++] = (byte) (value >> 4);
                    state = 4; // A second '=' is still required.
                } else if (digit != -1) {
                    throw new IllegalArgumentException("bad base-64");
                }
                break;
            case 3:
                if (digit >= 0) {
                    value = (value << 6) | digit;
                    output[written + 2] = (byte) value;
                    output[written + 1] = (byte) (value >> 8);
                    output[written] = (byte) (value >> 16);
                    written += 3;
                    state = 0;
                } else if (digit == -2) {
                    output[written + 1] = (byte) (value >> 2);
                    output[written] = (byte) (value >> 10);
                    written += 2;
                    state = 5;
                } else if (digit != -1) {
                    throw new IllegalArgumentException("bad base-64");
                }
                break;
            case 4:
                if (digit == -2) {
                    state = 5;
                } else if (digit != -1) {
                    throw new IllegalArgumentException("bad base-64");
                }
                break;
            case 5:
                if (digit != -1) {
                    throw new IllegalArgumentException("bad base-64");
                }
                break;
        }
    }

    switch (state) {
        case 1:
        case 4:
            throw new IllegalArgumentException("bad base-64");
        case 2:
            output[written++] = (byte) (value >> 4);
            break;
        case 3:
            output[written] = (byte) (value >> 10);
            output[written + 1] = (byte) (value >> 2);
            written += 2;
            break;
    }
    if (written == capacity) return output;
    byte[] result = new byte[written];
    System.arraycopy(output, 0, result, 0, written);
    return result;
}
    public static Date g(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(2, -5);
        return calendar.getTime();
    }

    public static byte[] h(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = b1.a.c;
        int i10 = (length / 3) * 4;
        if (length % 3 > 0) {
            i10 += 4;
        }
        byte[] bArr3 = new byte[i10];
        int i11 = 0;
        int i12 = -1;
        int i13 = 0;
        while (true) {
            int i14 = i11 + 3;
            if (i14 > length) {
                break;
            }
            int i15 = (bArr[i11 + 2] & 255) | ((bArr[i11] & 255) << 16) | ((bArr[i11 + 1] & 255) << 8);
            bArr3[i13] = bArr2[(i15 >> 18) & 63];
            bArr3[i13 + 1] = bArr2[(i15 >> 12) & 63];
            bArr3[i13 + 2] = bArr2[(i15 >> 6) & 63];
            bArr3[i13 + 3] = bArr2[i15 & 63];
            int i16 = i13 + 4;
            i12--;
            if (i12 == 0) {
                i13 += 5;
                bArr3[i16] = 10;
                i12 = 19;
            } else {
                i13 = i16;
            }
            i11 = i14;
        }
        if (i11 == length - 1) {
            int i17 = (bArr[i11] & 255) << 4;
            bArr3[i13] = bArr2[(i17 >> 6) & 63];
            bArr3[i13 + 1] = bArr2[i17 & 63];
            bArr3[i13 + 2] = 61;
            bArr3[i13 + 3] = 61;
            return bArr3;
        }
        if (i11 == length - 2) {
            int i18 = ((bArr[i11 + 1] & 255) << 2) | ((bArr[i11] & 255) << 10);
            bArr3[i13] = bArr2[(i18 >> 12) & 63];
            bArr3[i13 + 1] = bArr2[(i18 >> 6) & 63];
            bArr3[i13 + 2] = bArr2[i18 & 63];
            bArr3[i13 + 3] = 61;
        }
        return bArr3;
    }

    public static String i(byte[] bArr) {
        try {
            return new String(h(bArr), "US-ASCII");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    public static int j(Date date, Date date2) {
        if (date == null || date2 == null) {
            return 1;
        }
        return (int) Math.ceil((Math.abs(o(date2).getTime() - o(date).getTime()) / 8.64E7f) + 1.0f);
    }

    public static boolean k(CycleEntity cycleEntity, boolean z4, boolean z7) {
        j7.c.a("start cycle execute " + cycleEntity.data);
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        com.cxincx.jz.core.db.h.I(new com.cxincx.jz.setting.auto.billparser.d(z4, cycleEntity, zArr, zArr2));
        if (zArr2[0] && z7) {
            j7.c.a("cycle execute update DetailEntity success");
            com.cxincx.jz.core.db.m.h();
        }
        if (zArr[0]) {
            j7.c.a("cycle execute update CycleEntity success");
            if (z7) {
                da.e.b().e(new o4.a());
            }
            if (z4 && cycleEntity.i()) {
                Toaster.show(cycleEntity.f() ? com.cxincx.jz.R.string.cycle_stop_installment : com.cxincx.jz.R.string.cycle_stop);
            }
        }
        return zArr2[0];
    }

    public static long l(long j3, String str) {
        long j4;
        long time;
        boolean z4;
        long j9 = 0L;
        long timeInMillis;
        String str2;
        Date dateL;
        long j10 = 0;
        if (TextUtils.isEmpty(str)) {
            return j3 > 0 ? j3 : System.currentTimeMillis();
        }
        String str3 = "";
        String strReplace = str.replace(" ", "").replace(".", "-");
        char[] charArray = strReplace.toCharArray();
        boolean z7 = false;
        int i10 = 0;
        while (true) {
            j4 = j10;
            if (i10 >= charArray.length) {
                i10 = -1;
                break;
            }
            if (Character.isDigit(charArray[i10])) {
                break;
            }
            i10++;
            j10 = j4;
        }
        if (i10 > 0) {
            strReplace = strReplace.substring(i10);
        }
        if (strReplace.length() == 8 && Pattern.compile("[0-9]*").matcher(strReplace).matches()) {
            if (strReplace.startsWith(ExifInterface.GPS_MEASUREMENT_2D)) {
                dateL = o1.h.l(strReplace, "yyyyMMdd");
                z4 = true;
            } else {
                dateL = o1.h.l(s("yyyy") + strReplace, "yyyyMMddHHmm");
                z4 = false;
            }
            time = dateL != null ? dateL.getTime() : j4;
        } else {
            time = j4;
            z4 = true;
        }
        if (time == j4) {
            try {
                String strReplace2 = strReplace.replace(",", "").replace("号", "日");
                String str4 = "yyyy-MM-dd";
                if (strReplace2.contains("日")) {
                    str3 = "yyyy年MM月dd日";
                    String[] strArrSplit = strReplace2.split("日");
                    String strTrim = strArrSplit[0].trim();
                    if (!strTrim.contains("月")) {
                        strTrim = s("MM") + "月" + strTrim;
                    }
                    if (strTrim.contains("年")) {
                        if (strTrim.indexOf("年") == 2) {
                            strTrim = s("yyyy").substring(0, 2) + strTrim;
                        }
                        z7 = z4;
                    } else {
                        try {
                            strTrim = s("yyyy") + "年" + strTrim;
                        } catch (Throwable unused) {
                            j9 = j3;
                            z4 = z7;
                        }
                    }
                    if (strArrSplit.length > 1) {
                        str2 = strTrim + "日" + strArrSplit[1];
                    } else {
                        str2 = strTrim + "日";
                    }
                    strReplace2 = str2;
                } else {
                    if (strReplace2.contains("-")) {
                        str3 = "yyyy-MM-dd";
                        if (strReplace2.split("-").length == 2) {
                            strReplace2 = s("yyyy-") + strReplace2;
                        }
                    } else if (strReplace2.contains("/")) {
                        String[] strArrSplit2 = strReplace2.split("/");
                        if (strArrSplit2.length < 3 || strArrSplit2[0].length() != 2) {
                            str3 = "yyyy/MM/dd";
                            if (strArrSplit2.length == 2) {
                                strReplace2 = s("yyyy/") + strReplace2;
                            }
                        } else {
                            str3 = "dd/MM/yyyy";
                        }
                    }
                    z7 = z4;
                }
                if (str3.contains("dd")) {
                    str4 = str3;
                } else {
                    strReplace2 = s("yyyy-MM-dd ") + strReplace2;
                }
                if (strReplace2.contains(":")) {
                    String[] strArrSplit3 = strReplace2.split(":");
                    if (strArrSplit3.length == 3) {
                        str4 = str4 + "HH:mm:ss";
                    } else if (strArrSplit3.length == 2) {
                        str4 = str4 + "HH:mm";
                    }
                } else {
                    if (strReplace2.contains("时")) {
                        str4 = str4 + "HH时";
                    } else if (strReplace2.contains("点")) {
                        str4 = str4 + "HH点";
                    }
                    if (strReplace2.contains("分")) {
                        str4 = str4 + "mm分";
                    }
                    if (strReplace2.contains("秒")) {
                        str4 = str4 + "ss秒";
                    }
                }
                Date dateL2 = o1.h.l(strReplace2, str4);
                time = dateL2 == null ? j3 : dateL2.getTime();
                z4 = z7;
                j9 = time;
            } catch (Throwable unused2) {
                z7 = z4;
            }
        } else {
            j9 = time;
        }
        if (j9 == j4) {
            return j3 > j4 ? j3 : System.currentTimeMillis();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j9);
        if (calendar.get(11) == 0 && calendar.get(12) == 0 && calendar.get(13) == 0) {
            Calendar calendar2 = Calendar.getInstance();
            if (j3 > j4) {
                calendar2.setTimeInMillis(j3);
            }
            calendar.set(11, calendar2.get(11));
            calendar.set(12, calendar2.get(12));
            calendar.set(13, calendar2.get(13));
            timeInMillis = calendar.getTimeInMillis();
        } else {
            timeInMillis = j9;
        }
        if (z4 || timeInMillis <= System.currentTimeMillis() + 86400000) {
            return timeInMillis;
        }
        calendar.add(1, -1);
        return calendar.getTimeInMillis();
    }

    public static long m() throws Throwable {
        long date;
        if (!DeviceUtil.isOnline(BaseApplication.f1092a)) {
            kotlin.reflect.w.x("getCurrentNetworkTime isOnline false");
            return System.currentTimeMillis();
        }
        String[] strArr = {"http://www.baidu.com", "http://www.taobao.com", "http://www.qq.com", "http://www.microsoft.com"};
        HttpURLConnection httpURLConnection = null;
        int i10 = 0;
        while (true) {
            date = 0;
            if (i10 >= 4) {
                break;
            }
            String str = strArr[i10];
            kotlin.reflect.w.E("getCurrentNetworkTime request " + str);
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection2.setRequestMethod("HEAD");
                    httpURLConnection2.setConnectTimeout(Level.TRACE_INT);
                    httpURLConnection2.setReadTimeout(Level.TRACE_INT);
                    date = httpURLConnection2.getDate();
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Exception unused) {
                    }
                    httpURLConnection = httpURLConnection2;
                } catch (Exception unused2) {
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused3) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused5) {
            }
            if (date > 1784107449536L) {
                break;
            }
            kotlin.reflect.w.x(str + " getCurrentNetworkTime failure");
            i10++;
        }
        if (date > 1784107449536L) {
            kotlin.reflect.w.E("getCurrentNetworkTime success " + o1.h.y(date));
            return date;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        kotlin.reflect.w.x("getCurrentNetworkTime failure " + o1.h.y(jCurrentTimeMillis));
        return jCurrentTimeMillis;
    }

    public static Date n(Date date) {
        return p(date, Boolean.FALSE).getTime();
    }

    public static Date o(Date date) {
        return p(date, Boolean.TRUE).getTime();
    }

    public static Calendar p(Date date, Boolean bool) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        if (bool.booleanValue()) {
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar;
        }
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar;
    }

    public static Date q(Calendar calendar) {
        calendar.set(5, calendar.getActualMaximum(5));
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime();
    }

    public static Date r(Calendar calendar) {
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime();
    }

    public static String s(String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date());
    }

    public static Date t(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i10 = calendar.get(7);
        if (i10 == 1) {
            i10 += 7;
        }
        calendar.add(5, 2 - i10);
        return o(calendar.getTime());
    }

    public static Date u(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(2, 11);
        calendar.set(5, calendar.getActualMaximum(5));
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime();
    }

    public static Date v(Calendar calendar) {
        calendar.set(2, 0);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime();
    }

    public static void w(Activity activity) {
        HashMap map = new HashMap();
        map.put("app_id", com.cxincx.jz.core.state.l.i());
        map.put("pid", com.cxincx.jz.core.state.l.safeSub(com.cxincx.jz.core.state.l.u(14), 0, 12) + "0384");
        map.put("apiname", "com.alipay.account.auth");
        map.put("methodname", "alipay.open.auth.sdk.code.get");
        map.put("app_name", "mc");
        map.put("biz_type", "openservice");
        map.put("product_id", "APP_FAST_LOGIN");
        map.put("scope", "kuaijie");
        map.put("target_id", "jz");
        map.put("auth_type", "AUTHACCOUNT");
        map.put("sign_type", "RSA2");
        com.cxincx.jz.core.util.g.a(new o1.c(9, activity, androidx.appcompat.app.f.n(h4.b.u(map), "&", h4.b.H(map, com.cxincx.jz.core.state.l.j())), false));
    }

    public static void x(double d, String str, DetailEntity detailEntity, boolean z4) {
        DetailLinkEntity detailLinkEntity;
        if (z4) {
            detailLinkEntity = new DetailLinkEntity();
            detailLinkEntity.name = "关联明细";
            com.cxincx.jz.core.db.h.n(DetailLinkEntity.class).j(detailLinkEntity);
            detailEntity.link.setTarget(detailLinkEntity);
            com.cxincx.jz.core.db.h.n(DetailEntity.class).j(detailEntity);
        } else {
            detailLinkEntity = null;
        }
        DetailEntity detailEntity2 = new DetailEntity();
        detailEntity2.link.setTarget(detailLinkEntity);
        detailEntity2.detailType = 0;
        detailEntity2.remark = str;
        ItemTypeEntity itemTypeEntityL = com.cxincx.jz.core.db.q.L(0, detailEntity.accountBook.getTarget().id);
        detailEntity2.itemType.setTarget(itemTypeEntityL);
        detailEntity2.type.setTarget(itemTypeEntityL.type.getTarget());
        detailEntity2.account.setTarget(detailEntity.account.getTarget());
        detailEntity2.C(Math.abs(d), detailEntity.currency);
        detailEntity2.members.addAll(detailEntity.members);
        detailEntity2.time = new Date(detailEntity.time.getTime());
        detailEntity2.from = 3;
        detailEntity2.cycleId = detailEntity.cycleId;
        detailEntity2.installment = detailEntity.installment;
        detailEntity2.accountBook.setTarget(detailEntity.accountBook.getTarget());
        detailEntity2.tags.addAll(detailEntity.tags);
        detailEntity2.currencyRate = -1.0f;
        detailEntity2.A();
    }

    public static void y() {
        ArrayList arrayList;
        synchronized (m.class) {
            try {
                ArrayList<CycleEntity> arrayListG = com.cxincx.jz.core.db.h.n(CycleEntity.class).g();
                ArrayList arrayList2 = new ArrayList();
                for (CycleEntity cycleEntity : arrayListG) {
                    if (!cycleEntity.i()) {
                        arrayList2.add(cycleEntity);
                    }
                }
                if (k0.a.C(arrayList2)) {
                    if (o1.a.f7875i) {
                        arrayList = arrayList2;
                    } else {
                        int iQ = s5.a.q(1, -1);
                        arrayList = new ArrayList(iQ);
                        for (int i10 = 0; i10 < arrayList2.size() && i10 < iQ; i10++) {
                            arrayList.add((CycleEntity) arrayList2.get(i10));
                        }
                    }
                    Collections.sort(arrayList, new com.airbnb.lottie.parser.moshi.c(7));
                    o1.a.t();
                    boolean zK = false;
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        try {
                            zK |= k((CycleEntity) arrayList2.get(i11), false, false);
                        } catch (Exception e2) {
                            d3.b.f(e2);
                        }
                    }
                    if (zK) {
                        com.cxincx.jz.core.db.m.h();
                    }
                    da.e.b().e(new o4.a());
                    o1.a.c = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void z(Context context, double d, double d7, com.cxincx.jz.detail.widget.p pVar) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        View viewInflate = LayoutInflater.from(context).inflate(com.cxincx.jz.R.layout.detail_preferential_dialog, (ViewGroup) null);
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(com.cxincx.jz.R.id.edt);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(com.cxincx.jz.R.id.layout);
        String string = context.getString(com.cxincx.jz.R.string.detail_create_preferential_msg2);
        if (com.cxincx.jz.core.state.d.b("preferential_dialog_type", false)) {
            textInputLayout.setHint(com.cxincx.jz.R.string.detail_create_preferential_msg2);
            materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.detail_create_preferential_title2);
        } else {
            textInputLayout.setHint(com.cxincx.jz.R.string.detail_create_preferential_msg);
            materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.detail_create_preferential_title);
        }
        textInputEditText.addTextChangedListener(new com.cxincx.jz.detail.widget.g(textInputLayout, context, string, d));
        if (com.cxincx.jz.core.state.d.b("preferential_dialog_type", false)) {
            if (d7 > 0.0d) {
                textInputEditText.setText(com.cxincx.jz.utils.b.i(d + d7));
                textInputEditText.setSelection(textInputEditText.getText().length());
            } else {
                textInputEditText.setText("");
            }
        } else if (d7 > 0.0d) {
            textInputEditText.setText(com.cxincx.jz.utils.b.i(d7));
            textInputEditText.setSelection(textInputEditText.getText().length());
        } else {
            textInputEditText.setText("");
        }
        textInputEditText.setSelectAllOnFocus(true);
        kotlin.collections.z.p(textInputEditText, context, 200, false);
        materialAlertDialogBuilder.setView(viewInflate);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(4, textInputEditText, context));
        materialAlertDialogBuilder.setNeutralButton(com.cxincx.jz.R.string.action_toggle, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        if (context instanceof Activity) {
            alertDialogCreate.show();
        } else {
            k0.a.F(alertDialogCreate);
        }
        alertDialogCreate.getButton(-3).setOnClickListener(new com.cxincx.jz.detail.widget.n(textInputLayout, alertDialogCreate, textInputEditText, 1));
        alertDialogCreate.getButton(-1).setOnClickListener(new com.cxincx.jz.detail.widget.o(textInputEditText, d, textInputLayout, context, pVar, alertDialogCreate));
    }
}
