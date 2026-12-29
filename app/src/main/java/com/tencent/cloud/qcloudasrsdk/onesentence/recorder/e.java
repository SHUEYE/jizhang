package com.tencent.cloud.qcloudasrsdk.onesentence.recorder;

import android.os.Handler;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements Runnable {
    public Handler c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4648a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f4649b = null;
    public Exception d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CountDownLatch f4650e = new CountDownLatch(1);

    public e(Handler handler) {
        this.c = handler;
        if (handler.getLooper().getThread().getId() != Thread.currentThread().getId()) {
            throw new RuntimeException("Resumable must construct in Co Thread");
        }
        this.c = handler;
        handler.post(this);
    }

    public abstract int a(int i10);

    public final void b(int i10) {
        this.c.post(this);
    }
    public final void run() {
        Handler handler = this.c;
        if (handler.getLooper().getThread().getId() != Thread.currentThread().getId()) {
            throw new RuntimeException("Resumable must run in Co Thread");
        }
        int i10 = this.f4648a;
        if (i10 != -1) {
            this.f4648a = a(i10);
            return;
        }
        this.f4650e.countDown();
        d dVar = this.f4649b;
        if (dVar != null) {
            handler.post(dVar);
            this.f4649b = null;
        }
    }
}
