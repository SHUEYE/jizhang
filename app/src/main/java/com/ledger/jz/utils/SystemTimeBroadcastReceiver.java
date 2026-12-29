package com.ledger.jz.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ledger.jz.widget.appwidget.AppWidget;
import java.util.Calendar;
import kotlin.reflect.w;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class SystemTimeBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Calendar f2406a = Calendar.getInstance();

    public final void a() {
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        if (o1.a.f7875i && o1.a.g && o1.a.f7873f > 0 && (timeInMillis > o1.a.f7873f || timeInMillis <= 1784107449536L)) {
            o1.a.g = false;
            o1.a.f7874h = 0L;
            w.K("time out");
        }
        if (calendar.get(1) != this.f2406a.get(1) || calendar.get(2) != this.f2406a.get(2)) {
            w.K("month has changed, update data!");
            AppWidget.b();
            g.a(new com.ledger.jz.core.db.e(13));
            g.a(new com.ledger.jz.core.db.e(19));
            da.e.b().e(new f(1));
            this.f2406a = calendar;
            return;
        }
        if (calendar.get(5) != this.f2406a.get(5)) {
            w.K("day has changed, update data!");
            AppWidget.b();
            g.a(new com.ledger.jz.core.db.e(13));
            g.a(new com.ledger.jz.core.db.e(19));
            da.e.b().e(new f(0));
            this.f2406a = calendar;
        }
    }
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "android.intent.action.TIME_TICK":
            case "android.intent.action.TIMEZONE_CHANGED":
            case "android.intent.action.TIME_SET":
                a();
                break;
        }
    }
}
