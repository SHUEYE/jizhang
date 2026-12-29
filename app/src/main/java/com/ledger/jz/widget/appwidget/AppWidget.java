package com.ledger.jz.widget.appwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.ledger.jz.entity.ConfigEntity;
import j7.c;
import k5.a;
import k5.b;
import com.ledger.jz.core.util.i;
import w0.d;

/* JADX INFO: loaded from: classes3.dex */
public class AppWidget extends BaseAppWidget {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f2440a;

    public static void b() {
        c(false, true);
    }

    public static void c(boolean z4, boolean z7) {
        i.t(new a(z7, z4));
    }

    public static void d(Context context, AppWidgetManager appWidgetManager, int[] iArr, boolean z4) {
        ConfigEntity.DataConfig dataConfigA = k5.d.a();
        if (z4) {
            for (int i10 : iArr) {
                e(context, appWidgetManager, i10, dataConfigA, false);
            }
        }
        new b(dataConfigA, iArr, context, appWidgetManager).f(new Void[0]);
    }

    public static void e(Context context, AppWidgetManager appWidgetManager, int i10, ConfigEntity.DataConfig dataConfig, boolean z4) {
        d dVar;
        int color;
        c.a("AppWidget updateView id:" + i10 + " " + z4);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), dataConfig.style == 2 ? com.ledger.jz.R.layout.app_widget_layout_auto : com.ledger.jz.R.layout.app_widget_layout);
        int i11 = dataConfig.style;
        if (i11 != 2) {
            if (i11 == 0) {
                remoteViews.setImageViewResource(com.ledger.jz.R.id.img_bg, com.ledger.jz.R.drawable.bg_app_widget);
                color = context.getColor(com.ledger.jz.R.color.app_widget_text_secondary);
            } else {
                remoteViews.setImageViewResource(com.ledger.jz.R.id.img_bg, com.ledger.jz.R.drawable.bg_app_widget_dark);
                color = context.getColor(n2.c.white_70);
            }
            remoteViews.setTextColor(com.ledger.jz.R.id.tv_left_title, color);
            remoteViews.setTextColor(com.ledger.jz.R.id.tv_center_title, color);
            remoteViews.setTextColor(com.ledger.jz.R.id.tv_right_title, color);
            remoteViews.setTextColor(com.ledger.jz.R.id.tv_left_value, dataConfig.getTextColor(context, dataConfig.f1789a1));
            remoteViews.setTextColor(com.ledger.jz.R.id.tv_center_value, dataConfig.getTextColor(context, dataConfig.f1790a2));
            remoteViews.setTextColor(com.ledger.jz.R.id.tv_right_value, dataConfig.getTextColor(context, dataConfig.a3));
        }
        remoteViews.setInt(com.ledger.jz.R.id.img_bg, "setAlpha", (int) ((dataConfig.alpha / 100.0f) * 255.0f));
        remoteViews.setTextViewText(com.ledger.jz.R.id.tv_left_title, dataConfig.getA1Name());
        remoteViews.setTextViewText(com.ledger.jz.R.id.tv_center_title, dataConfig.getA2Name());
        remoteViews.setTextViewText(com.ledger.jz.R.id.tv_right_title, dataConfig.getA3Name());
        if (!z4 || (dVar = f2440a) == null) {
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_left_value, "...");
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_center_value, "...");
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_right_value, "...");
        } else {
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_left_value, dVar.f9213b);
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_center_value, f2440a.c);
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_right_value, f2440a.d);
        }
        BaseAppWidget.a(context, dataConfig, remoteViews);
        appWidgetManager.updateAppWidget(i10, remoteViews);
    }
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (com.ledger.jz.core.db.h.w()) {
            d(context, appWidgetManager, iArr, false);
        }
    }
}
