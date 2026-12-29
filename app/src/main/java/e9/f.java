package e9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Iterator<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6235b;
    public boolean c;
    public long d;

    public f(long j3, long j4, long j9) {
        this.f6234a = j9;
        this.f6235b = j4;
        boolean z4 = false;
        if (j9 <= 0 ? j3 >= j4 : j3 <= j4) {
            z4 = true;
        }
        this.c = z4;
        this.d = z4 ? j3 : j4;
    }
    public final boolean hasNext() {
        return this.c;
    }
    public final Long next() {
        return Long.valueOf(nextLong());
    }
    public final long nextLong() {
        long j3 = this.d;
        if (j3 != this.f6235b) {
            this.d = this.f6234a + j3;
            return j3;
        }
        if (!this.c) {
            throw new NoSuchElementException();
        }
        this.c = false;
        return j3;
    }
}
