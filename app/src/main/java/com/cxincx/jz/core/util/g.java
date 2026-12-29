package com.cxincx.jz.core.util;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f8650a;

    static {
        int iMax = Math.max(4, Runtime.getRuntime().availableProcessors() + 1);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMax, iMax * 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(512), new b("App"));
        f8650a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void a(Runnable runnable) {
        f8650a.execute(runnable);
    }
}
