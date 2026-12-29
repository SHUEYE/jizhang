package i9;

import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k9.b f6516a;
    public final int b(int i10, int i11, byte[] bArr) {
        if (i10 < 0 || i11 < 0) {
            throw new RuntimeException(new ZipException("one of the input parameters were null in standard decrypt data"));
        }
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            int i13 = bArr[i12] & 255;
            k9.b bVar = this.f6516a;
            byte bA = (byte) ((i13 ^ bVar.a()) & 255);
            bVar.c(bA);
            bArr[i12] = bA;
        }
        return i11;
    }
}
