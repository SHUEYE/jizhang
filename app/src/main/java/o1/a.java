// Modified for source publication: local configuration and missing-configuration handling.
package o1;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.adapter.RecyclerViewItemDecoration;
import com.cxincx.jz.account.p;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.base.api.ApiModel;
import com.cxincx.jz.databinding.DialogQuickSyncBinding;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.setting.backup.manager.QuickSyncManager$Data;
import com.cxincx.jz.setting.cycle.m;
import com.cxincx.jz.widget.appwidget.AppWidget;


import com.cxincx.jz.z.vm.VipSecretModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.permissions.Permission;
import com.hjq.toast.Toaster;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import kotlin.collections.z;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;
import org.json.JSONException;
import org.json.JSONObject;
import com.cxincx.jz.core.event.u;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f7870a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f7871b;
    public static volatile boolean c;
    public static volatile long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f7872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile long f7873f;
    public static volatile boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile long f7874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f7875i;

    public static AlertDialog a(XXBaseActivity xXBaseActivity, QuickSyncManager$Data quickSyncManager$Data) {
        int i10 = 1;
        DialogQuickSyncBinding dialogQuickSyncBindingInflate = DialogQuickSyncBinding.inflate(LayoutInflater.from(xXBaseActivity));
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(xXBaseActivity);
        materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.setting_backup_quick_sync);
        if (xXBaseActivity instanceof MainActivity) {
            dialogQuickSyncBindingInflate.tvMsg.setText(xXBaseActivity.getString(com.cxincx.jz.R.string.setting_backup_quick_sync_dialog, quickSyncManager$Data.getDisplayName()));
        } else {
            dialogQuickSyncBindingInflate.tvMsg.setText(xXBaseActivity.getString(com.cxincx.jz.R.string.setting_backup_quick_sync_dialog2, quickSyncManager$Data.getDisplayName()));
        }
        materialAlertDialogBuilderA.setView((View) dialogQuickSyncBindingInflate.getRoot());
        materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) new p(dialogQuickSyncBindingInflate, xXBaseActivity, quickSyncManager$Data, 8, false));
        materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) new com.cxincx.jz.utils.c(xXBaseActivity, i10));
        materialAlertDialogBuilderA.setCancelable(false);
        return materialAlertDialogBuilderA.show();
    }

    public static synchronized boolean b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f7870a < 3000) {
            return true;
        }
        f7870a = jElapsedRealtime;
        return false;
    }


    public static boolean d(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return str.toLowerCase().contains(str2.toLowerCase());
    }

    

    public static RecyclerViewItemDecoration f(Context context, float f3) {
        Resources resources = context.getResources();
        TypedValue.applyDimension(0, 1.0f, context.getResources().getDisplayMetrics());
        return new RecyclerViewItemDecoration((int) TypedValue.applyDimension(0, f1.b.i(f3), resources.getDisplayMetrics()));
    }

    public static void forceVip() {
        f7875i = true;
    }

    public static String c(int code, String msg) {
        return code + ":" + msg;
    }

    public static String g(String str) {
        return str == null ? "" : str;
    }


    public static String h(String str) {
        String strG = t5.a.g(str);
        if (strG.length() < 10) {
            return String.valueOf(g(strG));
        }
        return strG.substring(0, 3) + strG.charAt(6) + strG.substring(strG.length() - 3);
    }

    public static String i(int i10, String str, String str2) {
        String strValueOf = i10 < 10 ? String.valueOf(i10) : String.valueOf((char) (i10 + 87));
        if (VipSecretModel.c(i10)) {
            return ExifInterface.GPS_DIRECTION_TRUE + g(str2) + h(str2) + strValueOf;
        }
        if (VipSecretModel.a(i10)) {
            return ExifInterface.GPS_DIRECTION_TRUE + g(t5.a.g(str)) + h(str2) + strValueOf;
        }
        return ExifInterface.GPS_DIRECTION_TRUE + g(str) + g(str2) + strValueOf;
    }

    public static String j() {
        return com.cxincx.jz.core.state.d.q("secret", "");
    }

    public static VipSecretModel k() {
        return (VipSecretModel) com.cxincx.jz.utils.a.b(VipSecretModel.class, c0.b.e(j(), com.cxincx.jz.core.state.l.n()));
    }

    

    public static boolean m() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0154  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    public static int n(String str, boolean z4, boolean z7) {
        boolean z10;
        boolean z11;
        String strA = null;
        VipSecretModel vipSecretModel = (VipSecretModel) com.cxincx.jz.utils.a.b(VipSecretModel.class, c0.b.e(str, com.cxincx.jz.core.state.l.n()));
        boolean z12 = true;
        if (vipSecretModel != null) {
            int i10 = vipSecretModel.type;
            if (i10 < 0 || i10 > 11) {
                return 6;
            }
            if (!TextUtils.isEmpty(vipSecretModel.f2562o) && vipSecretModel.f2562o.contains(ExifInterface.GPS_DIRECTION_TRUE)) {
                String str2 = vipSecretModel.f2562o;
                if (str2.substring(str2.indexOf(ExifInterface.GPS_DIRECTION_TRUE)).equals(i(vipSecretModel.type, vipSecretModel.f2564u, vipSecretModel.d))) {
                    if (VipSecretModel.c(vipSecretModel.type)) {
                        String strK = t0.c.k();
                        if (!t0.c.p(strK)) {
                            if (z7) {
                                return 12;
                            }
                            try { return x(vipSecretModel, z4); } catch (Throwable _t) { throw new RuntimeException(_t); }
                        }
                        if (TextUtils.isEmpty(vipSecretModel.d) || !vipSecretModel.d.equals(strK)) {
                            return 10;
                        }
                        try { return x(vipSecretModel, z4); } catch (Throwable _t) { throw new RuntimeException(_t); }
                    }
                    if (VipSecretModel.a(vipSecretModel.type)) {
                        i4.d dVar = new i4.d();
                        if (!dVar.a()) {
                            return 9;
                        }
                        if (TextUtils.isEmpty(vipSecretModel.f2564u) || !vipSecretModel.f2564u.equals(dVar.e()) || TextUtils.isEmpty(vipSecretModel.d) || !vipSecretModel.d.equals(dVar.g())) {
                            return 10;
                        }
                        try { return x(vipSecretModel, z4); } catch (Throwable _t) { throw new RuntimeException(_t); }
                    }
                    if (TextUtils.isEmpty(vipSecretModel.d)) {
                        z10 = false;
                    } else {
                        HashSet hashSet = new HashSet();
                        k0.a.h(hashSet, DeviceConfig.getDeviceId(BaseApplication.f1092a));
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 < 29) {
                            try {
                                if (DeviceConfig.checkPermission(BaseApplication.f1092a, Permission.READ_PHONE_STATE)) {
                                    TelephonyManager telephonyManager = (TelephonyManager) BaseApplication.f1092a.getSystemService("phone");
                                    if (i11 >= 26) {
                                        k0.a.h(hashSet, telephonyManager.getImei());
                                        k0.a.h(hashSet, telephonyManager.getMeid());
                                    }
                                    k0.a.h(hashSet, telephonyManager.getDeviceId(0));
                                    k0.a.h(hashSet, telephonyManager.getDeviceId(1));
                                    k0.a.h(hashSet, telephonyManager.getDeviceId(2));
                                    k0.a.h(hashSet, telephonyManager.getDeviceId(3));
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        } else {
                            try {
                                try {
                                    strA = "";
                                } catch (Throwable unused) {
                                }
                                k0.a.h(hashSet, strA);
                                k0.a.h(hashSet, DeviceConfig.getAndroidId(BaseApplication.f1092a));
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        if (hashSet.contains(vipSecretModel.d)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (TextUtils.isEmpty(vipSecretModel.f2561b)) {
                        z11 = false;
                    } else {
                        if (vipSecretModel.f2561b.replace(" ", "").equalsIgnoreCase((Build.BRAND + Build.MODEL).replace(" ", ""))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    if (f1.b.s(29)) {
                        if (z11) {
                            String str3 = (String) h1.a.q(BaseApplication.f1092a, "jz_app_config", "id", "");
                            if ("0000000000000000".equals(str3)) {
                                h1.a.y(BaseApplication.f1092a, "jz_app_config", "id");
                            } else if (!TextUtils.isEmpty(str3)) {
                                String androidId = DeviceConfig.getAndroidId(BaseApplication.f1092a);
                                j7.c.a("get android id:" + androidId);
                                if (!TextUtils.isEmpty(androidId) && !"0000000000000000".equals(androidId) && !androidId.equals(str3)) {
                                    z12 = false;
                                }
                            }
                            if (!z10 && (TextUtils.isEmpty(vipSecretModel.f2564u) || !vipSecretModel.f2564u.equals(UMConfigure.getUMIDString(BaseApplication.f1092a)))) {
                                z12 = false;
                            }
                        } else {
                            z12 = false;
                        }
                        z10 = z12;
                    }
                    if (z10) {
                        try { return x(vipSecretModel, z4); } catch (Throwable _t) { throw new RuntimeException(_t); }
                    }
                    if (z11) {
                        return ("oaid".equalsIgnoreCase(vipSecretModel.dt)) ? 8 : 2;
                    }
                    return 3;
                }
            }
        }
        return 1;
    }

    public static boolean o() {
        f7875i = true;
        return true;
    }

    public static final boolean p(String method) {
        k.e(method, "method");
        return (method.equals("GET") || method.equals("HEAD")) ? false : true;
    }

    public static void q(int i10) {
        h1.a.y(BaseApplication.f1092a, "jz_config", "secret");
        w.K("remove secret:" + i10);
    }

    

    public static void s(String str) {
        com.cxincx.jz.core.state.d.A(str, "secret");
        h1.a.y(BaseApplication.f1092a, "jz_config", "upload_secret");
        h1.a.y(BaseApplication.f1092a, "jz_config", "need_show_pay_tip");
        ;
        da.e.b().e(new o5.b());
        if (com.cxincx.jz.core.state.d.s().monthStart > 1 || com.cxincx.jz.core.state.d.s().weekStart > 0) {
            da.e.b().e(new u());
            AppWidget.c(false, true);
        }
    }

    public static void t() {
        c = true;
        d = System.currentTimeMillis();
    }

    public static String u(String str) {
        if (str == null) {
            return null;
        }
        return str.length() > 1000 ? str.substring(0, 1000) : str;
    }

    public static void v(Long l7) {
        if (l7 != null) {
            w.t("QuickSyncManager", "updateDbChanged " + l7);
            com.cxincx.jz.core.state.d.A(l7, "quick_sync_time");
        }
    }

    public static void w(XXBaseActivity xXBaseActivity, int i10, Runnable runnable, Runnable runnable2, boolean z4) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public static int x(VipSecretModel vipSecretModel, boolean z4) throws Throwable { return 13; /* The retired purchase service is unavailable. */ }
}
