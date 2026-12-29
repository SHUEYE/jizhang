package m2;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f7637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f7638b;
    public Class c;

    public l(Class cls, Class cls2, Class cls3) {
        this.f7637a = cls;
        this.f7638b = cls2;
        this.c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f7637a.equals(lVar.f7637a) && this.f7638b.equals(lVar.f7638b) && n.b(this.c, lVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.f7638b.hashCode() + (this.f7637a.hashCode() * 31)) * 31;
        Class cls = this.c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f7637a + ", second=" + this.f7638b + '}';
    }
}
