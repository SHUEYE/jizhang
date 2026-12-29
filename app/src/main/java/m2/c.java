package m2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7625b;

    public c(InputStream inputStream, long j3) {
        super(inputStream);
        this.f7624a = j3;
    }

    public final void a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f7625b += i10;
            return;
        }
        long j3 = this.f7625b;
        long j4 = this.f7624a;
        if (j4 - j3 <= 0) {
            return;
        }
        throw new IOException("Failed to read all expected data, expected: " + j4 + ", but read: " + this.f7625b);
    }
    public final synchronized int available() throws IOException {
        return (int) Math.max(this.f7624a - ((long) this.f7625b), this.in.available());
    }
    public final synchronized int read() throws IOException {
        int i10;
        i10 = super.read();
        a(i10 >= 0 ? 1 : -1);
        return i10;
    }
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
    public final synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        i12 = super.read(bArr, i10, i11);
        a(i12);
        return i12;
    }
}
