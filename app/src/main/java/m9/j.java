package m9;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PushbackInputStream f7688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7689b;
    public byte[] c;
    public long d;
    public final void close() throws IOException {
        this.f7688a.close();
    }
    public final int read() throws IOException {
        byte[] bArr = this.c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0];
    }
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long j3 = this.d;
        if (j3 != -1) {
            long j4 = this.f7689b;
            if (j4 >= j3) {
                return -1;
            }
            long j9 = j3 - j4;
            if (i11 > j9) {
                i11 = (int) j9;
            }
        }
        int i12 = this.f7688a.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f7689b += (long) i12;
        }
        return i12;
    }
}
