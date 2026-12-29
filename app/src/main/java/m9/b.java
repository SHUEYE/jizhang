package m9;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import net.lingala.zip4j.model.enums.CompressionMethod;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f7676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i9.c f7677b;
    public byte[] c;
    public final byte[] d = new byte[1];

    public b(j jVar, o9.f fVar, char[] cArr, int i10, boolean z4) {
        this.f7676a = jVar;
        i9.c dec = null;
        try {
            dec = b(fVar, cArr, z4);
        } catch (IOException ignored) {
        }
        this.f7677b = dec;
        if (CompressionMethod.DEFLATE.equals(fVar.f7969e)) {
            this.c = new byte[i10];
        }
    }

    public void a(PushbackInputStream pushbackInputStream, int i10) {
    }

    public abstract i9.c b(o9.f fVar, char[] cArr, boolean z4) throws IOException;
    public final void close() throws IOException {
        this.f7676a.close();
    }

    public final void d(byte[] bArr) throws IOException {
        PushbackInputStream pushbackInputStream = this.f7676a.f7688a;
        int i10 = pushbackInputStream.read(bArr);
        if (i10 == -1) {
            throw new IOException("Unexpected EOF reached when trying to read stream");
        }
        if (i10 != bArr.length) {
            int length = bArr.length - i10;
            int i11 = 0;
            for (int i12 = 0; i10 < bArr.length && i11 != -1 && i12 < 15; i12++) {
                i11 += pushbackInputStream.read(bArr, i10, length);
                if (i11 > 0) {
                    i10 += i11;
                    length -= i11;
                }
            }
            if (i10 != bArr.length) {
                throw new IOException("Cannot read fully into byte buffer");
            }
        }
    }
    public int read() throws IOException {
        byte[] bArr = this.d;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iS = this.f7676a.read(bArr, i10, i11);
        if (iS > 0) {
            byte[] bArr2 = this.c;
            if (bArr2 != null) {
                System.arraycopy(bArr, 0, bArr2, 0, iS);
            }
            if (this.f7677b != null) {
                this.f7677b.b(i10, iS, bArr);
            }
        }
        return iS;
    }
}
