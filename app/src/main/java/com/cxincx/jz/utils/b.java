// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.utils;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.RequestManager;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.about.FreeEditionActivity;

import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.ek;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Locale;
import kotlin.reflect.w;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import o9.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile com.google.gson.Gson f2409a;

    public static String a(double d) {
        return new BigDecimal(Double.toString(d)).setScale(2, RoundingMode.HALF_UP).toString();
    }

    public static String b(double d, int i10) {
        if (i10 < 0) {
            return a(d);
        }
        CurrencyEntity currencyEntityD = com.cxincx.jz.setting.currency.c.d(i10);
        if (com.cxincx.jz.setting.currency.c.i((int) currencyEntityD.id)) {
            return a(d);
        }
        return a(d) + " " + currencyEntityD.code;
    }

    public static String c(int i10, String str) {
        if (i10 >= 0) {
            CurrencyEntity currencyEntityD = com.cxincx.jz.setting.currency.c.d(i10);
            if (!com.cxincx.jz.setting.currency.c.i((int) currencyEntityD.id)) {
                StringBuilder sbW = androidx.appcompat.app.f.w(str, " ");
                sbW.append(currencyEntityD.code);
                return sbW.toString();
            }
        }
        return str;
    }

    public static String d(double d) {
        if (Math.abs(d) >= 1.0E8d) {
            return new BigDecimal(d / 1.0E8d).setScale(2, RoundingMode.HALF_UP).toString() + "亿";
        }
        if (Math.abs(d) < 1000000.0d) {
            return new BigDecimal(d).setScale(2, RoundingMode.HALF_UP).toString();
        }
        return new BigDecimal(d / 10000.0d).setScale(2, RoundingMode.HALF_UP).toString() + "万";
    }

    public static String e(double d) {
        return new DecimalFormat("###,##0.00").format(new BigDecimal(Double.toString(d)).setScale(2, RoundingMode.HALF_UP).doubleValue());
    }

    public static String f(double d, int i10) {
        return c(i10, e(d));
    }

    public static String g(double d) {
        if (Math.abs(d) >= 1.0E8d) {
            return new BigDecimal(d / 1.0E8d).setScale(2, RoundingMode.HALF_UP).toString() + "亿";
        }
        if (Math.abs(d) < 1000000.0d) {
            return e(d);
        }
        return new BigDecimal(d / 10000.0d).setScale(2, RoundingMode.HALF_UP).toString() + "万";
    }

    public static void h(h9.a aVar) {
        try {
            aVar.close();
        } catch (Exception e2) {
            w.H(e2);
        }
    }

    public static String i(double d) {
        return new DecimalFormat("#############.##").format(d);
    }

    public static String j(long j3) {
        if (j3 >= 1024L) {
            if (j3 < 1048576) {
                return String.format(Locale.getDefault(), "%.0f KB", Double.valueOf(j3 / 1024.0d));
            }
            return j3 < 1073741824 ? String.format(Locale.getDefault(), "%.1f MB", Double.valueOf(j3 / 1048576.0d)) : String.format(Locale.getDefault(), "%.1f GB", Double.valueOf(j3 / 1.073741824E9d));
        }
        return j3 + " B";
    }

    public static com.google.gson.Gson k() {
        if (f2409a == null) {
            synchronized (b.class) {
                try {
                    if (f2409a == null) {
                        com.google.gson.GsonBuilder fVar = new com.google.gson.GsonBuilder();
                        fVar.disableHtmlEscaping();
                        f2409a = fVar.create();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2409a;
    }

    public static q1.b l(int i10, String str) {
        String strSubstring = TextUtils.isEmpty(str) ? "无" : str.substring(0, 1);
        q1.a aVarA = q1.b.a();
        aVarA.f8636e = i10;
        aVarA.f8637f = f1.b.j(BaseApplication.f1092a, 14.0f);
        aVarA.f8638h = true;
        aVarA.g = true;
        return aVarA.a(0, strSubstring);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00ee  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 int, still in use, count: 2, list:
  (r0v8 int) from 0x0034: SWITCH (r0v8 int)
 case -1211678914: goto B:62:0x00e3
 case -1211678913: goto B:59:0x00d8
 case -1211678912: goto B:56:0x00cd
 case -1211678911: goto B:53:0x00c2
 case -1211678910: goto B:50:0x00b7
 default: goto B:14:0x0037 A[Catch: Exception -> 0x0251, RegionRef:SW:13]
  (r0v8 int) from 0x003a: SWITCH (r0v8 int)
 case 99460914: goto B:41:0x0097
 case 99460915: goto B:38:0x008d
 case 99460916: goto B:35:0x0082
 case 99460917: goto B:32:0x0077
 case 99460918: goto B:29:0x006c
 case 99460919: goto B:26:0x0061
 case 99460920: goto B:23:0x0056
 case 99460921: goto B:20:0x004b
 case 99460922: goto B:17:0x003f
 default: goto B:16:0x003d A[Catch: Exception -> 0x0251, RegionRef:SW:15]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void m(Context context, String str, ImageView imageView) {
        byte b10;
        try {
            if (TextUtils.isEmpty(str)) {
                com.bumptech.glide.Glide.with(context).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.home0);
            }
            if (bv.aD.equals(str)) {
                com.bumptech.glide.Glide.with(context).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.home_top);
                return;
            }
            if (!str.startsWith("home")) {
                if (!o1.a.f7875i) {
                    com.bumptech.glide.Glide.with(context).clear(imageView);
                    imageView.setImageResource(com.cxincx.jz.R.drawable.home0);
                    return;
                } else {
                    RequestManager nVarE = com.bumptech.glide.Glide.with(context);
                    if (!str.startsWith("http")) {
                        str = h1.a.r(str);
                    }
                    nVarE.load(str).error(com.cxincx.jz.R.drawable.home0).into(imageView);
                    return;
                }
            }
            int iHashCode = str.hashCode();
            switch (iHashCode) {
                case -1211678914:
                    if (!str.equals("home10")) {
                        b10 = -1;
                    } else {
                        b10 = 9;
                    }
                    break;
                case -1211678913:
                    if (!str.equals("home11")) {
                        b10 = -1;
                    } else {
                        b10 = 10;
                    }
                    break;
                case -1211678912:
                    if (!str.equals("home12")) {
                        b10 = -1;
                    } else {
                        b10 = 11;
                    }
                    break;
                case -1211678911:
                    if (!str.equals("home13")) {
                        b10 = -1;
                    } else {
                        b10 = 12;
                    }
                    break;
                case -1211678910:
                    if (!str.equals("home14")) {
                        b10 = -1;
                    } else {
                        b10 = ek.f5201k;
                    }
                    break;
                default:
                    switch (str) {
                        case "home16":
                            b10 = ek.f5202l;
                            break;
                        case "home17":
                            b10 = ek.f5203m;
                            break;
                        default:
                            switch (iHashCode) {
                                case 99460914:
                                    if (!str.equals("home1")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 0;
                                    }
                                    break;
                                case 99460915:
                                    if (!str.equals("home2")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 1;
                                    }
                                    break;
                                case 99460916:
                                    if (!str.equals("home3")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 2;
                                    }
                                    break;
                                case 99460917:
                                    if (!str.equals("home4")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 3;
                                    }
                                    break;
                                case 99460918:
                                    if (!str.equals("home5")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 4;
                                    }
                                    break;
                                case 99460919:
                                    if (!str.equals("home6")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 5;
                                    }
                                    break;
                                case 99460920:
                                    if (!str.equals("home7")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 6;
                                    }
                                    break;
                                case 99460921:
                                    if (!str.equals("home8")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 7;
                                    }
                                    break;
                                case 99460922:
                                    if (!str.equals("home9")) {
                                        b10 = -1;
                                    } else {
                                        b10 = 8;
                                    }
                                    break;
                                default:
                                    b10 = -1;
                                    break;
                            }
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home1)).into(imageView);
                    break;
                case 1:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home2)).into(imageView);
                    break;
                case 2:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home3)).into(imageView);
                    break;
                case 3:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home4)).into(imageView);
                    break;
                case 4:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home5)).into(imageView);
                    break;
                case 5:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home6)).into(imageView);
                    break;
                case 6:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home7)).into(imageView);
                    break;
                case 7:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home8)).into(imageView);
                    break;
                case 8:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home9)).into(imageView);
                    break;
                case 9:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home10)).into(imageView);
                    break;
                case 10:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home11)).into(imageView);
                    break;
                case 11:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home12)).into(imageView);
                    break;
                case 12:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home13)).into(imageView);
                    break;
                case 13:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home14)).into(imageView);
                    break;
                case 14:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home16)).into(imageView);
                    break;
                case 15:
                    com.bumptech.glide.Glide.with(context).load(Integer.valueOf(com.cxincx.jz.R.drawable.home17)).into(imageView);
                    break;
                default:
                    com.bumptech.glide.Glide.with(context).clear(imageView);
                    imageView.setImageResource(com.cxincx.jz.R.drawable.home0);
                    break;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void n(FreeEditionActivity vipActivity, String str, ImageView imageView) {
        try {
            RequestManager nVarE = com.bumptech.glide.Glide.with(vipActivity.getApplicationContext());
            if (!str.startsWith("http")) {
                str = h1.a.r(str);
            }
            nVarE.load(str).apply(RequestOptions.bitmapTransform(new CircleCrop())).error(com.cxincx.jz.R.drawable.drawer_logo).placeholder(com.cxincx.jz.R.drawable.drawer_logo).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void o(String str, ImageView imageView, boolean z4) {
        try {
            RequestBuilder<?> kVar = com.bumptech.glide.Glide.with(BaseApplication.f1092a).load(h1.a.r(str)).dontAnimate();
            if (z4) {
                kVar = kVar.apply(RequestOptions.bitmapTransform(new CircleCrop()));
            } else {
                kVar = kVar.centerCrop();
            }
            kVar.placeholder(imageView.getDrawable()).error(com.cxincx.jz.R.drawable.ic_image_error).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void p(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
            imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member3);
        }
        str.getClass();
        switch (str) {
            case "m1":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member1);
                break;
            case "m2":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member2);
                break;
            case "m3":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member3);
                break;
            case "m4":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member4);
                break;
            case "m5":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member5);
                break;
            case "m6":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member6);
                break;
            case "m7":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member7);
                break;
            case "m8":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member8);
                break;
            case "m9":
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                imageView.setImageResource(com.cxincx.jz.R.drawable.ic_member9);
                break;
            default:
                try {
                    com.bumptech.glide.Glide.with(BaseApplication.f1092a).load(h1.a.r(str)).dontAnimate().apply(RequestOptions.bitmapTransform(new CircleCrop())).placeholder(imageView.getDrawable()).error(com.cxincx.jz.R.drawable.ic_image_error).into(imageView);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
        }
    }

    public static void q(XXBaseActivity xXBaseActivity, String str, ImageView imageView) {
        try {
            RequestManager nVarE = com.bumptech.glide.Glide.with(xXBaseActivity.getApplicationContext());
            if (!str.startsWith("http")) {
                str = h1.a.r(str);
            }
            nVarE.load(str).error(com.cxincx.jz.R.drawable.ic_image_error).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void r(Context context, String str, ImageView imageView) {
        try {
            RequestManager nVarE = com.bumptech.glide.Glide.with(context);
            if (!str.startsWith("http")) {
                str = h1.a.r(str);
            }
            nVarE.load(str).centerCrop().error(com.cxincx.jz.R.drawable.ic_image_error).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void s(ShopEntity shopEntity, ImageView imageView) {
        if (TextUtils.isEmpty(shopEntity.icon)) {
            com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
            imageView.setBackgroundResource(com.cxincx.jz.R.drawable.bg_circle);
            imageView.setImageDrawable(l(com.cxincx.jz.core.util.c.e(imageView.getContext()), shopEntity.name));
            return;
        }
        imageView.setBackground(null);
        try {
            com.bumptech.glide.Glide.with(BaseApplication.f1092a).load(h1.a.r(shopEntity.icon)).dontAnimate().apply(RequestOptions.bitmapTransform(new CircleCrop())).placeholder(imageView.getDrawable()).error(com.cxincx.jz.R.drawable.ic_image_error).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean t(File file, String str, String str2) {
        v(file, str, str2);
        h9.a aVar = new h9.a(str, str2.toCharArray());
        try {
            l lVar = new l();
            lVar.c = true;
            lVar.d = EncryptionMethod.AES;
            lVar.f8014f = AesKeyStrength.KEY_STRENGTH_256;
            aVar.a(file, lVar);
            return true;
        } catch (Exception e2) {
            w.H(e2);
            return false;
        } finally {
            h(aVar);
        }
    }

    public static boolean u() {
        return false;
    }

    public static void v(Object... objArr) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new NullPointerException("param is null");
            }
        }
    }
}
