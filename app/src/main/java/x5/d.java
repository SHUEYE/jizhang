package x5;

import a2.e;
import android.graphics.Color;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends e {
    public Paint c;
    public float[] d;
    public final void a() {
        ArrayList arrayList = (ArrayList) this.f17b;
        int size = arrayList.size();
        float width = ((a) this.f16a).g.getWidth() / 2.0f;
        a aVar = (a) this.f16a;
        int i10 = aVar.f9430a;
        float f3 = aVar.f9431b;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            float f7 = (((float) i11) / ((float) (i10 - 1))) * f3;
            float f10 = ((a) this.f16a).c;
            char c = 1;
            int iMax = Math.max(1, (int) ((3.063052912151454d / Math.asin(f10 / f7)) + 0.5d));
            int i13 = 0;
            while (i13 < iMax) {
                int i14 = i11;
                double d = iMax;
                char c10 = c;
                float f11 = width;
                float f12 = f3;
                double d7 = ((3.141592653589793d / d) * ((double) ((i14 + 1) % 2))) + ((((double) i13) * 6.283185307179586d) / d);
                double d10 = f7;
                float fCos = f11 + ((float) (Math.cos(d7) * d10));
                float fSin = f11 + ((float) (d10 * Math.sin(d7)));
                float[] fArr = this.d;
                fArr[0] = (float) ((d7 * 180.0d) / 3.141592653589793d);
                fArr[c10] = f7 / f12;
                fArr[2] = ((a) this.f16a).f9433f;
                Paint paint = this.c;
                paint.setColor(Color.HSVToColor(fArr));
                paint.setAlpha(Math.round(((a) this.f16a).f9432e * 255.0f));
                a aVar2 = (a) this.f16a;
                aVar2.g.drawCircle(fCos, fSin, f10 - aVar2.d, paint);
                if (i12 >= size) {
                    arrayList.add(new v5.a(fCos, fSin, fArr));
                } else {
                    ((v5.a) arrayList.get(i12)).b(fCos, fSin, fArr);
                }
                i12++;
                i13++;
                i11 = i14;
                width = f11;
                c = c10;
                f3 = f12;
            }
            i11++;
        }
    }
}
