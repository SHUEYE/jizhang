package b7;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String[] f272a = {"ro.vivo.product.version", "ro.vivo.default.version", "ro.vivo.build.version.incremental", "ro.vivo.product.version.incremental", "ro.vivo.build.version", "ro.vivo.system.product.version", "ro.build.software.version"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f273b = {"msc.config.magic.version", "ro.build.version.magic"};
    public static String[] c = {"ro.product.anco.devicetype", "ro.product.os.dist.anco.apiversion", "ro.product.os.dist.anco.releasetype"};
    public static String[] d = {"ro.honor.build.display.id", "persist.sys.hiview.base_version", "ro.comp.hl.product_base_version", "ro.build.display.id"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String[] f274e = {"ro.huawei.build.display.id", "ro.comp.hl.product_base_version", "persist.sys.hiview.base_version", "hw_sc.build.platform.version"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String[] f275f = {"ro.build.ohos.devicetype", "persist.sys.ohos.osd.cloud.switch"};
    public static String[] g = {"ro.flyme.published", "ro.flyme.version.id"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String[] f276h = {"ro.smartisan.sa", "ro.smartisan.version"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String[] f277i = {"ro.letv.release.version", "ro.letv.release.version_date", "ro.product.letv_model", "ro.product.letv_name", "sys.letv.fmodelaid", "persist.sys.leui.bootreason", "ro.config.leui_ringtone_slot2", "ro.leui_oem_unlock_enable"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String[] f278j = {"ro.config.lgsi.fp.incremental", "ro.config.lgsi.os.version"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String[] f279k = {"ro.com.zui.version", "ro.zui.version.status", "ro.zui.hardware.displayid", "persist.radio.zui.feature", "ro.config.zuisdk.enabled"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f281m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f282n;

    static {
        String strT;
        String[] strArr = {"ro.miui.ui.version.name", "ro.miui.ui.version.code"};
        String[] strArr2 = {"ro.build.version.oplusrom", "ro.build.version.opporom"};
        if (h1.a.u(new String[]{"ro.mi.os.version.name", "ro.mi.os.version.code", "ro.mi.os.version.incremental"})) {
            f280l = -1248529104;
            f281m = "HyperOS";
            f282n = d("ro.mi.os.version.incremental");
        } else if (h1.a.u(strArr)) {
            f280l = 2366768;
            f281m = "MIUI";
            f282n = d("ro.build.version.incremental");
        }
        if (f281m == null) {
            String strT2 = h1.a.t("ro.build.version.realmeui");
            if (TextUtils.isEmpty(strT2)) {
                int i10 = 0;
                while (true) {
                    if (i10 >= 2) {
                        strT = "";
                        break;
                    }
                    strT = h1.a.t(strArr2[i10]);
                    if (!strT.isEmpty()) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (!TextUtils.isEmpty(strT)) {
                    f280l = -1680767897;
                    f281m = "ColorOS";
                    f282n = e(strT);
                }
            } else {
                f280l = -859411254;
                f281m = "realmeUI";
                f282n = e(strT2);
            }
        }
        if (f281m == null) {
            String strT3 = h1.a.t("ro.vivo.os.build.display.id");
            if (!TextUtils.isEmpty(strT3)) {
                if (strT3.toLowerCase().contains("origin")) {
                    f280l = 1443687338;
                    f281m = "OriginOS";
                    f282n = d(f272a);
                } else if (strT3.toLowerCase().contains("funtouch")) {
                    f280l = -294058204;
                    f281m = "FuntouchOS";
                    f282n = d("ro.vivo.os.build.display.id");
                }
            }
        }
        if (f281m == null && h1.a.u(f273b)) {
            f280l = -1801284559;
            f281m = "MagicOS";
            f282n = d(d);
        }
        if (f281m == null && h1.a.u(c)) {
            f280l = -1214041693;
            f281m = "HarmonyOS NEXT ZhuoYiTong";
            f282n = "";
        }
        if (f281m == null && h1.a.u(f275f)) {
            f280l = 1583864138;
            f281m = "HarmonyOS";
            f282n = d(f274e);
        }
        if (f281m == null) {
            String strT4 = h1.a.t("ro.build.version.emui");
            if (!TextUtils.isEmpty(strT4) && strT4.toLowerCase().contains("emotionui")) {
                f280l = 2132284;
                f281m = "EMUI";
                f282n = e(strT4);
            }
        }
        if (f281m == null) {
            String strT5 = h1.a.t("ro.build.version.oneui");
            if (!TextUtils.isEmpty(strT5)) {
                f280l = 76334938;
                f281m = "OneUI";
                if (strT5.matches("\\d+")) {
                    try {
                        f282n = f(Integer.parseInt(strT5));
                    } catch (Exception unused) {
                    }
                } else if (strT5.matches("\\d+(?:\\.\\d+)+")) {
                    f282n = strT5;
                }
            }
            if (f281m == null || TextUtils.isEmpty(f282n)) {
                try {
                    Field declaredField = Build.VERSION.class.getDeclaredField("SEM_PLATFORM_INT");
                    declaredField.setAccessible(true);
                    int i11 = declaredField.getInt(null);
                    f280l = 76334938;
                    f281m = "OneUI";
                    if (i11 >= 90000) {
                        f282n = f(i11 - 90000);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        if (f281m == null) {
            String strT6 = h1.a.t("ro.oxygen.version");
            if (!TextUtils.isEmpty(strT6)) {
                f280l = -1363277916;
                f281m = "OxygenOS";
                f282n = e(strT6);
            }
        }
        if (f281m == null) {
            String strT7 = h1.a.t("ro.rom.version");
            if (!TextUtils.isEmpty(strT7)) {
                f280l = 2195534;
                f281m = "H2OS";
                f282n = e(strT7);
            }
        }
        if (f281m == null && h1.a.u(g)) {
            f280l = 67983659;
            f281m = "Flyme";
            f282n = d("ro.build.display.id");
        }
        if (f281m == null && !TextUtils.isEmpty(h1.a.t("ro.build.MiFavor_version"))) {
            String strT8 = h1.a.t("ro.build.display.id");
            if (!TextUtils.isEmpty(strT8)) {
                String lowerCase = strT8.toLowerCase();
                if (lowerCase.contains("nebulaaios")) {
                    f280l = -1668450325;
                    f281m = "NebulaAIOS";
                    f282n = e(strT8);
                } else if (lowerCase.contains("redmagicos")) {
                    f280l = -417455456;
                    f281m = "RedMagicOS";
                    f282n = e(strT8);
                } else if (lowerCase.contains("myos")) {
                    f280l = 2412720;
                    f281m = "MyOS";
                    f282n = e(strT8);
                } else if (lowerCase.contains("zte")) {
                    f280l = -203064298;
                    f281m = "MifavorUI";
                    f282n = d("ro.build.MiFavor_version");
                }
            }
        }
        if (f281m == null) {
            String strT9 = h1.a.t("ro.build.nubia.rom.name");
            if (!TextUtils.isEmpty(strT9) && strT9.toLowerCase().contains("nubiaui")) {
                f280l = -2010470489;
                f281m = "nubiaUI";
                String strD = d("ro.build.nubia.rom.code");
                f282n = strD;
                if (Build.VERSION.SDK_INT >= 27) {
                    int iA = a(Build.VERSION.RELEASE);
                    if (strD == null) {
                        strD = "";
                    }
                    if (iA - a(strD) >= 5) {
                        f280l = -417455456;
                        f281m = "RedMagicOS";
                    }
                }
            }
        }
        if (f281m == null) {
            String strT10 = h1.a.t("ro.config.lgsi.os.name");
            if (!TextUtils.isEmpty(strT10) && strT10.toLowerCase().contains("zuxos")) {
                f280l = 85736225;
                f281m = "ZUXOS";
                f282n = d(f278j);
            } else if (h1.a.u(f279k)) {
                f280l = 89198;
                f281m = "ZUI";
                f282n = d("ro.com.zui.version");
            }
        }
        if (f281m == null && !TextUtils.isEmpty(h1.a.t("ro.asus.rog"))) {
            f280l = 78153150;
            f281m = "ROGUI";
            f282n = d("ro.build.version.incremental");
        }
        if (f281m == null && h1.a.u(f276h)) {
            f280l = 1805724132;
            f281m = "SmartisanOS";
            f282n = d("ro.smartisan.version");
        }
        if (f281m == null && h1.a.u(f277i)) {
            f280l = 69017;
            f281m = "EUI";
            f282n = d("ro.letv.release.version");
        }
        if (f281m == null) {
            String strT11 = h1.a.t("ro.build.uiversion");
            if (!TextUtils.isEmpty(strT11) && strT11.toLowerCase().contains("360ui")) {
                f280l = 48757121;
                f281m = "360UI";
                f282n = e(strT11);
            }
        }
        if (f281m == null) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                Method method = cls.getMethod("getOsBrand", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(cls, null);
                if (objInvoke != null && String.valueOf(objInvoke).toLowerCase().contains("harmony")) {
                    f280l = 1583864138;
                    f281m = "HarmonyOS";
                    f282n = d(f274e);
                }
            } catch (Exception unused3) {
            }
        }
        if (f281m == null) {
            f281m = "";
        }
        if (f282n == null) {
            f282n = "";
        }
    }

    public static int a(String str) {
        if (str != null && !str.isEmpty()) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 0) {
                return -1;
            }
            try {
                return Integer.parseInt(strArrSplit[0]);
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    public static int b(String str) {
        String strGroup;
        Matcher matcher = Pattern.compile("(\\d+)").matcher(str);
        if (!matcher.find() || matcher.groupCount() <= 0 || (strGroup = matcher.group(1)) == null) {
            return 0;
        }
        try {
            return Integer.parseInt(strGroup);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String c(String str) {
        String strGroup;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Matcher matcher = Pattern.compile("(\\d+(?:\\.\\d+)+)").matcher(str);
        return (!matcher.find() || matcher.groupCount() <= 0 || (strGroup = matcher.group(1)) == null) ? "" : strGroup;
    }

    public static String d(String... strArr) {
        for (String str : strArr) {
            String strC = c(h1.a.t(str));
            if (!TextUtils.isEmpty(strC)) {
                return strC;
            }
        }
        for (String str2 : strArr) {
            int iB = b(h1.a.t(str2));
            if (iB > 0) {
                return iB + ".0";
            }
        }
        return "";
    }

    public static String e(String str) {
        String strC = c(str);
        if (!TextUtils.isEmpty(strC)) {
            return strC;
        }
        int iB = b(str);
        if (iB <= 0) {
            return "";
        }
        return iB + ".0";
    }

    public static String f(int i10) {
        int i11 = i10 / 10000;
        int i12 = i10 % 10000;
        int i13 = i10 % 100;
        if (i13 <= 0) {
            return i11 + "." + (i12 / 100);
        }
        return i11 + "." + (i12 / 100) + "." + i13;
    }
}
