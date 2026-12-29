package com.ledger.jz.setting.auto.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.WorkRequest;
import b7.a;
import com.ledger.jz.widget.appwidget.AppWidget;
import j7.c;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public class DateChangedBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Calendar f2082a = Calendar.getInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2083b;

    public DateChangedBroadcastReceiver() {
        this.f2083b = a.f280l == -1248529104;
    }
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null && (context instanceof AutoService)) {
            String action = intent.getAction();
            action.getClass();
            switch (action) {
                case "android.intent.action.TIME_TICK":
                case "android.intent.action.TIMEZONE_CHANGED":
                case "android.intent.action.TIME_SET":
                    Calendar calendar = Calendar.getInstance();
                    if (calendar.get(1) != this.f2082a.get(1) || calendar.get(2) != this.f2082a.get(2) || calendar.get(5) != this.f2082a.get(5)) {
                        c.a("DateChangedBroadcastReceiver changed");
                        try {
                            ((AutoService) context).q();
                            break;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        AppWidget.c(false, false);
                        this.f2082a = calendar;
                        break;
                    } else if (this.f2083b && Math.abs(calendar.getTimeInMillis() - this.f2082a.getTimeInMillis()) >= WorkRequest.MAX_BACKOFF_MILLIS) {
                        c.a("DateChangedBroadcastReceiver 5 hour");
                        try {
                            ((AutoService) context).q();
                            break;
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                        this.f2082a = calendar;
                        break;
                    }
                    break;
            }
        }
    }
}
