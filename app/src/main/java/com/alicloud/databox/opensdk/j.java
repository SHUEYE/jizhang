package com.alicloud.databox.opensdk;

import java.security.SecureRandom;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f546b;

    public /* synthetic */ j(byte[] bArr, int i10) {
        this.f545a = i10;
        this.f546b = bArr;
    }

    public static j a(String str, long j3, p0.a aVar, short s2, Object c0Var) {
        int i10 = 1;
        SecureRandom secureRandom = new SecureRandom();
        char cCharAt = str.charAt(0);
        byte[] bArr = new byte[2];
        secureRandom.nextBytes(bArr);
        aVar.a();
        byte[] bArr2 = new byte[2];
        secureRandom.nextBytes(bArr2);
        byte[] bArr3 = (byte[]) new byte[0].clone();
        byte[] bArr4 = new byte[4];
        secureRandom.nextBytes(bArr4);
        byte[][] bArr5 = {new byte[]{1}, new byte[]{(byte) (cCharAt & 255), (byte) (str.charAt(1) & 255)}, new byte[]{(byte) j3, (byte) (j3 >> 8), (byte) (j3 >> 16), (byte) (j3 >> 24), (byte) (j3 >> 32), (byte) (j3 >> 40), (byte) (j3 >> 48), (byte) (j3 >> 56)}, bArr, new byte[]{aVar.f8390a}, new byte[]{aVar.f8391b}, (byte[]) aVar.c.clone(), new byte[]{(byte) s2, (byte) (s2 >> 8)}, bArr2, new byte[]{0}, bArr3, bArr4};
        int length = 0;
        for (int i11 = 0; i11 < 12; i11++) {
            length += bArr5[i11].length;
        }
        byte[] bArrCopyOf = null;
        int length2 = 0;
        for (int i12 = 0; i12 < 12; i12++) {
            byte[] bArr6 = bArr5[i12];
            if (bArrCopyOf == null) {
                bArrCopyOf = Arrays.copyOf(bArr6, length);
                length2 = bArr6.length;
            } else {
                System.arraycopy(bArr6, 0, bArrCopyOf, length2, bArr6.length);
                length2 += bArr6.length;
            }
        }
        return new j(bArrCopyOf, i10);
    }

    public JSONObject b() {
        try { return new JSONObject(c()); } catch (org.json.JSONException e) { throw new RuntimeException(e); }
    }

    public String c() {
        return new String(this.f546b, kotlin.text.c.f7288a);
    }

    public String toString() {
        switch (this.f545a) {
            case 0:
                return c();
            default:
                return super.toString();
        }
    }
}
