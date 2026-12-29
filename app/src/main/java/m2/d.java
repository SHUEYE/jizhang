package m2;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends InputStream implements AutoCloseable {
    public static final ArrayDeque c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f7626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f7627b;

    static {
        char[] cArr = n.f7640a;
        c = new ArrayDeque(0);
    }

    public final void a() {
        this.f7627b = null;
        this.f7626a = null;
        ArrayDeque arrayDeque = c;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }
    public final int available() throws IOException {
        return this.f7626a.available();
    }
    public final void close() throws IOException {
        this.f7626a.close();
    }
    public final void mark(int i10) {
        this.f7626a.mark(i10);
    }
    public final boolean markSupported() {
        this.f7626a.getClass();
        return true;
    }
    public final int read() throws IOException {
        try {
            return this.f7626a.read();
        } catch (IOException e2) {
            this.f7627b = e2;
            throw e2;
        }
    }
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f7626a.read(bArr);
        } catch (IOException e2) {
            this.f7627b = e2;
            throw e2;
        }
    }
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f7626a.read(bArr, i10, i11);
        } catch (IOException e2) {
            this.f7627b = e2;
            throw e2;
        }
    }
    public final synchronized void reset() throws IOException {
        this.f7626a.reset();
    }
    public final long skip(long j3) throws IOException {
        try {
            return this.f7626a.skip(j3);
        } catch (IOException e2) {
            this.f7627b = e2;
            throw e2;
        }
    }
}
