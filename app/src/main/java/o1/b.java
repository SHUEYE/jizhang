package o1;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f7877b;

    public b(g gVar, Object obj) {
        this.f7877b = gVar;
        this.f7876a = obj;
    }

    public final void a(String str) {
        this.f7877b.g = str;
        synchronized (this.f7876a) {
            try {
                this.f7876a.notify();
            } catch (Throwable th) {
            }
        }
    }
}
