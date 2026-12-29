package com.ledger.base.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.ledger.jz.core.util.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseForegroundService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1110a;

    public abstract void a(Intent intent);
    public final IBinder onBind(Intent intent) {
        return null;
    }
    public void onCreate() {
        super.onCreate();
        this.f1110a = false;
        i.m().postDelayed(new o1.i(4, this), 500L);
    }
    public void onDestroy() {
        try {
            stopForeground(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.onDestroy();
    }
    public final int onStartCommand(Intent intent, int i10, int i11) {
        this.f1110a = true;
        a(intent);
        return 2;
    }
    public final void onTimeout(int i10) {
        super.onTimeout(i10);
        d3.b.f(new Exception(getClass().getSimpleName().concat(" onTimeout")));
        stopSelf();
    }
}
