package e9;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends b implements a {
    public static final d d = new d(1, 0, 1);

    public d(int i10, int i11) {
        super(i10, i11, 1);
    }

    public d(int i10, int i11, int i12) {
        super(i10, i11, i12);
    }

    public final boolean a(int i10) {
        return this.f6228a <= i10 && i10 <= this.f6229b;
    }
    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        if (this.f6228a == dVar.f6228a) {
            return this.f6229b == dVar.f6229b;
        }
        return false;
    }
    public final Comparable getEndInclusive() {
        return Integer.valueOf(this.f6229b);
    }
    public final Comparable getStart() {
        return Integer.valueOf(this.f6228a);
    }
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f6228a * 31) + this.f6229b;
    }
    public final boolean isEmpty() {
        return this.f6228a > this.f6229b;
    }
    public final String toString() {
        return this.f6228a + ".." + this.f6229b;
    }
}
