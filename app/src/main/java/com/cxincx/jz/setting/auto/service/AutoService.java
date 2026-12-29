// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.auto.service;

import com.cxincx.jz.setting.auto.billparser.f;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.annotation.SuppressLint;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Toast;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.AutoSettingActivity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.about.FreeEditionActivity;
import com.google.android.material.card.MaterialCardView;
import com.hjq.toast.Toaster;
import com.umeng.commonsdk.statistics.UMErrorCode;
import j7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k8.b;
import kotlin.collections.c0;
import kotlin.reflect.w;
import o0.a;
import com.cxincx.jz.core.util.i;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AccessibilityPolicy"})
public class AutoService extends AccessibilityService {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f2064r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f2065s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f2066t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static String f2067u;
    public static String v;
    public static volatile String sLastAiAttemptSig;
    public static volatile String sLastBillKey;
    public static volatile long sLastBillTime;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AutoServiceReceiver f2068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DateChangedBroadcastReceiver f2069b;
    public a c;
    public ExecutorService d = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f2070e = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f2071f = new b(this, Looper.getMainLooper(), 1);
    public volatile boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f2072h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f2073i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile String f2074j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile String f2075k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f2076l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile ArrayList f2077m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2078n = UMErrorCode.E_UM_BE_NOT_MAINPROCESS;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2079o = 200;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2080p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f2081q;

    public static boolean f(AutoService autoService, String str, String str2) {
        int iMin = Math.min(str.length(), str2.length());
        if (iMin != 0) {
            int i10 = 0;
            while (i10 < iMin && str.charAt(i10) == str2.charAt(i10)) {
                i10++;
            }
            float f3 = ((float) i10) / ((float) iMin);
            j7.c.a("[auto]equalData ratio:" + f3);
            if (f3 >= 0.5f) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    public static String g(AutoService autoService, ArrayList arrayList) {
        if (k0.a.B(arrayList)) {
            return "";
        }
        StringBuilder sb = new StringBuilder((String) arrayList.get(0));
        int size = arrayList.size();
        if (size > 5) {
            size -= 2;
        }
        for (int i10 = 1; i10 < size; i10++) {
            String str = (String) arrayList.get(i10);
            if (str == null || str.length() <= 20) {
                sb.append("#");
                sb.append(str);
            } else if (!(str.isEmpty() ? false : str.matches("^[a-zA-Z0-9+/=\\-_.*~!@#$%^&()\\[\\]{}|;:,<>?\\/\\\\\\\"']*$"))) {
                sb.append("#");
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static void l() {
        f2067u = null;
        sLastAiAttemptSig = null;
        String str = v;
        if (str == null || !str.startsWith("9#")) {
            v = null;
        }
    }

    public static void clearRecentBillOnPageLeave() {
        sLastBillKey = null;
        sLastBillTime = 0L;
        f2067u = null;
        v = null;
        sLastAiAttemptSig = null;
    }

    public static boolean isRecentDuplicateBill(String billKey) {
        if (TextUtils.isEmpty(billKey)) {
            return false;
        }
        String last = sLastBillKey;
        if (last == null || !last.equals(billKey)) {
            return false;
        }
        return (System.currentTimeMillis() - sLastBillTime) < 20000L;
    }

    public static void recordRecognizedBill(String billKey) {
        if (!TextUtils.isEmpty(billKey)) {
            sLastBillKey = billKey;
            sLastBillTime = System.currentTimeMillis();
        }
    }

    public static String buildBillKey(ParserModel pm) {
        if (pm == null || pm.entity == null) {
            return "";
        }
        long minBucket = pm.entity.time != null ? (pm.entity.time.getTime() / 60000L) : 0L;
        long cents = Math.round(pm.entity.amount * 100.0d);
        String shop = pm.shop != null ? pm.shop.trim() : "";
        return pm.entity.detailType + "|" + cents + "|" + shop + "|" + minBucket;
    }

    public static void p() {
        if (f2064r) {
            f2064r = h.r(2) < ((long) s5.a.j());
        }
    }

    public final void k(AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayList arrayList;
        int i10 = this.f2080p + 1;
        this.f2080p = i10;
        if (i10 >= 2000) {
            return;
        }
        for (int i11 = 0; i11 < accessibilityNodeInfo.getChildCount() && (arrayList = this.f2081q) != null && arrayList.size() < this.f2079o; i11++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i11);
            if (child != null) {
                if (child.getChildCount() > 0) {
                    int beforeCount = this.f2081q != null ? this.f2081q.size() : 0;
                    k(child);
                    if (this.f2081q != null && this.f2081q.size() == beforeCount && this.f2081q.size() < this.f2079o) {
                        CharSequence text = child.getText();
                        if (!TextUtils.isEmpty(text)) {
                            this.f2081q.add(text.toString().trim());
                        } else if (child.getContentDescription() != null) {
                            String strTrim = child.getContentDescription().toString().trim();
                            if (!TextUtils.isEmpty(strTrim)) {
                                this.f2081q.add(strTrim);
                            }
                        }
                    }
                } else if (this.f2081q != null) {
                    CharSequence text = child.getText();
                    if (!TextUtils.isEmpty(text)) {
                        this.f2081q.add(text.toString().trim());
                    } else if (child.getContentDescription() != null) {
                        String strTrim = child.getContentDescription().toString().trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            this.f2081q.add(strTrim);
                        }
                    }
                }
                child.recycle();
            }
        }
    }

    public final void m() {
        this.g = false;
        this.f2072h = null;
        this.f2074j = null;
        this.f2075k = null;
        this.f2076l = false;
        this.f2073i = 0;
        this.f2077m = null;
        f.T(null);
    }

    public final void n(ParserModel parserModel, boolean z4, String str, String str2) {
        long jP;
        DetailEntity detailEntity = parserModel.entity;
        if (detailEntity.time == null) {
            detailEntity.time = new Date();
            jP = q.Q(parserModel.entity, parserModel);
        } else {
            jP = q.P(detailEntity, parserModel, z4);
        }
        long j3 = jP;
        if (j3 > 0 && !com.cxincx.jz.core.state.d.f9459o) {
            Toaster.show(com.cxincx.jz.R.string.auto_tip_already_add);
        } else {
            AutoWidget.sShowing = true;
            i.t(new com.cxincx.jz.setting.auto.accessibility.d(this, parserModel, j3, str, str2));
        }
    }

    public final void o() {
        j7.c.a("[auto]call stop");
        if (Build.VERSION.SDK_INT >= 24) {
            disableSelf();
        }
    }
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (f2065s) {
            w.K("[auto] user pause, return");
            return;
        }
        if (!com.cxincx.jz.core.state.d.g) {
            w.x("[auto] no open, stop");
            o();
            return;
        }
        if (!f2064r && !o1.a.f7875i) {
            w.x("[auto] no vip, stop");
            com.cxincx.jz.core.state.d.E(false);
            com.cxincx.jz.core.state.d.A(Boolean.FALSE, "open_sms");
            o();
            return;
        }
        if (o1.a.f7875i && o1.a.m()) {
            w.x("[auto] vip time out");
            com.cxincx.jz.core.state.d.E(false);
            com.cxincx.jz.core.state.d.A(Boolean.FALSE, "open_sms");
            o();
            return;
        }
        int eventType = accessibilityEvent.getEventType();
        AccessibilityEvent accessibilityEvent2 = (AccessibilityEvent) this.f2070e.get(eventType);
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(accessibilityEvent);
        this.f2070e.put(eventType, accessibilityEventObtain);
        if (accessibilityEvent2 != null) {
            this.f2071f.removeMessages(eventType);
            accessibilityEvent2.recycle();
        }
        this.f2071f.sendMessageDelayed(this.f2071f.obtainMessage(eventType, accessibilityEventObtain), this.f2078n);
    }
    public final void onDestroy() {
        View view;
        j7.c.a("[auto]onDestroy");
        AutoServiceReceiver autoServiceReceiver = this.f2068a;
        if (autoServiceReceiver != null) {
            unregisterReceiver(autoServiceReceiver);
            this.f2068a = null;
        }
        DateChangedBroadcastReceiver dateChangedBroadcastReceiver = this.f2069b;
        if (dateChangedBroadcastReceiver != null) {
            unregisterReceiver(dateChangedBroadcastReceiver);
            this.f2069b = null;
        }
        this.f2071f.removeCallbacksAndMessages(null);
        try {
            stopForeground(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a aVar = this.c;
        if (aVar != null && (view = (View) aVar.c) != null) {
            try {
                ((WindowManager) aVar.f7869b).removeView(view);
                j7.c.a("remove alive view");
            } catch (Exception e5) {
                w.H(e5);
            }
            aVar.c = null;
        }
        f2066t = false;
        com.cxincx.jz.setting.auto.accessibility.b.f247a = null;
        com.cxincx.jz.setting.auto.accessibility.b.f248b = null;
        sLastBillKey = null;
        sLastBillTime = 0L;
        l();
        super.onDestroy();
        this.d.shutdown();
        this.d = null;
    }
    public final void onInterrupt() {
    }
    public final void onServiceConnected() {
        boolean zCanDrawOverlays;
        w.E("[auto]onServiceConnected");
        if (!com.cxincx.jz.core.state.d.g) {
            try {
                zCanDrawOverlays = Settings.canDrawOverlays(this);
            } catch (Exception unused) {
                zCanDrawOverlays = false;
            }
            if (!zCanDrawOverlays) {
                try {
                    Toast.makeText(BaseApplication.f1092a, com.cxincx.jz.R.string.auto_no_permission_title, 1).show();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                c0.q(AutoSettingActivity.class, getString(com.cxincx.jz.R.string.auto_no_permission_title), getString(com.cxincx.jz.R.string.auto_no_permission));
                o();
                return;
            }
            com.cxincx.jz.core.state.d.E(true);
        }
        if (!o1.a.o()) {
            p();
            if (!f2064r) {
                w.x("[auto] no vip, stop");
                com.cxincx.jz.core.state.d.E(false);
                com.cxincx.jz.core.state.d.A(Boolean.FALSE, "open_sms");
                try {
                    Toast.makeText(BaseApplication.f1092a, com.cxincx.jz.R.string.auto_no_vip, 0).show();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
                c0.q(FreeEditionActivity.class, getString(com.cxincx.jz.R.string.auto_no_vip_title), getString(com.cxincx.jz.R.string.auto_no_vip));
                o();
                return;
            }
        }
        AutoConfig autoConfig = AutoConfig.getInstance();
        AccessibilityServiceInfo serviceInfo = getServiceInfo();
        String[] supportPackages = autoConfig.getSupportPackages();
        serviceInfo.packageNames = supportPackages;
        if (supportPackages == null || supportPackages.length == 0) {
            w.x("[auto]packageNames:null");
            w.x("[auto] no support app, stop");
            com.cxincx.jz.core.state.d.E(false);
            try {
                Toast.makeText(BaseApplication.f1092a, com.cxincx.jz.R.string.auto_no_app, 0).show();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            o();
            return;
        }
        serviceInfo.notificationTimeout = 0L;
        j7.c.a("[auto]packageNames:" + Arrays.toString(serviceInfo.packageNames));
        setServiceInfo(serviceInfo);
        AutoWidget.sShowing = false;
        try {
            startForeground(-2, com.cxincx.jz.setting.auto.accessibility.b.c(this, f2065s));
            w.E("[auto]startForeground");
        } catch (SecurityException e11) {
            w.H(e11);
        } catch (Exception e12) {
            d3.b.f(e12);
        }
        this.f2068a = new AutoServiceReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.CLOSE"));
        intentFilter.addAction((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.PAUSE"));
        intentFilter.addAction((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE"));
        intentFilter.addAction((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.SCHEME"));
        intentFilter.addAction(OcrCaptureHelper.ACTION_OCR_CAPTURE);
        com.bumptech.glide.d.j(this, this.f2068a, intentFilter);
        this.f2069b = new DateChangedBroadcastReceiver();
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.TIME_TICK");
        intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter2.addAction("android.intent.action.TIME_SET");
        com.bumptech.glide.d.j(this, this.f2069b, intentFilter2);
        a aVar = new a(1, false);
        this.c = aVar;
        try {
            aVar.f7869b = (WindowManager) getSystemService("window");
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, Build.VERSION.SDK_INT >= 26 ? 2032 : 2003, 24, -2);
            layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START;
            layoutParams.x = 0;
            layoutParams.y = 0;
            View view = new View(this);
            view.setBackgroundColor(0);
            ((WindowManager) aVar.f7869b).addView(view, layoutParams);
            aVar.c = view;
            j7.c.a("add alive view");
        } catch (Exception e13) {
            w.H(e13);
        }
        m();
        l();
        f2066t = true;
        q();
        OcrCaptureHelper.warmUp();
    }
    public final void onTimeout(int i10) {
        super.onTimeout(i10);
        d3.b.b("service_timeout", "value", Build.BRAND + " " + Build.MODEL + " SDK:" + Build.VERSION.SDK_INT);
        d3.b.e("auto service timeout");
        o();
    }

    public final void q() {
        boolean z4 = f2065s;
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        new com.cxincx.jz.setting.auto.accessibility.a(this, z4).f(new Void[0]);
    }
}
