package e9;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Iterable, c9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6229b;
    public final int c;

    public b(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f6228a = i10;
        this.f6229b = com.bumptech.glide.d.h(i10, i11, i12);
        this.c = i12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (isEmpty() && ((b) obj).isEmpty()) {
            return true;
        }
        b bVar = (b) obj;
        return this.f6228a == bVar.f6228a && this.f6229b == bVar.f6229b && this.c == bVar.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f6228a * 31) + this.f6229b) * 31) + this.c;
    }

    public boolean isEmpty() {
        int i10 = this.c;
        int i11 = this.f6229b;
        int i12 = this.f6228a;
        if (i10 > 0) {
            return i12 > i11;
        }
        return i12 < i11;
    }
    public final Iterator iterator() {
        return new c(this.f6228a, this.f6229b, this.c);
    }

    public String toString() {
        StringBuilder sb;
        int i10 = this.f6229b;
        int i11 = this.f6228a;
        int i12 = this.c;
        if (i12 > 0) {
            sb = new StringBuilder();
            sb.append(i11);
            sb.append("..");
            sb.append(i10);
            sb.append(" step ");
            sb.append(i12);
        } else {
            sb = new StringBuilder();
            sb.append(i11);
            sb.append(" downTo ");
            sb.append(i10);
            sb.append(" step ");
            sb.append(-i12);
        }
        return sb.toString();
    }
}
