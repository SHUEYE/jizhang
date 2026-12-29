package m2;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f7621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7622b = -1;

    public a(ByteBuffer byteBuffer) {
        this.f7621a = byteBuffer;
    }
    public final int available() {
        return this.f7621a.remaining();
    }
    public final synchronized void mark(int i10) {
        this.f7622b = this.f7621a.position();
    }
    public final boolean markSupported() {
        return true;
    }
    public final int read() {
        ByteBuffer byteBuffer = this.f7621a;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }
    public final int read(byte[] bArr, int i10, int i11) {
        ByteBuffer byteBuffer = this.f7621a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i11, byteBuffer.remaining());
        byteBuffer.get(bArr, i10, iMin);
        return iMin;
    }
    public final synchronized void reset() throws IOException {
        int i10 = this.f7622b;
        if (i10 == -1) {
            throw new IOException("Cannot reset to unset mark position");
        }
        this.f7621a.position(i10);
    }
    public final long skip(long j3) {
        ByteBuffer byteBuffer = this.f7621a;
        if (!byteBuffer.hasRemaining()) {
            return -1L;
        }
        long jMin = Math.min(j3, byteBuffer.remaining());
        byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
        return jMin;
    }
}
