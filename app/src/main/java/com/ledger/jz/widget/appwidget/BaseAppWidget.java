package com.ledger.jz.widget.appwidget;

import android.R;
import android.app.PendingIntent;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.ledger.jz.detail.DetailCreateActivity;
import com.ledger.jz.entity.ConfigEntity;
import f1.b;

/* JADX INFO: loaded from: classes3.dex */
public class BaseAppWidget extends AppWidgetProvider {
    public static void a(Context context, ConfigEntity.DataConfig dataConfig, RemoteViews remoteViews) {
        PendingIntent activity;
        if (dataConfig.action != 2) {
            remoteViews.setViewVisibility(com.ledger.jz.R.id.layout_click, 8);
            if (dataConfig.action == 1 || !com.ledger.jz.core.db.h.w()) {
                activity = PendingIntent.getActivity(context, 0, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            } else {
                Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
                if (!b.p()) {
                    intent.addFlags(8388608);
                }
                activity = PendingIntent.getActivity(context, 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            }
            remoteViews.setOnClickPendingIntent(R.id.background, activity);
            return;
        }
        remoteViews.setViewVisibility(com.ledger.jz.R.id.layout_click, 0);
        PendingIntent activity2 = PendingIntent.getActivity(context, 0, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.layout_left, activity2);
        if (!com.ledger.jz.core.db.h.w()) {
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.layout_right, activity2);
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) DetailCreateActivity.class);
        if (!b.p()) {
            intent2.addFlags(8388608);
        }
        remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.layout_right, PendingIntent.getActivity(context, 0, intent2, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL));
    }
}
