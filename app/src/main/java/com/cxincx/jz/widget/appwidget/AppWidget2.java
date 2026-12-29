package com.cxincx.jz.widget.appwidget;

import android.R;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.ConfigEntity;
import f1.b;
import k5.c;
import k5.d;

/* JADX INFO: loaded from: classes3.dex */
public class AppWidget2 extends BaseAppWidget {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2441a = 0;

    public static void b(Context context, AppWidgetManager appWidgetManager, int[] iArr, boolean z4) {
        ConfigEntity.DataConfig dataConfigA = d.a();
        if (z4) {
            for (int i10 : iArr) {
                c(context, appWidgetManager, i10, dataConfigA, false);
            }
        }
        new c(dataConfigA, iArr, context, appWidgetManager).f(new Void[0]);
    }

    public static void c(Context context, AppWidgetManager appWidgetManager, int i10, ConfigEntity.DataConfig dataConfig, boolean z4) {
        w0.d dVar;
        int color;
        j7.c.a("AppWidget2 updateView id:" + i10 + " " + z4);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), dataConfig.style == 2 ? com.cxincx.jz.R.layout.app_widget_layout2_auto : com.cxincx.jz.R.layout.app_widget_layout2);
        int i11 = dataConfig.style;
        if (i11 != 2) {
            if (i11 == 0) {
                remoteViews.setImageViewResource(com.cxincx.jz.R.id.img_bg, com.cxincx.jz.R.drawable.bg_app_widget2);
                color = context.getColor(com.cxincx.jz.R.color.app_widget_text_secondary);
            } else {
                remoteViews.setImageViewResource(com.cxincx.jz.R.id.img_bg, com.cxincx.jz.R.drawable.bg_app_widget_dark2);
                color = context.getColor(n2.c.white_70);
            }
            remoteViews.setTextColor(com.cxincx.jz.R.id.tv_left_title, color);
            remoteViews.setTextColor(com.cxincx.jz.R.id.tv_center_title, color);
            remoteViews.setTextColor(com.cxincx.jz.R.id.tv_right_title, color);
            remoteViews.setTextColor(com.cxincx.jz.R.id.tv_left_value, dataConfig.getTextColor(context, dataConfig.f1789a1));
            remoteViews.setTextColor(com.cxincx.jz.R.id.tv_center_value, dataConfig.getTextColor(context, dataConfig.f1790a2));
            remoteViews.setTextColor(com.cxincx.jz.R.id.tv_right_value, dataConfig.getTextColor(context, dataConfig.a3));
        }
        remoteViews.setViewPadding(R.id.background, 0, 0, 0, dataConfig.match ? 0 : b.j(BaseApplication.f1092a, 40.0f));
        remoteViews.setInt(com.cxincx.jz.R.id.img_bg, "setAlpha", (int) ((dataConfig.alpha / 100.0f) * 255.0f));
        remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_left_title, dataConfig.getA1Name());
        remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_center_title, dataConfig.getA2Name());
        remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_right_title, dataConfig.getA3Name());
        if (!z4 || (dVar = AppWidget.f2440a) == null) {
            remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_left_value, "...");
            remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_center_value, "...");
            remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_right_value, "...");
        } else {
            remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_left_value, dVar.f9213b);
            remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_center_value, AppWidget.f2440a.c);
            remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_right_value, AppWidget.f2440a.d);
        }
        BaseAppWidget.a(context, dataConfig, remoteViews);
        appWidgetManager.updateAppWidget(i10, remoteViews);
    }
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (com.cxincx.jz.core.db.h.w()) {
            b(context, appWidgetManager, iArr, false);
        }
    }
}
