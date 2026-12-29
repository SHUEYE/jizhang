package com.cxincx.jz.widget.appwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseApplication;
import j7.c;
import k5.e;
import w0.d;

/* JADX INFO: loaded from: classes3.dex */
public class MiuiWidget extends BaseAppWidget {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f2442a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f2443b = -1;

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x001a */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static void b() {
        int i10 = 0;
        i10 = 0;
        try {
            Bundle bundleCall = BaseApplication.f1092a.getContentResolver().call(Uri.parse("content://com.miui.personalassistant.widget.external"), "isMiuiWidgetSupported", (String) null, (Bundle) null);
            if (bundleCall != null) {
                i10 = bundleCall.getBoolean("isMiuiWidgetSupported") ? 1 : 0;
            }
        } catch (Exception unused) {
        }
        f2443b = i10;
        c.a("isMiuiWidgetSupported " + f2443b);
    }

    public static void c(RemoteViews remoteViews, int i10, int i11, String str) {
        if (str == null) {
            return;
        }
        if (str.indexOf(".") != -1) {
            remoteViews.setTextViewText(i10, str.substring(0, str.indexOf(".")));
            remoteViews.setTextViewText(i11, str.substring(str.indexOf(".")));
        } else {
            remoteViews.setTextViewText(i10, str);
            remoteViews.setTextViewText(i11, "");
        }
    }
    public final void onReceive(Context context, Intent intent) {
        if (!"miui.appwidget.action.APPWIDGET_UPDATE".equals(intent.getAction())) {
            super.onReceive(context, intent);
        } else {
            onUpdate(context, AppWidgetManager.getInstance(context), intent.getIntArrayExtra("appWidgetIds"));
        }
    }
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (h.w()) {
            new e(k5.d.a(), iArr, context, appWidgetManager).f(new Void[0]);
        }
    }
}
