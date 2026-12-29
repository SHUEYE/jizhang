package com.ledger.jz.setting.auto.accessibility;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.ledger.jz.detail.DetailCreateActivity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.auto.service.AutoService;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f248b;

    public static String a() {
        if (TextUtils.isEmpty(f247a) && TextUtils.isEmpty(f248b)) {
            return "记账";
        }
        if (TextUtils.isEmpty(f247a)) {
            return f248b;
        }
        String str = f247a;
        if (TextUtils.isEmpty(f248b)) {
            return str;
        }
        StringBuilder sbW = androidx.appcompat.app.f.w(str, " · ");
        sbW.append(f248b);
        return sbW.toString();
    }

    public static RemoteViews b(AutoService autoService, boolean z4) {
        boolean zS = f1.b.s(31);
        String strA = a();
        RemoteViews remoteViews = new RemoteViews(autoService.getPackageName(), zS ? com.ledger.jz.R.layout.auto_notify_layout : com.ledger.jz.R.layout.auto_notify_layout_29);
        PendingIntent activity = PendingIntent.getActivity(autoService, 0, autoService.getPackageManager().getLaunchIntentForPackage(autoService.getPackageName()), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        PendingIntent broadcast = PendingIntent.getBroadcast(autoService, 0, new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.PAUSE")), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        int iB = AppConfigEntity.b("auto_notify_action", 0);
        if (iB == 0) {
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.img_logo, broadcast);
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.layout_content, activity);
        } else if (iB == 1) {
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.img_logo, activity);
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.layout_content, broadcast);
        } else {
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.img_logo, activity);
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.layout_content, activity);
        }
        if (AppConfigEntity.a("auto_hide_logo", false)) {
            remoteViews.setViewVisibility(com.ledger.jz.R.id.img_logo, 8);
        } else {
            remoteViews.setViewVisibility(com.ledger.jz.R.id.img_logo, 0);
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        Intent intent = new Intent(autoService, (Class<?>) DetailCreateActivity.class);
        intent.putExtra("INIT_TEMPLATE", true);
        intent.setAction(strValueOf);
        intent.addFlags(8388608);
        PendingIntent activity2 = PendingIntent.getActivity(autoService, 0, intent, 201326592);
        Intent intent2 = new Intent(autoService, (Class<?>) DetailCreateActivity.class);
        intent2.putExtra("INIT_TEMPLATE", false);
        intent2.setAction(strValueOf + "f");
        intent2.addFlags(8388608);
        PendingIntent activity3 = PendingIntent.getActivity(autoService, 0, intent2, 201326592);
        if (AppConfigEntity.a("auto_hide_template", false)) {
            remoteViews.setViewVisibility(com.ledger.jz.R.id.tv_template, 8);
        } else {
            remoteViews.setViewVisibility(com.ledger.jz.R.id.tv_template, 0);
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.tv_template, activity2);
        }
        if (AppConfigEntity.a("auto_hide_create", false)) {
            remoteViews.setViewVisibility(com.ledger.jz.R.id.tv_create, 8);
        } else {
            remoteViews.setViewVisibility(com.ledger.jz.R.id.tv_create, 0);
            remoteViews.setOnClickPendingIntent(com.ledger.jz.R.id.tv_create, activity3);
        }
        if (zS) {
            if (z4) {
                strA = androidx.appcompat.app.f.C("[已暂停]", strA);
            }
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_title, strA);
            return remoteViews;
        }
        if (f1.b.q()) {
            remoteViews.setViewPadding(com.ledger.jz.R.id.root, 0, 0, 0, 0);
        }
        if (z4) {
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_title, autoService.getString(com.ledger.jz.R.string.notify_auto_create_title_pause));
        } else {
            remoteViews.setTextViewText(com.ledger.jz.R.id.tv_title, autoService.getString(com.ledger.jz.R.string.notify_auto_create_title));
        }
        remoteViews.setTextViewText(com.ledger.jz.R.id.tv_content, strA);
        return remoteViews;
    }

    public static Notification c(AutoService autoService, boolean z4) {
        String string;
        int i10;
        if (AppConfigEntity.b("auto_notify_style", 0) == 1 && (i10 = Build.VERSION.SDK_INT) >= 24) {
            if (i10 < 26) {
                NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(autoService);
                NotificationCompat.Builder builder = new NotificationCompat.Builder(autoService, autoService.getString(com.ledger.jz.R.string.notify_channel_auto_create));
                builder.setSmallIcon(com.ledger.jz.R.drawable.ic_action_eco);
                RemoteViews remoteViewsB = b(autoService, z4);
                builder.setCustomContentView(remoteViewsB);
                builder.setCustomBigContentView(remoteViewsB);
                Notification notificationBuild = builder.build();
                notificationBuild.flags = 2;
                notificationManagerCompatFrom.notify(-2, notificationBuild);
                return notificationBuild;
            }
            NotificationManager notificationManager = (NotificationManager) autoService.getSystemService("notification");
            String string2 = autoService.getString(com.ledger.jz.R.string.notify_channel_auto_create);
            NotificationChannel notificationChannelF = new NotificationChannel(string2, string2, NotificationManager.IMPORTANCE_LOW);
            notificationChannelF.setShowBadge(false);
            notificationChannelF.enableLights(false);
            notificationManager.createNotificationChannel(notificationChannelF);
            Notification.Builder builderE = new Notification.Builder(autoService, autoService.getString(com.ledger.jz.R.string.notify_channel_auto_create));
            builderE.setSmallIcon(com.ledger.jz.R.drawable.ic_action_eco);
            RemoteViews remoteViewsB2 = b(autoService, z4);
            builderE.setCustomContentView(remoteViewsB2);
            builderE.setCustomBigContentView(remoteViewsB2);
            Notification notificationBuild2 = builderE.build();
            notificationBuild2.flags = 2;
            notificationManager.notify(-2, notificationBuild2);
            return notificationBuild2;
        }
        String strA = a();
        if (AppConfigEntity.a("auto_notify_only_show_title", false)) {
            if (z4) {
                strA = androidx.appcompat.app.f.C("[已暂停]", strA);
            }
            string = null;
        } else {
            string = autoService.getString(z4 ? com.ledger.jz.R.string.notify_auto_create_title_pause : com.ledger.jz.R.string.notify_auto_create_title);
        }
        com.ledger.jz.core.util.h hVar = new com.ledger.jz.core.util.h(autoService, -2, autoService.getString(com.ledger.jz.R.string.notify_channel_auto_create), com.ledger.jz.R.drawable.ic_action_eco, strA, string, true);
        PendingIntent broadcast = PendingIntent.getBroadcast(autoService, 0, new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.PAUSE")), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        PendingIntent activity = PendingIntent.getActivity(autoService, 0, autoService.getPackageManager().getLaunchIntentForPackage(autoService.getPackageName()), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        Intent intent = new Intent(autoService, (Class<?>) DetailCreateActivity.class);
        intent.putExtra("INIT_TEMPLATE", true);
        intent.setAction(strValueOf);
        intent.addFlags(8388608);
        PendingIntent activity2 = PendingIntent.getActivity(autoService, 0, intent, 201326592);
        Intent intent2 = new Intent(autoService, (Class<?>) DetailCreateActivity.class);
        intent2.putExtra("INIT_TEMPLATE", false);
        intent2.setAction(strValueOf + "f");
        intent2.addFlags(8388608);
        PendingIntent activity3 = PendingIntent.getActivity(autoService, 0, intent2, 201326592);
        hVar.d.addAction(0, autoService.getString(z4 ? com.ledger.jz.R.string.notify_auto_create_action_run : com.ledger.jz.R.string.notify_auto_create_action_pause), broadcast);
        if (!AppConfigEntity.a("auto_hide_template", false)) {
            hVar.d.addAction(0, autoService.getString(com.ledger.jz.R.string.template_title), activity2);
        }
        if (!AppConfigEntity.a("auto_hide_create", false)) {
            hVar.d.addAction(0, autoService.getString(com.ledger.jz.R.string.shortcut_create), activity3);
        }
        return hVar.a(hVar.d.setContentIntent(activity));
    }
}
