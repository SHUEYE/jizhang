// Modified for source publication: local configuration and missing-configuration handling.
package com.ledger.jz.core.state;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.detail.scheme.SchemeActivity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.hjq.toast.Toaster;
import com.ledger.jz.core.util.DeviceUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.Mac;
import kotlin.reflect.w;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f9475a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f9476b = -1;


    public static void B(byte[] bArr, int i10) {
        bArr[0] = (byte) i10;
        bArr[1] = (byte) (i10 >> 8);
        bArr[2] = (byte) (i10 >> 16);
        bArr[3] = (byte) (i10 >> 24);
        for (int i11 = 4; i11 <= 15; i11++) {
            bArr[i11] = 0;
        }
    }

    public static void C() {
        f9476b = System.currentTimeMillis();
    }

    public static int[] a(int i10) {
        int[] iArr = new int[6];
        float f3 = 0.5f;
        float f7 = 0.5f / 5;
        for (int i11 = 5; i11 >= 0; i11--) {
            iArr[i11] = (Math.min(255, Math.max(0, (int) (255.0f * f3))) << 24) + (16777215 & i10);
            f3 -= f7;
        }
        return iArr;
    }

    public static File b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            if (file.isDirectory()) {
                file.mkdirs();
                return file;
            }
            String str2 = Environment.getExternalStorageDirectory().getPath() + "/";
            if (!TextUtils.isEmpty(str)) {
                String parent = new File(str).getParent();
                if (!TextUtils.isEmpty(parent)) {
                    String strM = androidx.appcompat.app.f.m(parent, "/");
                    if (!s(strM)) {
                        b(strM);
                    }
                    File file2 = new File(strM);
                    try {
                        if (file2.exists() && !file2.getPath().equals("") && !file2.getPath().equals("/")) {
                            str2 = strM;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (new File(str2).exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return null;
                }
            } else {
                if (!new File(str2).mkdirs()) {
                    return null;
                }
                try {
                    file.createNewFile();
                } catch (IOException e5) {
                    e5.printStackTrace();
                    return null;
                }
            }
        }
        return file;
    }

    public static void d(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    d(file2);
                }
            }
            file.delete();
        }
    }

    public static void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f(new File(str));
    }

    public static boolean f(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        return file.delete();
    }


    public static k9.a h(byte[] bArr, AesKeyStrength aesKeyStrength) throws ZipException {
        int keyLength = aesKeyStrength.getKeyLength();
        byte[] bArr2 = new byte[keyLength];
        int i10 = 0;
        System.arraycopy(bArr, 0, bArr2, 0, keyLength);
        k9.a aVar = new k9.a();
        aVar.f7202b = null;
        int i11 = keyLength / 4;
        if ((i11 != 4 && i11 != 6 && i11 != 8) || i11 * 4 != keyLength) {
            throw new ZipException("invalid key length (not 128/192/256)");
        }
        aVar.f7201a = i11 + 6;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11 + 7, 4);
        int i12 = 0;
        while (i10 < keyLength) {
            iArr[i12 >> 2][i12 & 3] = (bArr2[i10] & 255) | ((bArr2[i10 + 1] & 255) << 8) | ((bArr2[i10 + 2] & 255) << 16) | (bArr2[i10 + 3] << 24);
            i10 += 4;
            i12++;
        }
        int i13 = (aVar.f7201a + 1) << 2;
        for (int i14 = i11; i14 < i13; i14++) {
            int i15 = i14 - 1;
            int iC = iArr[i15 >> 2][i15 & 3];
            int i16 = i14 % i11;
            if (i16 == 0) {
                iC = k9.a.c(k9.a.b(iC, 8)) ^ k9.a.f7199h[(i14 / i11) - 1];
            } else if (i11 > 6 && i16 == 4) {
                iC = k9.a.c(iC);
            }
            int i17 = i14 - i11;
            iArr[i14 >> 2][i14 & 3] = iC ^ iArr[i17 >> 2][i17 & 3];
        }
        aVar.f7202b = iArr;
        return aVar;
    }

    public static String safeSub(String s, int start) {
        if (s == null || start >= s.length()) {
            return "";
        }
        return s.substring(Math.max(0, start));
    }

    public static String safeSub(String s, int start, int end) {
        if (s == null || start >= s.length() || end <= start) {
            return "";
        }
        return s.substring(Math.max(0, start), Math.min(end, s.length()));
    }

    public static String i() {
        return safeSub(u(10), 0, 12) + "5099";
    }

    public static String j() {
        return safeSub(u(11), 10) + "29Vikb1mYP63/4lO9aCq8nXw/4OpQt9jX91iUmx7FVKFoif";
    }

    public static String k() {
        return safeSub(u(12), 10) + "NQyVeHCndrpk0/2z81859jUzwIDAQAB";
    }

    public static String l() {
        String androidId = DeviceUtil.getAndroidId(BaseApplication.f1092a);
        if (TextUtils.isEmpty(androidId)) {
            w.K("device key empty");
            return m();
        }
        if (androidId.length() == 16) {
            return androidId;
        }
        if (androidId.length() > 16) {
            return androidId.substring(0, 16);
        }
        StringBuilder sb = new StringBuilder(androidId);
        for (int length = androidId.length(); length < 16; length++) {
            sb.append(length % 10);
        }
        return sb.toString();
    }

    public static String m() {
        return safeSub(u(3), 2) + "w@";
    }

    public static String n() {
        return safeSub(u(5), 1, 15) + "_Y";
    }

    public static int o() {
        if (f9475a == -1) {
            f9475a = AppConfigEntity.b("calendar_heat_map", 0);
        }
        return f9475a;
    }

    public static String p() {
        return safeSub(u(20), 0, 6) + "3903";
    }

    public static void q(SchemeActivity schemeActivity, Uri uri) {
        w.E("handle: " + uri);
        String path = uri.getPath();
        if ("/create".equals(path)) {
            n3.a aVar = new n3.a(schemeActivity, uri);
            com.ledger.jz.core.util.g.a(new c1.a(aVar, new String[]{aVar.e("type", "支出"), aVar.e("time", o1.h.y(System.currentTimeMillis())), aVar.e("parent", ""), aVar.e("child", ""), aVar.e("amount", "0"), aVar.e("account", ""), aVar.e("account2", ""), "", aVar.e("remark", ""), "", aVar.e("member", ""), aVar.e("tag", ""), aVar.e("currency", ""), aVar.e("shop", "")}, aVar.e("book", null), 5));
        } else if ("/dialog".equals(path)) {
            if (!k0.a.y(schemeActivity)) {
                Toaster.show(com.ledger.jz.R.string.scheme_dialog_auto_not_run);
                return;
            }
            ConfigEntity configEntityS = d.s();
            int i10 = configEntityS.usc + 1;
            configEntityS.usc = i10;
            if (i10 <= s5.a.r()) {
                com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
            }
            Intent intent = new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.SCHEME"));
            intent.putExtra("init", uri);
            schemeActivity.sendBroadcast(intent);
        }
    }

    public static boolean r(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() || !r(file2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    // RECOVERY_MANUAL_t
    // Recovered from classes4.dex / x9/l.smali:t()Z.
    // Names follow JADX 1.5.7: f9476b = smali l.b; o1.a.f7875i = smali o1.a.i.
    // Verified restoration copied from java-methods/x9/l.java; raw DEX member names.
    // Restoration source copied from java-methods/x9/l.java; raw DEX member names. See current build validation report.
    public static boolean t() {
    if (TextUtils.isEmpty(d.n()) && !(o1.a.f7875i && d.F)) {
        return false;
    }
    if (f9476b < 0) {
        return true;
    }
    return Math.abs(System.currentTimeMillis() - f9476b) > 3600000L;
}
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public static String u(int i10) {
        String charsString;
        BaseApplication baseApplication = BaseApplication.f1092a;
        try {
            android.content.pm.PackageInfo pi = baseApplication.getPackageManager().getPackageInfo(baseApplication.getPackageName(), 64);
            charsString = (pi != null && pi.signatures != null && pi.signatures.length > 0) ? pi.signatures[0].toCharsString() : null;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            charsString = null;
        }
        "308202bb308201a3a0030201020204607d5316300d06092a864886f70d01010b0500300d310b300906035504071302786d3020170d3231303730353038343535365a180f33303139313130363038343535365a300d310b300906035504071302786d30820122300d06092a864886f70d01010105000382010f003082010a0282010100b8fa9a390665754ba15957a07dcab016c1d2efef4d25790127226bbedea1be9cc8cca16041676631e4944ade4a9fd998f862b8b8e3943dc4af6b3f0f04cb982c0c7c68f069d8cf63110232d9bf681665a3a88c32e49fe93adb8d45bee17b08daee68ffbb0c17055e2856d3b1d62a88606c9a1708ae811cc0c6879df5472b16cba7f57f17fb97739aa395fd75fa01e2274021979adcec3ae17652677bb3bfbc43445c82f6a6920ad1425c33af80c1dc2b94afe2d6b1a5e3d35e0441508856f71fdcad6d99b5f4b72e296468ac0a4bfe922309c8963fcc2e77018d608acb77e75cb329ecc521235f2031691eb8e1045a84b0cb437a1483535647f1ef779f6002a90203010001a321301f301d0603551d0e04160414b0e58231ef6d9c343ce4af581785c08cfb837bbb300d06092a864886f70d01010b0500038201010022b7bfad34d967658d67d2ec0cb97a673fb5eba2c4f19127cf2064494b29b1db52952d503fec9005d40cf6a15ddb3f339498e988821a7f9dbdc3094af8d51da0224a788c5f39015d1fd5d38a415f1a5a6fb03e3a4e0552063bc6b15a6366f1d59a9de7f3949513c3f16990dc23e1520bc39aa85cf078632f14112f53e3311b2f56144daf005f69c69d0cadbe997eed4f7856b9ff2689ca42174305b1e2429dbdb64eba68fdcc5b9f6cc885431984b3976b598768bad5e693238d67254536d513cc78351e1208b7f18c2a5d88b7a4b7d25aad0f53b956be4835ef75b3d2c6f8902fc40aaf8cb571f8ce316e8e07031a8bcb93cce3b6d08d9ba6cb7433fdb67a84".equals(charsString);
        if (i10 == 0) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_0;
        }
        if (i10 == 1) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_1;
        }
        if (i10 == 2) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_2;
        }
        if (i10 == 3) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_3;
        }
        if (i10 == 4) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_4;
        }
        if (i10 == 5) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_5;
        }
        if (i10 == 6) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_6;
        }
        if (i10 == 7) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_7;
        }
        if (i10 == 8) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_8;
        }
        if (i10 == 9) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_9;
        }
        if (i10 == 10) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_10;
        }
        if (i10 == 11) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_11;
        }
        if (i10 == 12) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_12;
        }
        if (i10 == 13) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_13;
        }
        if (i10 == 14) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_14;
        }
        if (i10 == 20) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_20;
        }
        if (i10 == 21) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_21;
        }
        if (i10 == 22) {
            return com.ledger.jz.BuildConfig.LEGACY_SLOT_22;
        }
        return i10 == 23 ? com.ledger.jz.BuildConfig.LEGACY_SLOT_23 : com.ledger.jz.BuildConfig.LEGACY_SLOT_DEFAULT;
    }

    public static int v(double d, double[] dArr, int[] iArr) {
        for (int i10 = 0; i10 < dArr.length - 1; i10++) {
            if (d >= dArr[i10]) {
                int i11 = i10 + 1;
                if (d < dArr[i11]) {
                    return iArr[i11];
                }
            }
        }
        return iArr[iArr.length - 1];
    }




}
