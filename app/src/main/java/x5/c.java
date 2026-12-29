package x5;

import a2.e;
import android.graphics.Color;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends e {
    public Paint c;
    public float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9434e;
    public final void a() {
        ArrayList arrayList = (ArrayList) this.f17b;
        int size = arrayList.size();
        float f3 = 2.0f;
        float width = ((a) this.f16a).g.getWidth() / 2.0f;
        a aVar = (a) this.f16a;
        int i10 = aVar.f9430a;
        float f7 = aVar.d;
        float f10 = aVar.f9431b;
        float f11 = aVar.c;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            float f12 = i11;
            float f13 = i10;
            float f14 = (f12 / (i10 - 1)) * f10;
            float fMax = Math.max(1.5f + f7, (i11 == 0 ? 0.0f : ((f12 - (f13 / f3)) / f13) * this.f9434e * f11) + f11);
            char c = 1;
            int iMin = Math.min(Math.max(1, (int) ((3.063052912151454d / Math.asin(fMax / f14)) + 0.5d)), i10 * 2);
            int i13 = 0;
            while (i13 < iMin) {
                int i14 = i11;
                float f15 = f11;
                int i15 = i10;
                double d = iMin;
                char c10 = c;
                float f16 = width;
                int i16 = iMin;
                double d7 = ((3.141592653589793d / d) * ((double) ((i14 + 1) % 2))) + ((((double) i13) * 6.283185307179586d) / d);
                double d10 = f14;
                float fCos = f16 + ((float) (Math.cos(d7) * d10));
                float fSin = f16 + ((float) (d10 * Math.sin(d7)));
                float f17 = (float) ((d7 * 180.0d) / 3.141592653589793d);
                float[] fArr = this.d;
                fArr[0] = f17;
                fArr[c10] = f14 / f10;
                fArr[2] = ((a) this.f16a).f9433f;
                Paint paint = this.c;
                paint.setColor(Color.HSVToColor(fArr));
                paint.setAlpha(Math.round(((a) this.f16a).f9432e * 255.0f));
                ((a) this.f16a).g.drawCircle(fCos, fSin, fMax - f7, paint);
                if (i12 >= size) {
                    arrayList.add(new v5.a(fCos, fSin, fArr));
                } else {
                    ((v5.a) arrayList.get(i12)).b(fCos, fSin, fArr);
                }
                i12++;
                i13++;
                i10 = i15;
                f11 = f15;
                i11 = i14;
                width = f16;
                c = c10;
                iMin = i16;
            }
            i11++;
            f3 = 2.0f;
        }
    }
}
