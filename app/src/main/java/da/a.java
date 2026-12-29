package da;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0.a f6158a = new o0.a(15, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f6159b;
    public volatile boolean c;

    public a(e eVar) {
        this.f6159b = eVar;
    }
    public final void run() {
        while (true) {
            try {
                try {
                    j jVarW = this.f6158a.w();
                    if (jVarW == null) {
                        synchronized (this) {
                            jVarW = this.f6158a.v();
                            if (jVarW == null) {
                                this.c = false;
                                this.c = false;
                                return;
                            }
                        }
                    }
                    this.f6159b.c(jVarW);
                } catch (Exception e2) {
                    this.f6159b.f6180q.o(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e2);
                    this.c = false;
                    return;
                }
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }
}
