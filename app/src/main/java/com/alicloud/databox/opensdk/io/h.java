package com.alicloud.databox.opensdk.io;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadGroup f539a = Thread.currentThread().getThreadGroup();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f540b = new AtomicInteger(0);
    public final /* synthetic */ String c;

    public h(String str) {
        this.c = str;
    }
    public final Thread newThread(Runnable runnable) {
        return new Thread(this.f539a, runnable, this.c + '-' + this.f540b.getAndIncrement(), 0L);
    }
}
