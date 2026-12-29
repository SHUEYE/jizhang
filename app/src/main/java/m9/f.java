package m9;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f7683a;
    public final void a(o9.e eVar) throws IOException {
        this.f7683a.seek(eVar.f7991x);
    }
    public final void close() throws IOException {
        g gVar = this.f7683a;
        if (gVar != null) {
            gVar.close();
        }
    }
    public final int read() throws IOException {
        return this.f7683a.read();
    }
    public final int read(byte[] bArr) throws IOException {
        return this.f7683a.read(bArr, 0, bArr.length);
    }
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f7683a.read(bArr, i10, i11);
    }
}
