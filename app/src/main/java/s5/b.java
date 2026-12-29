package s5;

import com.umeng.analytics.pro.ek;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f8975a = new byte[128];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f8976b = new char[64];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 128; i11++) {
            f8975a[i11] = -1;
        }
        for (int i12 = 90; i12 >= 65; i12--) {
            f8975a[i12] = (byte) (i12 - 65);
        }
        for (int i13 = UMErrorCode.E_UM_BE_ERROR_WORK_MODE; i13 >= 97; i13--) {
            f8975a[i13] = (byte) (i13 - 71);
        }
        for (int i14 = 57; i14 >= 48; i14--) {
            f8975a[i14] = (byte) (i14 + 4);
        }
        byte[] bArr = f8975a;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i15 = 0; i15 <= 25; i15++) {
            f8976b[i15] = (char) (i15 + 65);
        }
        int i16 = 26;
        int i17 = 0;
        while (i16 <= 51) {
            f8976b[i16] = (char) (i17 + 97);
            i16++;
            i17++;
        }
        int i18 = 52;
        while (i18 <= 61) {
            f8976b[i18] = (char) (i10 + 48);
            i18++;
            i10++;
        }
        char[] cArr = f8976b;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    public static byte[] a(String str) {
        int i10;
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        if (charArray == null) {
            i10 = 0;
        } else {
            i10 = 0;
            for (char c : charArray) {
                if (c != ' ' && c != '\r' && c != '\n' && c != '\t') {
                    charArray[i10] = c;
                    i10++;
                }
            }
        }
        if (i10 % 4 != 0) {
            return null;
        }
        int i11 = i10 / 4;
        if (i11 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i11 * 3];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = i11 - 1;
            byte[] bArr2 = f8975a;
            if (i12 >= i15) {
                int i16 = i13 + 1;
                char c10 = charArray[i13];
                if (!c(c10)) {
                    return null;
                }
                int i17 = i13 + 2;
                char c11 = charArray[i16];
                if (!c(c11)) {
                    return null;
                }
                byte b10 = bArr2[c10];
                byte b11 = bArr2[c11];
                char c12 = charArray[i17];
                char c13 = charArray[i13 + 3];
                if (c(c12) && c(c13)) {
                    byte b12 = bArr2[c12];
                    byte b13 = bArr2[c13];
                    bArr[i14] = (byte) ((b10 << 2) | (b11 >> 4));
                    bArr[i14 + 1] = (byte) (((b11 & ek.f5203m) << 4) | ((b12 >> 2) & 15));
                    bArr[i14 + 2] = (byte) (b13 | (b12 << 6));
                    return bArr;
                }
                if (c12 == '=' && c13 == '=') {
                    if ((b11 & ek.f5203m) != 0) {
                        return null;
                    }
                    int i18 = i12 * 3;
                    byte[] bArr3 = new byte[i18 + 1];
                    System.arraycopy(bArr, 0, bArr3, 0, i18);
                    bArr3[i14] = (byte) ((b10 << 2) | (b11 >> 4));
                    return bArr3;
                }
                if (c12 == '=' || c13 != '=') {
                    return null;
                }
                byte b14 = bArr2[c12];
                if ((b14 & 3) != 0) {
                    return null;
                }
                int i19 = i12 * 3;
                byte[] bArr4 = new byte[i19 + 2];
                System.arraycopy(bArr, 0, bArr4, 0, i19);
                bArr4[i14] = (byte) ((b10 << 2) | (b11 >> 4));
                bArr4[i14 + 1] = (byte) (((b14 >> 2) & 15) | ((b11 & ek.f5203m) << 4));
                return bArr4;
            }
            int i20 = i13 + 1;
            char c14 = charArray[i13];
            if (!c(c14)) {
                return null;
            }
            int i21 = i13 + 2;
            char c15 = charArray[i20];
            if (!c(c15)) {
                return null;
            }
            int i22 = i13 + 3;
            char c16 = charArray[i21];
            if (!c(c16)) {
                return null;
            }
            i13 += 4;
            char c17 = charArray[i22];
            if (!c(c17)) {
                return null;
            }
            byte b15 = bArr2[c14];
            byte b16 = bArr2[c15];
            byte b17 = bArr2[c16];
            byte b18 = bArr2[c17];
            bArr[i14] = (byte) ((b15 << 2) | (b16 >> 4));
            int i23 = i14 + 2;
            bArr[i14 + 1] = (byte) (((b16 & ek.f5203m) << 4) | ((b17 >> 2) & 15));
            i14 += 3;
            bArr[i23] = (byte) ((b17 << 6) | b18);
            i12++;
        }
    }

    public static String b(byte[] bArr) {
        char[] cArr;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i10 = length % 24;
        int i11 = length / 24;
        char[] cArr2 = new char[(i10 != 0 ? i11 + 1 : i11) * 4];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            cArr = f8976b;
            if (i12 >= i11) {
                break;
            }
            byte b10 = bArr[i13];
            int i15 = i13 + 2;
            byte b11 = bArr[i13 + 1];
            i13 += 3;
            byte b12 = bArr[i15];
            byte b13 = (byte) (b11 & ek.f5203m);
            byte b14 = (byte) (b10 & 3);
            byte b15 = (byte) ((b10 & (-128)) == 0 ? b10 >> 2 : (b10 >> 2) ^ 192);
            byte b16 = (byte) ((b11 & (-128)) == 0 ? b11 >> 4 : (b11 >> 4) ^ 240);
            byte b17 = (byte) ((b12 & (-128)) == 0 ? b12 >> 6 : (b12 >> 6) ^ 252);
            cArr2[i14] = cArr[b15];
            cArr2[i14 + 1] = cArr[b16 | (b14 << 4)];
            int i16 = i14 + 3;
            cArr2[i14 + 2] = cArr[(b13 << 2) | b17];
            i14 += 4;
            cArr2[i16] = cArr[b12 & 63];
            i12++;
        }
        if (i10 == 8) {
            byte b18 = bArr[i13];
            byte b19 = (byte) (b18 & 3);
            cArr2[i14] = cArr[(byte) ((b18 & (-128)) == 0 ? b18 >> 2 : (b18 >> 2) ^ 192)];
            cArr2[i14 + 1] = cArr[b19 << 4];
            cArr2[i14 + 2] = '=';
            cArr2[i14 + 3] = '=';
        } else if (i10 == 16) {
            byte b20 = bArr[i13];
            byte b21 = bArr[i13 + 1];
            byte b22 = (byte) (b21 & ek.f5203m);
            byte b23 = (byte) (b20 & 3);
            byte b24 = (byte) ((b20 & (-128)) == 0 ? b20 >> 2 : (b20 >> 2) ^ 192);
            byte b25 = (byte) ((b21 & (-128)) == 0 ? b21 >> 4 : (b21 >> 4) ^ 240);
            cArr2[i14] = cArr[b24];
            cArr2[i14 + 1] = cArr[b25 | (b23 << 4)];
            cArr2[i14 + 2] = cArr[b22 << 2];
            cArr2[i14 + 3] = '=';
        }
        return new String(cArr2);
    }

    public static boolean c(char c) {
        return c < 128 && f8975a[c] != -1;
    }
}
