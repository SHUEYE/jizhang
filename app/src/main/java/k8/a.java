package k8;

import java.util.ArrayDeque;
import n8.f;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l5.a f7195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7196b;
    public final /* synthetic */ b c;

    public a(b bVar) {
        this.c = bVar;
    }
    public final void run() {
        l5.a aVar = this.f7195a;
        Object obj = this.f7196b;
        if (!((f) aVar.f7596b).f7787a.f7785a) {
            try {
                ((f) aVar.f7596b).c.c.b(obj);
            } catch (Error | RuntimeException e2) {
                ((f) aVar.f7596b).getClass();
                RuntimeException runtimeException = new RuntimeException("Observer failed without an ErrorObserver set", e2);
                runtimeException.printStackTrace();
                throw runtimeException;
            }
        }
        this.f7195a = null;
        this.f7196b = null;
        synchronized (((ArrayDeque) this.c.f7198b)) {
            try {
                if (((ArrayDeque) this.c.f7198b).size() < 20) {
                    ((ArrayDeque) this.c.f7198b).add(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
