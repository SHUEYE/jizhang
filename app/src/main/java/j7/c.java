package j7;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6677a = new d(0);

    public static void a(Object obj) {
        f6677a.n(obj);
    }

    public static d b(String str) {
        d dVar = f6677a;
        ((ThreadLocal) dVar.f6679b).set(str);
        return dVar;
    }
}
