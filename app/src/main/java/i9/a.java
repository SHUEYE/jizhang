package i9;

import com.ledger.jz.main.home.h;
import net.lingala.zip4j.exception.ZipException;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k9.a f6506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f6507b;
    public int c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6508e;
    public final int b(int i10, int i11, byte[] bArr) {
        int i12 = i10;
        while (true) {
            int i13 = i10 + i11;
            if (i12 >= i13) {
                return i11;
            }
            int i14 = i12 + 16;
            int i15 = i14 <= i13 ? 16 : i13 - i12;
            this.f6507b.f(i12, i15, bArr);
            int i16 = this.c;
            byte[] bArr2 = this.d;
            l.B(bArr2, i16);
            k9.a aVar = this.f6506a;
            byte[] bArr3 = this.f6508e;
            try {
                aVar.a(bArr2, bArr3);
            } catch (Exception _e) {
                throw new RuntimeException(_e);
            }
            for (int i17 = 0; i17 < i15; i17++) {
                int i18 = i12 + i17;
                bArr[i18] = (byte) (bArr[i18] ^ bArr3[i17]);
            }
            this.c++;
            i12 = i14;
        }
    }
}
