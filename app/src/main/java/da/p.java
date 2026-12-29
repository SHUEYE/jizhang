package da;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f6202b;
    public volatile boolean c = true;

    public p(Object obj, m mVar) {
        this.f6201a = obj;
        this.f6202b = mVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f6201a == pVar.f6201a && this.f6202b.equals(pVar.f6202b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6202b.f6194f.hashCode() + this.f6201a.hashCode();
    }
}
