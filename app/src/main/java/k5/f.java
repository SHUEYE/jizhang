package k5;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.AppWidgetTarget;
import com.ledger.jz.core.db.q;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DecodeFormat;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.widget.appwidget.BaseAppWidget;
import com.ledger.jz.widget.appwidget.MiuiWidget;
import com.ledger.jz.widget.appwidget.MiuiWidget2;
import com.umeng.analytics.pro.bv;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.ledger.jz.core.db.a {
    public final /* synthetic */ ConfigEntity.DataConfig d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f7188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f7189f;
    public final /* synthetic */ AppWidgetManager g;

    public f(ConfigEntity.DataConfig dataConfig, int[] iArr, Context context, AppWidgetManager appWidgetManager) {
        this.d = dataConfig;
        this.f7188e = iArr;
        this.f7189f = context;
        this.g = appWidgetManager;
    }
    public final Object d(Object[] objArr) {
        int i10 = MiuiWidget2.f2444a;
        j7.c.a("MIUIWidget2 initData");
        if (MiuiWidget.f2442a == null) {
            MiuiWidget.f2442a = new w0.d(3);
        }
        w0.d dVar = MiuiWidget.f2442a;
        ConfigEntity.DataConfig dataConfig = this.d;
        dVar.f9213b = com.ledger.jz.utils.b.g(q.o(dataConfig.f1789a1, dataConfig.getBook()));
        MiuiWidget.f2442a.c = com.ledger.jz.utils.b.g(q.o(dataConfig.f1790a2, dataConfig.getBook()));
        MiuiWidget.f2442a.d = com.ledger.jz.utils.b.g(q.o(dataConfig.a3, dataConfig.getBook()));
        if (MiuiWidget.f2443b != -1) {
            return null;
        }
        MiuiWidget.b();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0179  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v27 int, still in use, count: 2, list:
  (r2v27 int) from 0x00be: SWITCH (r2v27 int)
 case -1211678914: goto B:71:0x016e
 case -1211678913: goto B:68:0x0163
 case -1211678912: goto B:65:0x0158
 case -1211678911: goto B:62:0x014d
 case -1211678910: goto B:59:0x0142
 default: goto B:23:0x00c1 A[Catch: Exception -> 0x0093, RegionRef:SW:22]
  (r2v27 int) from 0x00c4: SWITCH (r2v27 int)
 case 99460914: goto B:50:0x0122
 case 99460915: goto B:47:0x0117
 case 99460916: goto B:44:0x010c
 case 99460917: goto B:41:0x0101
 case 99460918: goto B:38:0x00f6
 case 99460919: goto B:35:0x00eb
 case 99460920: goto B:32:0x00e0
 case 99460921: goto B:29:0x00d5
 case 99460922: goto B:26:0x00c9
 default: goto B:25:0x00c7 A[Catch: Exception -> 0x0093, RegionRef:SW:24]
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
    public final void m(Object obj) {
        int i10;
        int i11;
        int i12;
        int i13 = 1;
        int[] iArr = this.f7188e;
        int length = iArr.length;
        int i14 = 0;
        while (i14 < length) {
            int i15 = iArr[i14];
            Context context = this.f7189f;
            AppWidgetManager appWidgetManager = this.g;
            ConfigEntity.DataConfig dataConfig = this.d;
            int i16 = MiuiWidget2.f2444a;
            j7.c.a("MIUIWidget2 updateView id:" + i15 + " true");
            if (MiuiWidget.f2443b == i13) {
                Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i15);
                appWidgetOptions.putString("miuiEditUri", "jz://com.ledger.jz/setting/MiuiWidgetDataSettingActivity2");
                appWidgetManager.updateAppWidgetOptions(i15, appWidgetOptions);
            }
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), com.ledger.jz.R.layout.miui_widget_layout2);
            AccountBookEntity bookEntity = dataConfig.getBookEntity();
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_book, bookEntity.name);
            BaseApplication baseApplication = BaseApplication.f1092a;
            String strR = bookEntity.icon;
            try {
                i10 = i13;
                try {
                    AppWidgetTarget aVar = new AppWidgetTarget(baseApplication, com.ledger.jz.R.id.img, remoteViews, i15);
                    boolean zIsEmpty = TextUtils.isEmpty(strR);
                    if (zIsEmpty) {
                        Glide.with(baseApplication).asBitmap().load(Integer.valueOf(com.ledger.jz.R.drawable.home0)).format(DecodeFormat.PREFER_RGB_565).into(aVar);
                    } else if (bv.aD.equals(strR)) {
                        Glide.with(baseApplication).clear(aVar);
                        remoteViews.setImageViewResource(com.ledger.jz.R.id.img, com.ledger.jz.R.drawable.home_top);
                    } else if (strR.startsWith("home")) {
                        int iHashCode = strR.hashCode();
                        switch (iHashCode) {
                            case -1211678914:
                                if (!strR.equals("home10")) {
                                    i11 = -1;
                                } else {
                                    i11 = 9;
                                }
                                break;
                            case -1211678913:
                                if (!strR.equals("home11")) {
                                    i11 = -1;
                                } else {
                                    i11 = 10;
                                }
                                break;
                            case -1211678912:
                                if (!strR.equals("home12")) {
                                    i11 = -1;
                                } else {
                                    i11 = 11;
                                }
                                break;
                            case -1211678911:
                                if (!strR.equals("home13")) {
                                    i11 = -1;
                                } else {
                                    i11 = 12;
                                }
                                break;
                            case -1211678910:
                                if (!strR.equals("home14")) {
                                    i11 = -1;
                                } else {
                                    i11 = 13;
                                }
                                break;
                            default:
                                switch (strR) {
                                    case "home16":
                                        i11 = 14;
                                        break;
                                    case "home17":
                                        i11 = 15;
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 99460914:
                                                if (!strR.equals("home1")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 0;
                                                }
                                                break;
                                            case 99460915:
                                                if (!strR.equals("home2")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = i10;
                                                }
                                                break;
                                            case 99460916:
                                                if (!strR.equals("home3")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 2;
                                                }
                                                break;
                                            case 99460917:
                                                if (!strR.equals("home4")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 3;
                                                }
                                                break;
                                            case 99460918:
                                                if (!strR.equals("home5")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 4;
                                                }
                                                break;
                                            case 99460919:
                                                if (!strR.equals("home6")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 5;
                                                }
                                                break;
                                            case 99460920:
                                                if (!strR.equals("home7")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 6;
                                                }
                                                break;
                                            case 99460921:
                                                if (!strR.equals("home8")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 7;
                                                }
                                                break;
                                            case 99460922:
                                                if (!strR.equals("home9")) {
                                                    i11 = -1;
                                                } else {
                                                    i11 = 8;
                                                }
                                                break;
                                            default:
                                                i11 = -1;
                                                break;
                                        }
                                }
                                break;
                        }
                        switch (i11) {
                            case 0:
                                i12 = com.ledger.jz.R.drawable.home1;
                                break;
                            case 1:
                                i12 = com.ledger.jz.R.drawable.home2;
                                break;
                            case 2:
                                i12 = com.ledger.jz.R.drawable.home3;
                                break;
                            case 3:
                                i12 = com.ledger.jz.R.drawable.home4;
                                break;
                            case 4:
                                i12 = com.ledger.jz.R.drawable.home5;
                                break;
                            case 5:
                                i12 = com.ledger.jz.R.drawable.home6;
                                break;
                            case 6:
                                i12 = com.ledger.jz.R.drawable.home7;
                                break;
                            case 7:
                                i12 = com.ledger.jz.R.drawable.home8;
                                break;
                            case 8:
                                i12 = com.ledger.jz.R.drawable.home9;
                                break;
                            case 9:
                                i12 = com.ledger.jz.R.drawable.home10;
                                break;
                            case 10:
                                i12 = com.ledger.jz.R.drawable.home11;
                                break;
                            case 11:
                                i12 = com.ledger.jz.R.drawable.home12;
                                break;
                            case 12:
                                i12 = com.ledger.jz.R.drawable.home13;
                                break;
                            case 13:
                                i12 = com.ledger.jz.R.drawable.home14;
                                break;
                            case 14:
                                i12 = com.ledger.jz.R.drawable.home16;
                                break;
                            case 15:
                                i12 = com.ledger.jz.R.drawable.home17;
                                break;
                            default:
                                i12 = com.ledger.jz.R.drawable.home0;
                                break;
                        }
                        Glide.with(baseApplication).asBitmap().load(Integer.valueOf(i12)).format(DecodeFormat.PREFER_RGB_565).into(aVar);
                    } else if (o1.a.f7875i) {
                        if (!strR.startsWith("http")) {
                            strR = h1.a.r(strR);
                        }
                        Glide.with(baseApplication).asBitmap().load(strR).format(DecodeFormat.PREFER_RGB_565).placeholder(com.ledger.jz.R.drawable.home0).into(aVar);
                    } else {
                        Glide.with(baseApplication).asBitmap().load(Integer.valueOf(com.ledger.jz.R.drawable.home0)).format(DecodeFormat.PREFER_RGB_565).into(aVar);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e5) {
                e5.printStackTrace();
                i10 = i13;
            }
            remoteViews.setViewVisibility(com.ledger.jz.R.id.img_mask, 0);
            remoteViews.setViewVisibility(com.ledger.jz.R.id.empty0, 8);
            if (MiuiWidget.f2442a != null) {
                remoteViews.setViewVisibility(com.ledger.jz.R.id.tv_left_title, 0);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout_left_value, 0);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout2, 0);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout3, 0);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.empty1, 8);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout_empty, 8);
                MiuiWidget.c(remoteViews, com.ledger.jz.R.id.tv_left_value, com.ledger.jz.R.id.tv_left_value2, MiuiWidget.f2442a.f9213b);
                MiuiWidget.c(remoteViews, com.ledger.jz.R.id.tv_center_value, com.ledger.jz.R.id.tv_center_value2, MiuiWidget.f2442a.c);
                MiuiWidget.c(remoteViews, com.ledger.jz.R.id.tv_right_value, com.ledger.jz.R.id.tv_right_value2, MiuiWidget.f2442a.d);
                remoteViews.setTextViewText(com.ledger.jz.R.id.tv_left_title, dataConfig.getA1Name());
                remoteViews.setTextViewText(com.ledger.jz.R.id.tv_center_title, dataConfig.getA2Name());
                remoteViews.setTextViewText(com.ledger.jz.R.id.tv_right_title, dataConfig.getA3Name());
            } else {
                remoteViews.setViewVisibility(com.ledger.jz.R.id.tv_left_title, 8);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout_left_value, 8);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout2, 8);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout3, 8);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.empty1, 0);
                remoteViews.setViewVisibility(com.ledger.jz.R.id.layout_empty, 0);
            }
            BaseAppWidget.a(context, dataConfig, remoteViews);
            try {
                appWidgetManager.updateAppWidget(i15, remoteViews);
            } catch (Exception e10) {
                d3.b.f(e10);
            }
            i14++;
            i13 = i10;
        }
    }
}
