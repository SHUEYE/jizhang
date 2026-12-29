package com.ledger.jz.widget.appwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import com.ledger.jz.core.db.h;
import k5.d;
import k5.f;

/* JADX INFO: loaded from: classes3.dex */
public class MiuiWidget2 extends BaseAppWidget {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2444a = 0;
    public final void onReceive(Context context, Intent intent) {
        if (!"miui.appwidget.action.APPWIDGET_UPDATE".equals(intent.getAction())) {
            super.onReceive(context, intent);
        } else {
            onUpdate(context, AppWidgetManager.getInstance(context), intent.getIntArrayExtra("appWidgetIds"));
        }
    }
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (h.w()) {
            new f(d.a(), iArr, context, appWidgetManager).f(new Void[0]);
        }
    }
}
