package m2;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7636a;

    public k(d dVar) {
        super(dVar);
        this.f7636a = Integer.MIN_VALUE;
    }

    public final long a(long j3) {
        int i10 = this.f7636a;
        if (i10 == 0) {
            return -1L;
        }
        return (i10 == Integer.MIN_VALUE || j3 <= ((long) i10)) ? j3 : i10;
    }
    public final int available() throws IOException {
        int i10 = this.f7636a;
        return i10 == Integer.MIN_VALUE ? super.available() : Math.min(i10, super.available());
    }

    public final void b(long j3) {
        int i10 = this.f7636a;
        if (i10 == Integer.MIN_VALUE || j3 == -1) {
            return;
        }
        this.f7636a = (int) (((long) i10) - j3);
    }
    public final synchronized void mark(int i10) {
        super.mark(i10);
        this.f7636a = i10;
    }
    public final int read() throws IOException {
        if (a(1L) == -1) {
            return -1;
        }
        int i10 = super.read();
        b(1L);
        return i10;
    }
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int iA = (int) a(i11);
        if (iA == -1) {
            return -1;
        }
        int i12 = super.read(bArr, i10, iA);
        b(i12);
        return i12;
    }
    public final synchronized void reset() throws IOException {
        super.reset();
        this.f7636a = Integer.MIN_VALUE;
    }
    public final long skip(long j3) throws IOException {
        long jA = a(j3);
        if (jA == -1) {
            return 0L;
        }
        long jSkip = super.skip(jA);
        b(jSkip);
        return jSkip;
    }
}
