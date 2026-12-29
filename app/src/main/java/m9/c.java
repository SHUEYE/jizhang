package m9;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f7678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7679b = new byte[1];

    public c() {
        this.f7678a = null;
    }

    public c(b bVar) {
        this.f7678a = bVar;
    }

    public void a(PushbackInputStream pushbackInputStream, int i10) {
        this.f7678a.a(pushbackInputStream, i10);
    }

    public int b(PushbackInputStream pushbackInputStream) throws IOException {
        return 0;
    }
    public void close() throws IOException {
        this.f7678a.close();
    }
    public int read() throws IOException {
        byte[] bArr = this.f7679b;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f7678a.read(bArr, i10, i11);
    }
}
