package com.ledger.jz.core.util;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f8644a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8645b;

    public b(String str) {
        this.f8645b = str;
    }
    public final Thread newThread(Runnable runnable) {
        String str = this.f8645b + "Thread(" + this.f8644a.incrementAndGet() + ") " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis()));
        Thread thread = new Thread(runnable, str);
        w.E("newThread " + str);
        return thread;
    }
}
