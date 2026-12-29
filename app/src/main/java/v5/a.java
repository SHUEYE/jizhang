package v5;

import android.graphics.Color;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9165b;
    public final float[] c = new float[3];
    public float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9166e;

    public a(float f3, float f7, float[] fArr) {
        b(f3, f7, fArr);
    }

    public final float[] a(float f3) {
        float[] fArr = this.d;
        float[] fArr2 = this.c;
        if (fArr == null) {
            this.d = (float[]) fArr2.clone();
        }
        float[] fArr3 = this.d;
        fArr3[0] = fArr2[0];
        fArr3[1] = fArr2[1];
        fArr3[2] = f3;
        return fArr3;
    }

    public final void b(float f3, float f7, float[] fArr) {
        this.f9164a = f3;
        this.f9165b = f7;
        float f10 = fArr[0];
        float[] fArr2 = this.c;
        fArr2[0] = f10;
        fArr2[1] = fArr[1];
        fArr2[2] = fArr[2];
        this.f9166e = Color.HSVToColor(fArr2);
    }
}
