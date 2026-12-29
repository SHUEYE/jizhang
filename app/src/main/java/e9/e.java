package e9;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements Iterable, c9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6233b;
    public final long c;

    public e(long j3, long j4) {
        this.f6232a = j3;
        if (j3 < j4) {
            long j9 = j4 % 1;
            long j10 = j3 % 1;
            long j11 = ((j9 < 0 ? j9 + 1 : j9) - (j10 < 0 ? j10 + 1 : j10)) % 1;
            j4 -= j11 < 0 ? j11 + 1 : j11;
        }
        this.f6233b = j4;
        this.c = 1L;
    }
    public final Iterator iterator() {
        return new f(this.f6232a, this.f6233b, this.c);
    }
}
