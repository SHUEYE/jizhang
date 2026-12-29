package m9;

import java.io.EOFException;
import java.io.IOException;
import java.io.PushbackInputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {
    public Inflater c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f7680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7681f;
    public final void a(PushbackInputStream pushbackInputStream, int i10) {
        Inflater inflater = this.c;
        if (inflater != null) {
            inflater.end();
            this.c = null;
        }
        super.a(pushbackInputStream, i10);
    }
    public final int b(PushbackInputStream pushbackInputStream) throws IOException {
        int remaining = this.c.getRemaining();
        if (remaining > 0) {
            pushbackInputStream.unread(this.f7678a.c, this.f7681f - remaining, remaining);
        }
        return remaining;
    }
    public final void close() throws IOException {
        Inflater inflater = this.c;
        if (inflater != null) {
            inflater.end();
        }
        super.close();
    }
    public final int read() throws IOException {
        byte[] bArr = this.f7680e;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0];
    }
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            try {
                int iInflate = this.c.inflate(bArr, i10, i11);
                if (iInflate != 0) {
                    return iInflate;
                }
                if (!this.c.finished() && !this.c.needsDictionary()) {
                    if (this.c.needsInput()) {
                        byte[] bArr2 = this.d;
                        int i12 = this.f7678a.read(bArr2, 0, bArr2.length);
                        this.f7681f = i12;
                        if (i12 == -1) {
                            throw new EOFException("Unexpected end of input stream");
                        }
                        this.c.setInput(bArr2, 0, i12);
                    }
                }
                return -1;
            } catch (DataFormatException e2) {
                throw new IOException(e2);
            }
        }
    }
}
