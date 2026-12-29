// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package k0;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.f;
import com.alicloud.databox.opensdk.AliyunpanException;
import com.alicloud.databox.opensdk.http.AliyunpanExceedMaxConcurrencyException;
import com.alicloud.databox.opensdk.http.AliyunpanHttpException;
import com.alicloud.databox.opensdk.http.AliyunpanUrlExpiredException;
import com.alicloud.databox.opensdk.i;
import com.alicloud.databox.opensdk.j;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.cycle.m;
import com.cxincx.jz.widget.CommonDatePickerDialog;
import com.cxincx.jz.widget.c;
import com.umeng.analytics.pro.cl;
import com.umeng.analytics.pro.ek;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.z;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;

import org.apache.log4j.spi.LocationInfo;
import org.json.JSONObject;
import t0.d;
import com.cxincx.jz.core.state.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static boolean A(long[] jArr, long j3) {
        for (long j4 : jArr) {
            if (j4 == j3) {
                return true;
            }
        }
        return false;
    }

    public static boolean B(List list) {
        return list == null || list.size() == 0;
    }

    public static boolean C(List list) {
        return !B(list);
    }

    public static boolean D(String str, ArrayList arrayList) {
        return !w(str, arrayList);
    }

    public static final void E(Object[] objArr, int i10, int i11) {
        k.e(objArr, "<this>");
        while (i10 < i11) {
            objArr[i10] = null;
            i10++;
        }
    }

    public static void F(AlertDialog alertDialog) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                alertDialog.getWindow().setType(2038);
            } else {
                alertDialog.getWindow().setType(2003);
            }
            alertDialog.show();
        } catch (Exception e2) {
            w.H(e2);
        }
    }

    public static void G(Context context, Date date, boolean z4, c cVar) {
        long jCurrentTimeMillis = date == null ? System.currentTimeMillis() : date.getTime();
        if (z4) {
            CommonDatePickerDialog.show(context, null, jCurrentTimeMillis, 0, cVar);
        } else {
            CommonDatePickerDialog.show(context, null, jCurrentTimeMillis, 2, cVar);
        }
    }

    public static long[] H(List list) {
        if (!C(list)) {
            return null;
        }
        long[] jArr = new long[list.size()];
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            jArr[i10] = ((Long) list.get(i10)).longValue();
        }
        return jArr;
    }

    public static int[] I(ArrayList arrayList) {
        if (!C(arrayList)) {
            return null;
        }
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        return iArr;
    }

    public static ArrayList J(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    public static ArrayList K(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j3 : jArr) {
            arrayList.add(Long.valueOf(j3));
        }
        return arrayList;
    }

    public static String[] L(ArrayList arrayList) {
        if (!C(arrayList)) {
            return null;
        }
        String[] strArr = new String[arrayList.size()];
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (String) arrayList.get(i10);
        }
        return strArr;
    }

    public static String a() {
        String str = new String();
        for (int i10 = 0; i10 < 58; i10 += 4) {
            StringBuilder sbV = f.v(str);
            sbV.append("idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#".charAt(i10));
            str = sbV.toString();
        }
        return str;
    }

    public static String b(String str, String str2) {
        try {
            byte[] bArrF = f(l(str), str2.getBytes(), m());
            if (bArrF == null) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer(bArrF.length * 2);
            for (byte b10 : bArrF) {
                stringBuffer.append("0123456789ABCDEF".charAt((b10 >> 4) & 15));
                stringBuffer.append("0123456789ABCDEF".charAt(b10 & ek.f5203m));
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static HashMap c(String str) {
        String[] strArrSplit = str.split(";");
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String strSubstring = str2.substring(0, str2.indexOf("={"));
            String strM = f.m(strSubstring, "={");
            map.put(strSubstring, str2.substring(strM.length() + str2.indexOf(strM), str2.lastIndexOf("}")));
        }
        return map;
    }


    

    public static byte[] f(PBEKeySpec pBEKeySpec, byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        SecretKeySpec secretKeySpec;
        try {
            secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(pBEKeySpec).getEncoded(), "AES");
        } catch (Exception _e) {
            throw new RuntimeException(_e);
        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
        byte[] salt = pBEKeySpec.getSalt();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(cipher.getOutputSize(bArr.length) + salt.length);
        byteBufferAllocate.put(salt);
        cipher.doFinal(ByteBuffer.wrap(bArr), byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    

    public static void h(HashSet hashSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashSet.add(str);
    }

    public static int[] i(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        int[] iArr = new int[jArr.length];
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = (int) jArr[i10];
        }
        return iArr;
    }

    

    public static String k(String str, String str2) {
        int i10 = 0;
        try {
            PBEKeySpec pBEKeySpecL = l(str);
            int length = str2.length() / 2;
            byte[] bArr = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 2;
                bArr[i11] = Integer.valueOf(str2.substring(i12, i12 + 2), 16).byteValue();
            }
            byte[] bArrN = n(pBEKeySpecL, bArr, m());
            if (bArrN == null) {
                throw new Exception();
            }
            String str3 = new String(bArrN);
            byte[] bytes = str3.getBytes();
            int length2 = bytes.length;
            while (i10 < length2) {
                byte b10 = bytes[i10];
                i10 = ((b10 < 0 || b10 > 31) && b10 < 127) ? i10 + 1 : 0;
                return null;
            }
            return str3;
        } catch (Exception unused) {
            return null;
        }
    }

    public static PBEKeySpec l(String str) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls;
        try {
            cls = Class.forName(new String(z.c("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        } catch (java.io.UnsupportedEncodingException _e) {
            throw new RuntimeException(_e);
        }
        Object objNewInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(objNewInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, 128);
    }

    public static byte[] m() {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i10 = 0; i10 < 48; i10 += 2) {
                sb.append("AsAgAtA5A6AdAgABABACADAfAsAdAfAsAgAaAgA3A5A6=8=0".charAt(i10));
            }
            return z.c(sb.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static byte[] n(PBEKeySpec pBEKeySpec, byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr.length <= 16) {
            return null;
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(pBEKeySpec.getPassword(), Arrays.copyOf(bArr, 16), 10, 128)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            return cipher.doFinal(bArr, 16, bArr.length - 16);
        } catch (Exception _e) {
            throw new RuntimeException(_e);
        }
    }


    public static void p(float f3, float f7, float f10) {
        if (f3 >= f7) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        }
        if (f7 >= f10) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    public static boolean q(String str, List list) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && str2.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean r(String[] strArr, List list, int i10) {
        if (list != null && !list.isEmpty() && strArr != null && strArr.length != 0) {
            for (int iMax = Math.max(i10, 0); iMax < list.size(); iMax++) {
                String str = (String) list.get(iMax);
                if (str != null) {
                    boolean allMatch = true;
                    for (String str2 : strArr) {
                        if (str2 != null && !str.contains(str2)) {
                            allMatch = false;
                            break;
                        }
                    }
                    if (allMatch) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean s(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && str2.endsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean t(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && str2.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */

    

    public static boolean w(String str, List list) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static int x(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return -1;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str2 = (String) arrayList.get(i10);
            if (str2 != null && str2.contains(str)) {
                return i10;
            }
        }
        return -1;
    }

    public static boolean y(Context context) {
        boolean z4 = true;
        if (AutoService.f2066t) {
            j7.c.a("sRunning true");
            return true;
        }
        boolean z7 = false;
        try {
            if (((ActivityManager) context.getSystemService("activity")).getRunningServiceControlPanel(new ComponentName(context.getPackageName(), AutoService.class.getCanonicalName())) != null) {
                z7 = true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (z7) {
            return z7;
        }
        j7.c.a("isAccessibilityServiceRunning old");
        try {
            if (Settings.Secure.getInt(context.getApplicationContext().getContentResolver(), "accessibility_enabled") == 1) {
                String string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services");
                TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
                simpleStringSplitter.setString(string);
                while (simpleStringSplitter.hasNext()) {
                    if (simpleStringSplitter.next().equalsIgnoreCase(context.getPackageName() + "/" + AutoService.class.getCanonicalName())) {
                    }
                }
                z4 = z7;
            } else {
                z4 = z7;
            }
            return z4;
        } catch (Exception e5) {
            e5.printStackTrace();
            return z7;
        }
    }

    public static boolean z(int[] iArr, int i10) {
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }
}
