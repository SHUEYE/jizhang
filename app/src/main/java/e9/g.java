package e9;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends e implements a {
    public static final g d = new g(1, 0);

    public g(long j3, long j4) {
        super(j3, j4);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        long j3 = this.f6232a;
        long j4 = this.f6233b;
        if (j3 > j4) {
            g gVar = (g) obj;
            if (gVar.f6232a > gVar.f6233b) {
                return true;
            }
        }
        g gVar2 = (g) obj;
        return j3 == gVar2.f6232a && j4 == gVar2.f6233b;
    }
    public final Comparable getEndInclusive() {
        return Long.valueOf(this.f6233b);
    }
    public final Comparable getStart() {
        return Long.valueOf(this.f6232a);
    }

    public final int hashCode() {
        long j3 = this.f6232a;
        long j4 = this.f6233b;
        if (j3 > j4) {
            return -1;
        }
        return (int) ((((long) 31) * (j3 ^ (j3 >>> 32))) + ((j4 >>> 32) ^ j4));
    }

    public final String toString() {
        return this.f6232a + ".." + this.f6233b;
    }
}
