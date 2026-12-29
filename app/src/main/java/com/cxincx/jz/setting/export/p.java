// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.export;

import android.content.Context;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.cxincx.jz.databinding.WidgetDateTitleBottomLayoutBinding;
import com.cxincx.jz.detail.widget.w;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.export.vm.ImportViewModel;
import com.cxincx.jz.setting.member.MemberManageActivity;
import com.cxincx.jz.setting.recycle.RecycleForAccountActivity;
import com.cxincx.jz.setting.recycle.RecycleForBookActivity;
import com.cxincx.jz.setting.shop.ShopEditActivity;
import com.cxincx.jz.setting.shop.vm.ShopEditViewModel;
import com.cxincx.jz.setting.type.BigTypeSelectActivity;
import com.cxincx.jz.setting.type.TypeEditActivity;
import com.cxincx.jz.setting.type.TypeIconActivity;
import com.cxincx.jz.setting.type.vm.TypeEditViewModel;
import com.cxincx.jz.about.FreeEditionActivity;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.hjq.permissions.Permission;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements com.cxincx.jz.detail.selector.base.b, com.cxincx.base.adapter.e, com.cxincx.base.widget.d, com.cxincx.jz.widget.q, com.cxincx.jz.widget.dialog.c, v2.a, w, com.cxincx.jz.widget.c, com.haibin.calendarview.d, v2.b, IFillFormatter {
    public static final p c = new p(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2265b;

    /* JADX DEBUG: Marked for inline */
    
    public /* synthetic */ p(int i10) {
        this.f2264a = i10;
    }

    public /* synthetic */ p(int i10, Object obj) {
        this.f2264a = i10;
        this.f2265b = obj;
    }

    public p(WidgetDateTitleBottomLayoutBinding widgetDateTitleBottomLayoutBinding) {
        this.f2264a = 12;
        this.f2265b = widgetDateTitleBottomLayoutBinding;
        u2.b.b(0, widgetDateTitleBottomLayoutBinding.getRoot());
        widgetDateTitleBottomLayoutBinding.layout.setOnSwipeListener(new p(11, this));
        if (AppConfigEntity.a("tip_date_select_bottom_layout2", false)) {
            return;
        }
        widgetDateTitleBottomLayoutBinding.layoutTip.setVisibility(0);
        TextView textView = widgetDateTitleBottomLayoutBinding.tvTip;
        textView.startAnimation(AnimationUtils.loadAnimation(textView.getContext(), com.cxincx.jz.R.anim.date_select_bottom_tip));
    }

    public static String A(Context context) {
        if (n(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return null;
            }
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            if (activeNetworkInfo.getType() == 0) {
                int subtype = activeNetworkInfo.getSubtype();
                if (subtype != 4 && subtype != 1 && subtype != 2 && subtype != 7 && subtype != 11) {
                    if (subtype != 3 && subtype != 5 && subtype != 6 && subtype != 8 && subtype != 9 && subtype != 10 && subtype != 12 && subtype != 14 && subtype != 15) {
                        return subtype == 13 ? "4G" : "UNKNOW";
                    }
                    return "3G";
                }
                return "2G";
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void B(List list) {
    }

    public final void C(List list) {
    }

    public final void D(List list) {
    }

    public static void f(p pVar, View view) {
        pVar.getClass();
        view.performClick();
        WidgetDateTitleBottomLayoutBinding widgetDateTitleBottomLayoutBinding = (WidgetDateTitleBottomLayoutBinding) pVar.f2265b;
        if (widgetDateTitleBottomLayoutBinding.layoutTip.getVisibility() == 0) {
            widgetDateTitleBottomLayoutBinding.tvTip.clearAnimation();
            widgetDateTitleBottomLayoutBinding.layoutTip.setVisibility(8);
            AppConfigEntity.d(Boolean.TRUE, "tip_date_select_bottom_layout2");
        }
    }

    public static boolean n(Context context, String str) {
        return !(context.getPackageManager().checkPermission(str, context.getPackageName()) == 0);
    }

    public static String o() {
        long availableBlocks;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            availableBlocks = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Throwable unused) {
            availableBlocks = 0;
        }
        return androidx.appcompat.app.f.i(availableBlocks, "");
    }

    public static String p() {
        long blockSize;
        try {
            StatFs statFs = new StatFs("/sdcard");
            blockSize = ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
        } catch (Throwable unused) {
            blockSize = 0;
        }
        return androidx.appcompat.app.f.i(blockSize, "");
    }

    public static String q(Context context) {
        int i10 = 0;
        try {
            i10 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Throwable unused) {
        }
        return i10 == 1 ? SdkVersion.MINI_VERSION : "0";
    }

    public static String r(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            int i10 = audioManager.getRingerMode() == 0 ? 1 : 0;
            int streamVolume = audioManager.getStreamVolume(0);
            int streamVolume2 = audioManager.getStreamVolume(1);
            int streamVolume3 = audioManager.getStreamVolume(2);
            int streamVolume4 = audioManager.getStreamVolume(3);
            int streamVolume5 = audioManager.getStreamVolume(4);
            jSONObject.put("ringermode", "" + i10);
            jSONObject.put(NotificationCompat.CATEGORY_CALL, "" + streamVolume);
            jSONObject.put("system", "" + streamVolume2);
            jSONObject.put("ring", "" + streamVolume3);
            jSONObject.put("music", "" + streamVolume4);
            jSONObject.put(NotificationCompat.CATEGORY_ALARM, "" + streamVolume5);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public static String t() {
        BufferedReader bufferedReader;
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader("/proc/cpuinfo");
            try {
                bufferedReader = new BufferedReader(fileReader2);
                try {
                    String[] strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
                    if (strArrSplit != null && strArrSplit.length > 1) {
                        String str = strArrSplit[1];
                        try {
                            fileReader2.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused2) {
                        }
                        return str;
                    }
                    try {
                        fileReader2.close();
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    fileReader = fileReader2;
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    if (bufferedReader == null) {
                        return "";
                    }
                }
            } catch (Throwable unused6) {
                bufferedReader = null;
            }
        } catch (Throwable unused7) {
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
            return "";
        } catch (Throwable unused8) {
            return "";
        }
    }

    public static String w() {
        String string;
        try {
            string = Locale.getDefault().toString();
        } catch (Throwable unused) {
            string = "";
        }
        return string == null ? "" : string;
    }

    public static String y() {
        String displayName;
        try {
            displayName = TimeZone.getDefault().getDisplayName(false, 0);
        } catch (Throwable unused) {
            displayName = "";
        }
        return displayName == null ? "" : displayName;
    }

    public static String z() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            return "" + (jCurrentTimeMillis - (jCurrentTimeMillis % 1000));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.recycle.RecycleForAccountActivity.i(com.cxincx.jz.setting.recycle.RecycleForAccountActivity):com.cxincx.jz.databinding.RecycleListActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.recycle.RecycleForBookActivity.i(com.cxincx.jz.setting.recycle.RecycleForBookActivity):com.cxincx.jz.databinding.RecycleListActivityBinding */
    public void a(boolean z4) {
        switch (this.f2264a) {
            case 2:
                ((RecycleForAccountActivity) this.f2265b).mBinding.layoutButton.setVisibility(z4 ? 8 : 0);
                break;
            default:
                ((RecycleForBookActivity) this.f2265b).mBinding.layoutButton.setVisibility(z4 ? 8 : 0);
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.shop.ShopEditActivity.k(com.cxincx.jz.setting.shop.ShopEditActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.type.TypeEditActivity.i(com.cxincx.jz.setting.type.TypeEditActivity):com.cxincx.jz.databinding.DetailTypeEditActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.type.TypeIconActivity.i(com.cxincx.jz.setting.type.TypeIconActivity, java.lang.String):void */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(String str) {
        switch (this.f2264a) {
            case 4:
                ShopEditActivity shopEditActivity = (ShopEditActivity) this.f2265b;
                ((ShopEditViewModel) shopEditActivity.getViewModel()).getEntity().icon = str;
                shopEditActivity.updateIcon();
                break;
            case 5:
            default:
                ((TypeIconActivity) this.f2265b).save(str);
                break;
            case 6:
                TypeEditActivity typeEditActivity = (TypeEditActivity) this.f2265b;
                TypeEditViewModel typeEditViewModel = (TypeEditViewModel) typeEditActivity.getViewModel();
                typeEditViewModel.getTempFile().add(str);
                if (typeEditViewModel.isEditBigType()) {
                    typeEditViewModel.getTypeEntity().icon = str;
                    l3.b.j(typeEditViewModel.getTypeEntity(), typeEditActivity.mBinding.imgIcon);
                } else {
                    typeEditViewModel.getItemTypeEntity().icon = str;
                    l3.b.i(typeEditViewModel.getItemTypeEntity(), typeEditActivity.mBinding.imgIcon, 0, false);
                }
                typeEditActivity.mBinding.imgIcon.startAnimation(AnimationUtils.loadAnimation(typeEditActivity.getActivity(), n2.a.anim_scale_in));
                break;
        }
    }
    public void c() {
        p pVar = (p) this.f2265b;
        if (((WidgetDateTitleBottomLayoutBinding) pVar.f2265b).imgLeft.getVisibility() == 0) {
            f(pVar, ((WidgetDateTitleBottomLayoutBinding) pVar.f2265b).imgLeft);
        }
    }
    public void d(List list) {
        int i10 = this.f2264a;
    }
    public void e() {
        p pVar = (p) this.f2265b;
        if (((WidgetDateTitleBottomLayoutBinding) pVar.f2265b).imgRight.getVisibility() == 0) {
            f(pVar, ((WidgetDateTitleBottomLayoutBinding) pVar.f2265b).imgRight);
        }
    }
    public void g(Date date) {
        switch (this.f2264a) {
            case 8:
                com.cxincx.jz.widget.datepicker.b bVar = ((com.cxincx.jz.widget.datepicker.a) this.f2265b).f2450b;
                bVar.f2454f = com.cxincx.jz.setting.cycle.m.n(date);
                bVar.d.tvDateEnd.setText(o1.h.v(bVar.f2454f.getTime()));
                bVar.d.tvDateEnd.setTextColor(com.cxincx.jz.core.util.c.d(bVar.c));
                break;
            default:
                com.cxincx.jz.widget.datepicker.b bVar2 = ((com.cxincx.jz.widget.datepicker.a) this.f2265b).f2450b;
                bVar2.f2453e = com.cxincx.jz.setting.cycle.m.o(date);
                bVar2.d.tvDateStart.setText(o1.h.v(bVar2.f2453e.getTime()));
                bVar2.d.tvDateStart.setTextColor(com.cxincx.jz.core.util.c.d(bVar2.c));
                break;
        }
    }
    public float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return ((LineChart) this.f2265b).getAxisLeft().getAxisMinimum();
    }
    public void h(long j3) {
        switch (this.f2264a) {
            case 13:
                com.cxincx.jz.widget.dialog.c cVar = (com.cxincx.jz.widget.dialog.c) this.f2265b;
                if (cVar != null) {
                    cVar.g(new Date(j3));
                }
                break;
            default:
                ((com.cxincx.jz.detail.i) this.f2265b).g(new Date(j3));
                break;
        }
    }
    public void i(Object obj) {
        ((CountDownLatch) this.f2265b).countDown();
    }
    public void j(long j3, Object obj) {
        c4.a aVar = (c4.a) this.f2265b;
        ((ImportViewModel) aVar.f329b).setAccountBookEntity((AccountBookEntity) obj);
        ((ImportFragment) aVar.c).mBinding.tvBook.setText(((ImportViewModel) aVar.f329b).getAccountBookEntity().name);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.member.MemberManageActivity.access$600(com.cxincx.jz.setting.member.MemberManageActivity, int, int, com.cxincx.jz.setting.base.h):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.type.BigTypeSelectActivity.h(com.cxincx.jz.setting.type.BigTypeSelectActivity, long):void */
    public void k(View view, int i10, Object obj, int i11) {
        switch (this.f2264a) {
            case 1:
                MemberEntity memberEntity = (MemberEntity) obj;
                MemberManageActivity memberManageActivity = (MemberManageActivity) this.f2265b;
                if (memberManageActivity.isNotBatchClick(i10, i11, memberEntity)) {
                    if (i11 != 0) {
                        memberManageActivity.showChildItemEditActivity((MemberEntity) null);
                    } else {
                        memberManageActivity.showChildItemActionDialog(memberEntity);
                    }
                }
                break;
            case 5:
                TypeEntity typeEntity = (TypeEntity) obj;
                BigTypeSelectActivity bigTypeSelectActivity = (BigTypeSelectActivity) this.f2265b;
                if (i11 != 0) {
                    bigTypeSelectActivity.showAddDialog();
                } else {
                    bigTypeSelectActivity.finish(typeEntity.id);
                }
                break;
            default:
                u5.a aVar = (u5.a) obj;
                String strN = aVar.c;
                String str = aVar.d;
                if (!TextUtils.isEmpty(str)) {
                    strN = androidx.appcompat.app.f.n(strN, "\n\n功能入口：", str);
                }
                com.cxincx.jz.widget.dialog.d.t((FreeEditionActivity) this.f2265b, aVar.f9124a, strN);
                break;
        }
    }
    public void l(int i10, Object obj) {
        com.cxincx.jz.widget.datepicker.j jVar = (com.cxincx.jz.widget.datepicker.j) this.f2265b;
        jVar.f2472a.dismiss();
        int i11 = Integer.parseInt((String) obj);
        Calendar calendar = jVar.f2474e;
        calendar.set(1, i11);
        da.e.b().e(new com.cxincx.jz.widget.datepicker.h(calendar, true));
    }
    public Object m() {
        switch (this.f2264a) {
            case 21:
                Class<?> cls = (Class<?>) this.f2265b;
                try {
                    return cls.getDeclaredConstructor().newInstance();
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to create instance of " + cls, e2);
                }
            default:
                Constructor<?> constructor = (Constructor<?>) this.f2265b;
                try {
                    return constructor.newInstance((Object[]) null);
                } catch (Exception e5) {
                    throw new RuntimeException("Failed to invoke constructor with no args", e5);
                }
        }
    }

    public synchronized String s(Context context) {
        String strA = "";
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    strA = telephonyManager.getNetworkOperatorName();
                }
            } catch (Throwable unused) {
            }
        }
        if (strA == null || "null".equals(strA)) {
            strA = "";
        }
        return strA;
    }

    public String toString() {
        return super.toString();
    }

    public synchronized String v(Context context) {
        return "";
    }

    public synchronized String x(Context context) {
        String strA = null;
        try {
            if (context != null) {
                strA = Settings.Secure.getString(context.getContentResolver(), "android_id");
            }
        } catch (Throwable unused) {
        }
        return strA == null ? "" : strA;
    }
}
