package m9;

import java.io.IOException;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(j jVar, o9.f fVar, char[] cArr, int i10, boolean z4, int i11) {
        super(jVar, fVar, cArr, i10, z4);
        this.f7682e = i11;
    }
    public final i9.c b(o9.f fVar, char[] cArr, boolean z4) throws IOException {
        byte bA;
        switch (this.f7682e) {
            case 0:
                return null;
            default:
                long j3 = fVar.g;
                long j4 = fVar.f7970f;
                byte[] bArr = new byte[12];
                d(bArr);
                i9.e eVar = new i9.e();
                k9.b bVar = new k9.b();
                eVar.f6516a = bVar;
                if (cArr == null || cArr.length <= 0) {
                    throw new ZipException("Wrong password!", ZipException.Type.WRONG_PASSWORD);
                }
                bVar.b(cArr, z4);
                int i10 = 0;
                byte b10 = bArr[0];
                while (i10 < 12) {
                    i10++;
                    if (i10 == 12 && (bA = (byte) (bVar.a() ^ b10)) != ((byte) (j3 >> 24)) && bA != ((byte) (j4 >> 8))) {
                        throw new ZipException("Wrong password!", ZipException.Type.WRONG_PASSWORD);
                    }
                    bVar.c((byte) (bVar.a() ^ b10));
                    if (i10 != 12) {
                        b10 = bArr[i10];
                    }
                }
                return eVar;
        }
    }
}
