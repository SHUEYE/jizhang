package a8;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f50a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [a8.f.h():void, x3.d.g(boolean):void] */
    public /* synthetic */ d(f fVar) {
        this.f50a = fVar;
    }

    public void a(long j3) {
        if (j3 != 0) {
            this.f50a.f57i = j3 - (System.currentTimeMillis() / 1000);
            int i10 = f.f53k;
            long j4 = this.f50a.f57i;
        } else {
            this.f50a.f57i = 0L;
        }
        if (c8.d.f359b == null) {
            synchronized (c8.d.class) {
                try {
                    if (c8.d.f359b == null) {
                        c8.d.f359b = new c8.d(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c8.d dVar = c8.d.f359b;
        long j9 = this.f50a.f57i;
        dVar.getClass();
        System.currentTimeMillis();
    }
}
