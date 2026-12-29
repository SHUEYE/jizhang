package t1;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f9022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f9023b;
    public byte[] c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9024e;

    public e(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(f.f9025a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f9022a = fileInputStream;
        this.f9023b = charset;
        this.c = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String a() {
        int i10;
        synchronized (this.f9022a) {
            try {
                byte[] bArr = this.c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.d >= this.f9024e) {
                    int i11 = this.f9022a.read(bArr, 0, bArr.length);
                    if (i11 == -1) {
                        throw new EOFException();
                    }
                    this.d = 0;
                    this.f9024e = i11;
                }
                for (int i12 = this.d; i12 != this.f9024e; i12++) {
                    byte[] bArr2 = this.c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.d;
                        if (i12 != i13) {
                            i10 = i12 - 1;
                            if (bArr2[i10] != 13) {
                                i10 = i12;
                            }
                        } else {
                            i10 = i12;
                        }
                        String str = new String(bArr2, i13, i10 - i13, this.f9023b.name());
                        this.d = i12 + 1;
                        return str;
                    }
                }
                d dVar = new d(this, (this.f9024e - this.d) + 80);
                while (true) {
                    byte[] bArr3 = this.c;
                    int i14 = this.d;
                    dVar.write(bArr3, i14, this.f9024e - i14);
                    this.f9024e = -1;
                    byte[] bArr4 = this.c;
                    int i15 = this.f9022a.read(bArr4, 0, bArr4.length);
                    if (i15 == -1) {
                        throw new EOFException();
                    }
                    this.d = 0;
                    this.f9024e = i15;
                    for (int i16 = 0; i16 != this.f9024e; i16++) {
                        byte[] bArr5 = this.c;
                        if (bArr5[i16] == 10) {
                            int i17 = this.d;
                            if (i16 != i17) {
                                dVar.write(bArr5, i17, i16 - i17);
                            }
                            this.d = i16 + 1;
                            return dVar.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw (th instanceof RuntimeException) ? (RuntimeException) th : new RuntimeException(th);
            }
        }
    }
    public final void close() throws IOException {
        synchronized (this.f9022a) {
            try {
                if (this.c != null) {
                    this.c = null;
                    this.f9022a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
