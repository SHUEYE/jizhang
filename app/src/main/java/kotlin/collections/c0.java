package kotlin.collections;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.account.AccountDetailActivity;
import com.ledger.jz.base.XXBaseActivity;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.IDN;
import java.net.InetAddress;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 {

    public static String b(Context context, String str) {
        synchronized (c0.class) {
            String strK = null;
            if (context != null) {
                if (!com.ledger.jz.account.vm.b.c("vkeyid_settings") && !com.ledger.jz.account.vm.b.c(str)) {
                    try {
                        String string = context.getSharedPreferences("vkeyid_settings", 0).getString(str, "");
                        if (!com.ledger.jz.account.vm.b.c(string)) {
                            strK = k0.a.k(k0.a.a(), string);
                            return strK;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            return null;
        }
    }

    public static String c(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static void d(Context context, String str, String str2) {
        synchronized (c0.class) {
            try {
                if (com.ledger.jz.account.vm.b.c("vkeyid_settings") || com.ledger.jz.account.vm.b.c(str) || context == null) {
                    return;
                }
                try {
                    String strB = k0.a.b(k0.a.a(), str2);
                    HashMap map = new HashMap();
                    map.put(str, strB);
                    com.ledger.jz.setting.cycle.m.c(context, "vkeyid_settings", map);
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String e(String str) {
        try {
            if (com.ledger.jz.account.vm.b.c(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad A[LOOP:1: B:54:0x00a0->B:58:0x00ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x00b3 A[EDGE_INSN: B:80:0x00b3->B:59:0x00b3 BREAK  A[LOOP:1: B:54:0x00a0->B:58:0x00ad], SYNTHETIC] */
    public static final InetAddress f(int i10, int i11, String str) {
        int i12;
        int i13;
        int iQ;
        byte[] bArr = new byte[16];
        int i14 = i10;
        int i15 = 0;
        int i16 = -1;
        int i17 = -1;
        while (i14 < i11) {
            if (i15 == 16) {
                return null;
            }
            int i18 = i14 + 2;
            if (i18 <= i11 && kotlin.text.s.z(str, i14, "::", false)) {
                if (i16 != -1) {
                    return null;
                }
                i15 += 2;
                i16 = i15;
                if (i18 == i11) {
                    break;
                }
                i17 = i18;
                i12 = 0;
                i14 = i17;
                while (i14 < i11) {
                    iQ = s9.b.q(str.charAt(i14));
                    if (iQ == -1) {
                        break;
                    }
                    i12 = (i12 << 4) + iQ;
                    i14++;
                }
                i13 = i14 - i17;
                return i13 == 0 ? null : null;
            }
            if (i15 != 0) {
                if (!kotlin.text.s.z(str, i14, ":", false)) {
                    if (!kotlin.text.s.z(str, i14, ".", false)) {
                        return null;
                    }
                    int i19 = i15 - 2;
                    int i20 = i19;
                    while (i17 < i11) {
                        if (i20 == 16) {
                            return null;
                        }
                        if (i20 != i19) {
                            if (str.charAt(i17) != '.') {
                                return null;
                            }
                            i17++;
                        }
                        int i21 = 0;
                        int i22 = i17;
                        while (i22 < i11) {
                            char cCharAt = str.charAt(i22);
                            if (kotlin.jvm.internal.k.f(cCharAt, 48) < 0 || kotlin.jvm.internal.k.f(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i21 == 0 && i17 != i22) || (i21 = ((i21 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i22++;
                        }
                        if (i22 - i17 == 0) {
                            return null;
                        }
                        bArr[i20] = (byte) i21;
                        i20++;
                        i17 = i22;
                    }
                    if (i20 != i15 + 2) {
                        return null;
                    }
                    i15 += 2;
                    break;
                }
                i14++;
            }
            i17 = i14;
            i12 = 0;
            i14 = i17;
            while (i14 < i11) {
                iQ = s9.b.q(str.charAt(i14));
                if (iQ == -1) {
                    break;
                }
                i12 = (i12 << 4) + iQ;
                i14++;
            }
            i13 = i14 - i17;
            if (i13 == 0 && i13 <= 4) {
                int i23 = i15 + 1;
                bArr[i15] = (byte) (255 & (i12 >>> 8));
                i15 += 2;
                bArr[i23] = (byte) (i12 & 255);
            }
        }
        if (i15 != 16) {
            if (i16 == -1) {
                return null;
            }
            int i24 = i15 - i16;
            System.arraycopy(bArr, i16, bArr, 16 - i24, i24);
            Arrays.fill(bArr, i16, (16 - i15) + i16, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (Exception _e) {
            throw new RuntimeException(_e);
        }
    }

    public static void g(int i10, String str) {
        d3.b.b(str, "value", i10 == 0 ? "alipay" : "wx");
    }

    public static void h(Context context) {
        try {
            context.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        } catch (Exception e2) {
            try {
                context.startActivity(new Intent("android.settings.SETTINGS"));
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            e2.printStackTrace();
        }
    }

    public static void i(Activity activity, boolean z4) {
        try {
            Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z4);
            intent.setType("image/*");
            activity.startActivityForResult(intent, 5002);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void j(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void k(Context context) {
        try {
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }


    public static void m(XXBaseActivity xXBaseActivity, String str) {
        try {
            File file = new File(str);
            Intent intent = new Intent("android.intent.action.SEND");
            if (Build.VERSION.SDK_INT >= 24) {
                intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(xXBaseActivity, com.ledger.jz.BuildConfig.APPLICATION_ID + ".fileprovider", file));
            } else {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
            }
            intent.setType("image/*");
            intent.setFlags(268435456);
            intent.addFlags(1);
            xXBaseActivity.startActivity(Intent.createChooser(intent, xXBaseActivity.getString(n2.f.base_action_share)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void n(long j3, String str) {
        BaseApplication baseApplication = BaseApplication.f1092a;
        com.ledger.jz.core.util.h hVar = new com.ledger.jz.core.util.h(baseApplication, (int) (2000000 + j3), baseApplication.getString(com.ledger.jz.R.string.account_balance_tip), com.ledger.jz.R.drawable.ic_action_eco, baseApplication.getString(com.ledger.jz.R.string.account_balance_notify_title), str, false);
        Bundle bundle = new Bundle();
        bundle.putLong("init", j3);
        hVar.b(AccountDetailActivity.class, bundle);
    }

    public static Notification o() {
        BaseApplication baseApplication = BaseApplication.f1092a;
        com.ledger.jz.core.util.h hVar = new com.ledger.jz.core.util.h(baseApplication, -5, baseApplication.getString(com.ledger.jz.R.string.setting_backup_export_notify_channel), com.ledger.jz.R.drawable.ic_action_eco, baseApplication.getString(com.ledger.jz.R.string.setting_backup_exporting), null, true);
        return hVar.a(hVar.d);
    }

    public static Notification p(boolean z4) {
        BaseApplication baseApplication = BaseApplication.f1092a;
        com.ledger.jz.core.util.h hVar = new com.ledger.jz.core.util.h(baseApplication, -6, baseApplication.getString(com.ledger.jz.R.string.setting_backup_export_notify_channel), com.ledger.jz.R.drawable.ic_action_eco, baseApplication.getString(z4 ? com.ledger.jz.R.string.setting_backup_importing : com.ledger.jz.R.string.setting_backup_exporting), null, true);
        return hVar.a(hVar.d);
    }

    public static void q(Class cls, String str, String str2) {
        BaseApplication baseApplication = BaseApplication.f1092a;
        new com.ledger.jz.core.util.h(baseApplication, baseApplication.getString(com.ledger.jz.R.string.app_name), str, com.ledger.jz.R.drawable.ic_action_eco, str2).b(cls, null);
    }

}
