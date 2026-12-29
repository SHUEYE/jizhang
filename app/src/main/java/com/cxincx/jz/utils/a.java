package com.cxincx.jz.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import androidx.appcompat.view.ContextThemeWrapper;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.hjq.toast.Toaster;
import kotlin.collections.c0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile com.google.gson.Gson f2407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2408b;

    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    public static double a(String str) {
        int iIntValue;
        double dIntValue;
        SemanticUtil$ChineseCharSequence semanticUtil$ChineseCharSequence = SemanticUtil$ChineseCharSequence.parse(str);
        if (semanticUtil$ChineseCharSequence.size() == 2 && semanticUtil$ChineseCharSequence.get(0).f2412a && semanticUtil$ChineseCharSequence.get(0).f2413b.intValue() == 10 && semanticUtil$ChineseCharSequence.get(1).f2412a) {
            return semanticUtil$ChineseCharSequence.get(1).f2413b.intValue() + semanticUtil$ChineseCharSequence.get(0).f2413b.intValue();
        }
        float f3 = 1.0E9f;
        float fFloatValue = 0.0f;
        double dIntValue2 = 0.0d;
        for (int i10 = 0; i10 < semanticUtil$ChineseCharSequence.size(); i10++) {
            d dVar = semanticUtil$ChineseCharSequence.get(i10);
            if (dVar.f2412a) {
                int i11 = i10 + 1;
                if (i11 < semanticUtil$ChineseCharSequence.size()) {
                    d dVar2 = semanticUtil$ChineseCharSequence.get(i11);
                    if (dVar2.f2412a) {
                        if (fFloatValue != 0.0f) {
                            fFloatValue = (float) (((double) fFloatValue) * 0.1d);
                            dIntValue = dVar.f2413b.intValue() * fFloatValue;
                        } else {
                            dIntValue2 *= 10.0d;
                            iIntValue = dVar.f2413b.intValue();
                            dIntValue = iIntValue;
                        }
                        dIntValue2 += dIntValue;
                    } else {
                        fFloatValue = dVar2.c.floatValue() == f3 ? (float) (((double) fFloatValue) * 0.1d) : dVar2.c.floatValue();
                        if (dIntValue2 != 0.0d) {
                            double d = fFloatValue;
                            if (dIntValue2 > d) {
                                if (f3 > 1.0E8f && dIntValue2 != 10.0d) {
                                    dIntValue2 *= 10.0d;
                                }
                                dIntValue2 += (double) (dVar.f2413b.intValue() * fFloatValue);
                            } else {
                                dIntValue2 = (dIntValue2 + ((double) dVar.f2413b.intValue())) * d;
                            }
                        } else {
                            if (f3 > 1.0E8f) {
                                dIntValue2 *= 10.0d;
                            }
                            dIntValue2 += (double) (dVar.f2413b.intValue() * fFloatValue);
                        }
                        f3 = fFloatValue;
                    }
                } else if (fFloatValue != 0.0f) {
                    dIntValue2 = (((double) (dVar.f2413b.intValue() * fFloatValue)) * 0.1d) + dIntValue2;
                } else {
                    dIntValue2 *= 10.0d;
                    iIntValue = dVar.f2413b.intValue();
                    dIntValue = iIntValue;
                    dIntValue2 += dIntValue;
                }
                int i12 = i10 + 2;
                if (i12 < semanticUtil$ChineseCharSequence.size()) {
                    d dVar3 = semanticUtil$ChineseCharSequence.get(i11);
                    d dVar4 = semanticUtil$ChineseCharSequence.get(i12);
                    if (!dVar3.f2412a && !dVar4.f2412a) {
                        fFloatValue = dVar4.c.floatValue();
                        dIntValue2 *= (double) dVar4.c.floatValue();
                        f3 = fFloatValue;
                    }
                }
            }
        }
        return dIntValue2;
    }

    public static Object b(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return c().fromJson(str, cls);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static com.google.gson.Gson c() {
        if (f2407a == null) {
            synchronized (a.class) {
                try {
                    if (f2407a == null) {
                        f2407a = new com.google.gson.Gson();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2407a;
    }

    public static void d(Context context, boolean z4) {
        String str;
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            StringBuilder sb = new StringBuilder("market://details?id=");
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            } catch (PackageManager.NameNotFoundException unused) {
                str = null;
            }
            sb.append(str);
            intent.setData(Uri.parse(sb.toString()));
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
            Toaster.show((CharSequence) context.getString(com.cxincx.jz.R.string.setting_no_market));
            if (z4) {
                c0.j(context, d3.b.c("market"));
            }
        }
    }

    public static void e(XXBaseActivity xXBaseActivity) {
        PackageInfo packageInfo;
        String str = null;
        try {
            packageInfo = BaseApplication.f1092a.getPackageManager().getPackageInfo("com.coolapk.market", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo != null) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                StringBuilder sb = new StringBuilder("market://details?id=");
                try {
                    str = xXBaseActivity.getPackageManager().getPackageInfo(xXBaseActivity.getPackageName(), 0).packageName;
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                sb.append(str);
                intent.setData(Uri.parse(sb.toString()));
                intent.setPackage("com.coolapk.market");
                intent.setFlags(268435456);
                xXBaseActivity.startActivity(intent);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        com.cxincx.jz.widget.dialog.d.g(xXBaseActivity, com.cxincx.jz.R.string.setting_feedback_coolapk_no_install_title, com.cxincx.jz.R.string.setting_feedback_coolapk_no_install_msg, com.cxincx.jz.R.string.setting_feedback_coolapk_no_install_btn, new c(xXBaseActivity, 0));
    }

    public static String f(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return c().toJson(obj);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static ContextWrapper g(Context context) {
        Display display;
        DisplayManager displayManager;
        Display display2;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                display = context.getDisplay();
            } catch (Exception unused) {
                display = null;
            }
            if (display == null && (displayManager = (DisplayManager) context.getSystemService("display")) != null && (display2 = displayManager.getDisplay(0)) != null) {
                context = context.createDisplayContext(display2);
            }
        }
        Configuration configuration = new Configuration();
        configuration.setTo(context.getResources().getConfiguration());
        int i10 = com.cxincx.jz.core.state.d.f9457m;
        if (i10 != 0) {
            if (i10 == 1) {
                configuration.uiMode = (configuration.uiMode & (-49)) | 16;
            } else {
                configuration.uiMode = (configuration.uiMode & (-49)) | 32;
            }
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context.createConfigurationContext(configuration), com.cxincx.jz.R.style.Theme_Jz);
        if (!com.cxincx.jz.core.state.d.f9456l || !f6.d.a()) {
            return contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(f6.d.f6278a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId == 0 ? contextThemeWrapper : new android.view.ContextThemeWrapper(contextThemeWrapper, resourceId);
    }
}
