package y1;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f9487b = TimeUnit.SECONDS.toMillis(10);
    public static volatile int c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f9488a;

    public d(ThreadPoolExecutor threadPoolExecutor) {
        this.f9488a = threadPoolExecutor;
    }
    public final boolean awaitTermination(long j3, TimeUnit timeUnit) throws InterruptedException {
        return this.f9488a.awaitTermination(j3, timeUnit);
    }
    public final /* synthetic */ void close() {
        this.f9488a.shutdown();
    }
    public final void execute(Runnable runnable) {
        this.f9488a.execute(runnable);
    }
    public final List invokeAll(Collection collection) throws InterruptedException {
        return this.f9488a.invokeAll(collection);
    }
    public final List invokeAll(Collection collection, long j3, TimeUnit timeUnit) throws InterruptedException {
        return this.f9488a.invokeAll(collection, j3, timeUnit);
    }
    public final Object invokeAny(Collection collection) throws InterruptedException, java.util.concurrent.ExecutionException {
        return this.f9488a.invokeAny(collection);
    }
    public final Object invokeAny(Collection collection, long j3, TimeUnit timeUnit) throws InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        return this.f9488a.invokeAny(collection, j3, timeUnit);
    }
    public final boolean isShutdown() {
        return this.f9488a.isShutdown();
    }
    public final boolean isTerminated() {
        return this.f9488a.isTerminated();
    }
    public final void shutdown() {
        this.f9488a.shutdown();
    }
    public final List shutdownNow() {
        return this.f9488a.shutdownNow();
    }
    public final Future submit(Runnable runnable) {
        return this.f9488a.submit(runnable);
    }
    public final Future submit(Runnable runnable, Object obj) {
        return this.f9488a.submit(runnable, obj);
    }
    public final Future submit(Callable callable) {
        return this.f9488a.submit(callable);
    }

    public final String toString() {
        return this.f9488a.toString();
    }
}
