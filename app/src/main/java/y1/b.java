package y1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9484b;
    public c c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f9485e;

    public b(a aVar, String str, boolean z4) {
        c cVar = c.f9486a;
        this.f9485e = new AtomicInteger();
        this.f9483a = aVar;
        this.f9484b = str;
        this.c = cVar;
        this.d = z4;
    }
    public final Thread newThread(Runnable runnable) {
        o1.c cVar = new o1.c(11, this, runnable);
        this.f9483a.getClass();
        Thread aVar = new Thread(cVar);
        aVar.setName("glide-" + this.f9484b + "-thread-" + this.f9485e.getAndIncrement());
        return aVar;
    }
}
