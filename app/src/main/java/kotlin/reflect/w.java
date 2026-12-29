// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package kotlin.reflect;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Environment;
import android.os.HandlerThread;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import b9.b;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.DetailAmountPasteViewBinding;
import com.cxincx.jz.entity.j0;
import com.umeng.analytics.pro.ek;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f7271a = {"10.1.5.1013151", "10.1.5.1013148"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f7272b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '+', '/'};
    public static boolean c;

    public static String A(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
    }

    public static final String B(long j3) {
        String str;
        if (j3 <= -999500000) {
            str = ((j3 - ((long) 500000000)) / ((long) 1000000000)) + " s ";
        } else if (j3 <= -999500) {
            str = ((j3 - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j3 <= 0) {
            str = ((j3 - ((long) CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION)) / ((long) 1000)) + " µs";
        } else if (j3 < 999500) {
            str = ((j3 + ((long) CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION)) / ((long) 1000)) + " µs";
        } else if (j3 < 999500000) {
            str = ((j3 + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j3 + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static String C(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            if (bArrDigest.length <= 16) {
                return g(bArrDigest);
            }
            byte[] bArr = new byte[16];
            System.arraycopy(bArrDigest, 0, bArr, 0, 16);
            return g(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static String D(String str) {
        try {
            Uri uri = Uri.parse(str);
            return uri.getAuthority() + uri.getPath();
        } catch (Throwable th) {
            f1.b.d(th);
            return "-";
        }
    }

    public static void E(String str) {
        j7.c.f6677a.q(4, str, new Object[0]);
    }

    public static void F(boolean z4, boolean z7) {
        int i10 = 0;
        c = z4;
        ((ArrayList) j7.c.f6677a.c).clear();
        j7.e eVar = new j7.e();
        eVar.f6680a = 0;
        eVar.f6681b = false;
        eVar.d = "CXINCX_LOG";
        if (eVar.c == null) {
            eVar.c = new j0(27);
        }
        j7.e eVar2 = new j7.e();
        eVar2.f6680a = eVar.f6680a;
        eVar2.f6681b = eVar.f6681b;
        eVar2.c = eVar.c;
        eVar2.d = eVar.d;
        ((ArrayList) j7.c.f6677a.c).add(new com.cxincx.jz.core.util.e(i10, eVar2));
    }


    public static void H(Exception exc) {
        j7.c.f6677a.q(5, String.valueOf(exc), new Object[0]);
    }

    public static void I(String str, String str2) {
        j7.c.a(str);
        j7.d dVar = j7.c.f6677a;
        dVar.getClass();
        if (str2 == null || str2.length() == 0) {
            dVar.n("Empty/Null json content");
            return;
        }
        try {
            String strTrim = str2.trim();
            if (strTrim.startsWith("{")) {
                dVar.n(new JSONObject(strTrim).toString(2));
            } else if (strTrim.startsWith("[")) {
                dVar.n(new JSONArray(strTrim).toString(2));
            } else {
                dVar.q(6, "Invalid Json", new Object[0]);
            }
        } catch (JSONException unused) {
            dVar.q(6, "Invalid Json", new Object[0]);
        }
    }

    public static void J(View view, String str, v2.a aVar) {
        DetailAmountPasteViewBinding detailAmountPasteViewBindingInflate = DetailAmountPasteViewBinding.inflate(LayoutInflater.from(view.getContext()));
        PopupWindow popupWindow = new PopupWindow(detailAmountPasteViewBindingInflate.getRoot());
        popupWindow.setHeight(f1.b.j(BaseApplication.f1092a, 64.0f));
        popupWindow.setTouchable(true);
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setWidth(f1.b.j(BaseApplication.f1092a, 140.0f));
        detailAmountPasteViewBindingInflate.tvCopy.setOnClickListener(new c4.a(19, popupWindow, str));
        detailAmountPasteViewBindingInflate.tvPaste.setOnClickListener(new c4.a(popupWindow, aVar, view));
        popupWindow.showAsDropDown(view, 0, -f1.b.j(BaseApplication.f1092a, 4.0f), 5);
    }

    public static void K(String str) {
        j7.c.f6677a.q(5, str, new Object[0]);
    }

    public static void L(String str, String str2) {
        j7.c.b(str).q(5, str2, new Object[0]);
    }


    public static String b(int i10) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            int iNextInt = random.nextInt(3);
            if (iNextInt == 0) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
            } else if (iNextInt == 1) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
            } else if (iNextInt == 2) {
                sb.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb.toString();
    }


    public static String d(File file) throws NoSuchAlgorithmException, IOException {
        int i10;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i11);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b10 : bArrDigest) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String e(String str, String str2, String str3) {
        try {
            int iIndexOf = str3.indexOf(str) + str.length();
            if (iIndexOf <= str.length()) {
                return "";
            }
            int iIndexOf2 = !TextUtils.isEmpty(str2) ? str3.indexOf(str2, iIndexOf) : 0;
            return iIndexOf2 < 1 ? str3.substring(iIndexOf) : str3.substring(iIndexOf, iIndexOf2);
        } catch (Throwable unused) {
            return "";
        }
    }

    

    public static String g(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            sb.append(Character.forDigit((b10 & 240) >> 4, 16));
            sb.append(Character.forDigit(b10 & ek.f5203m, 16));
        }
        return sb.toString();
    }

    



    



    public static String n(String str) {
        String[] strArrSplit = str.split("=");
        if (strArrSplit.length <= 1) {
            return null;
        }
        String str2 = strArrSplit[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    public static HashMap o(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            int iIndexOf = str2.indexOf("=", 1);
            if (-1 != iIndexOf) {
                map.put(str2.substring(0, iIndexOf), URLDecoder.decode(str2.substring(iIndexOf + 1)));
            }
        }
        return map;
    }

    

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: b9.b */
    /* JADX WARN: Multi-variable type inference failed */

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: b9.c */
    /* JADX WARN: Multi-variable type inference failed */

    public static void s(String str) {
        j7.c.a(str);
    }

    public static void t(String str, String str2) {
        j7.c.b(str).n(str2);
    }

    public static int u(String str) {
        return 0;
    }

    public static String v() {
        String strSubstring = "Unavailable";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(line);
                if (matcher.matches() && matcher.groupCount() >= 4) {
                    strSubstring = matcher.group(1) + "\n" + matcher.group(2) + " " + matcher.group(3) + "\n" + matcher.group(4);
                }
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (IOException unused) {
        }
        int iIndexOf = strSubstring.indexOf("-");
        if (iIndexOf != -1) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        int iIndexOf2 = strSubstring.indexOf("\n");
        if (iIndexOf2 != -1) {
            strSubstring = strSubstring.substring(0, iIndexOf2);
        }
        return androidx.appcompat.app.f.C("Linux ", strSubstring);
    }

    

    public static void x(String str) {
        j7.c.f6677a.q(6, str, new Object[0]);
    }

    public static void y(String str, String str2) {
        j7.c.b(str).q(6, str2, new Object[0]);
    }

    public static void z(XxActivity xxActivity) {
        if (com.cxincx.jz.core.state.d.b("open_sms_clip", false)) {
            com.cxincx.jz.core.util.i.m().postDelayed(new a8.c(2, xxActivity), 1000L);
        }
    }
}
