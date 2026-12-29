package com.ledger.jz.core.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.ledger.base.activity.BaseApplication;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends ContextWrapper {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f8651e = 1000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f8652f = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8654b;
    public final boolean c;
    public final NotificationCompat.Builder d;

    public h(Context context, int i10, String str, int i11, String str2, String str3, boolean z4) {
        super(context);
        this.f8653a = i10;
        this.f8654b = str;
        this.c = z4;
        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), str);
        this.d = builder;
        builder.setSmallIcon(i11);
        this.d.setContentTitle(str2);
        this.d.setContentText(str3);
        j7.c.a("new notification: id=" + i10 + " channel=" + str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, String str, String str2, int i10, String str3) {
        this(context, f8652f++, str, i10, str2, str3, false);
    }

    public final Notification a(NotificationCompat.Builder builder) {
        Notification notificationBuild = builder.build();
        boolean z4 = this.c;
        if (z4) {
            notificationBuild.flags = 2;
        } else {
            notificationBuild.flags = 16;
        }
        try {
            int i10 = Build.VERSION.SDK_INT;
            int i11 = this.f8653a;
            if (i10 < 26) {
                NotificationManagerCompat.from(getApplicationContext()).notify(i11, notificationBuild);
                return notificationBuild;
            }
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            int i12 = z4 ? 1 : 4;
            String str = this.f8654b;
            NotificationChannel notificationChannelC = new NotificationChannel(str, str, i12);
            if (z4) {
                notificationChannelC.setShowBadge(false);
                notificationChannelC.enableLights(false);
            }
            notificationManager.createNotificationChannel(notificationChannelC);
            notificationManager.notify(i11, notificationBuild);
            return notificationBuild;
        } catch (Exception e2) {
            e2.printStackTrace();
            return notificationBuild;
        }
    }

    public final void b(Class cls, Bundle bundle) {
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.setFlags(268435456);
        intent.setClass(BaseApplication.f1092a, cls);
        Context applicationContext = getApplicationContext();
        int i10 = f8651e;
        f8651e = i10 + 1;
        a(this.d.setContentIntent(PendingIntent.getActivity(applicationContext, i10, intent, 201326592)));
    }
}
