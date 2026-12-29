package n8;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements a, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f7793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f7794b;

    public h(a aVar) {
        this.f7793a = new WeakReference(aVar);
    }
    public final a a() {
        return (a) this.f7793a.get();
    }
    public final void b(Object obj) {
        a aVar = (a) this.f7793a.get();
        if (aVar != null) {
            aVar.b(obj);
        } else {
            this.f7794b.a();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        a aVar = (a) this.f7793a.get();
        if (aVar == null || aVar != ((h) obj).f7793a.get()) {
            return super.equals(obj);
        }
        return true;
    }

    public final int hashCode() {
        a aVar = (a) this.f7793a.get();
        return aVar != null ? aVar.hashCode() : super.hashCode();
    }
}
