package i9;

import com.ledger.jz.main.home.h;
import java.security.SecureRandom;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k9.a f6509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f6510b;
    public boolean d;
    public final byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f6513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f6514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f6515j;
    public final SecureRandom c = new SecureRandom();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6511e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6512f = 0;

    public b(char[] cArr, AesKeyStrength aesKeyStrength, boolean z4) throws ZipException {
        if (cArr == null || cArr.length == 0) {
            throw new ZipException("input password is empty or null");
        }
        if (aesKeyStrength != AesKeyStrength.KEY_STRENGTH_128 && aesKeyStrength != AesKeyStrength.KEY_STRENGTH_256) {
            throw new ZipException("Invalid AES key strength");
        }
        this.d = false;
        this.f6513h = new byte[16];
        this.g = new byte[16];
        int saltLength = aesKeyStrength.getSaltLength();
        if (saltLength != 8 && saltLength != 16) {
            throw new ZipException("invalid salt size, cannot generate salt");
        }
        int i10 = saltLength == 8 ? 2 : 4;
        byte[] bArr = new byte[saltLength];
        for (int i11 = 0; i11 < i10; i11++) {
            int iNextInt = this.c.nextInt();
            int i12 = i11 * 4;
            bArr[i12] = (byte) (iNextInt >> 24);
            bArr[i12 + 1] = (byte) (iNextInt >> 16);
            bArr[i12 + 2] = (byte) (iNextInt >> 8);
            bArr[i12 + 3] = (byte) iNextInt;
        }
        this.f6515j = bArr;
        byte[] bArrG;
        try {
            javax.crypto.SecretKeyFactory skf = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            int keyBits = (aesKeyStrength.getKeyLength() + aesKeyStrength.getMacLength() + 2) * 8;
            bArrG = skf.generateSecret(new javax.crypto.spec.PBEKeySpec(cArr, bArr, 1000, keyBits)).getEncoded();
        } catch (Exception ex) {
            throw new ZipException(ex);
        }
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArrG, aesKeyStrength.getMacLength() + aesKeyStrength.getKeyLength(), bArr2, 0, 2);
        this.f6514i = bArr2;
        this.f6509a = l.h(bArrG, aesKeyStrength);
        int macLength = aesKeyStrength.getMacLength();
        byte[] bArr3 = new byte[macLength];
        System.arraycopy(bArrG, aesKeyStrength.getKeyLength(), bArr3, 0, macLength);
        h hVar = new h(2);
        hVar.e(bArr3);
        this.f6510b = hVar;
    }
    public final int e(int i10, int i11, byte[] bArr) {
        int i12;
        if (this.d) {
            throw new RuntimeException(new ZipException("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)"));
        }
        if (i11 % 16 != 0) {
            this.d = true;
        }
        int i13 = i10;
        while (true) {
            int i14 = i10 + i11;
            if (i13 >= i14) {
                return i11;
            }
            int i15 = i13 + 16;
            this.f6512f = i15 <= i14 ? 16 : i14 - i13;
            int i16 = this.f6511e;
            byte[] bArr2 = this.g;
            l.B(bArr2, i16);
            k9.a aVar = this.f6509a;
            byte[] bArr3 = this.f6513h;
            try {
                aVar.a(bArr2, bArr3);
            } catch (Exception _e) {
                throw new RuntimeException(_e);
            }
            int i17 = 0;
            while (true) {
                i12 = this.f6512f;
                if (i17 < i12) {
                    int i18 = i13 + i17;
                    bArr[i18] = (byte) (bArr[i18] ^ bArr3[i17]);
                    i17++;
                } else {
                    break;
                }
            }
            this.f6510b.f(i13, i12, bArr);
            this.f6511e++;
            i13 = i15;
        }
    }
}
