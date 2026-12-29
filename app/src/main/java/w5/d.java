package w5;

import a2.e;
import android.graphics.Paint;
import com.flask.colorpicker.ColorPickerView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static e a(ColorPickerView.WHEEL_TYPE wheel_type) {
        int i10 = c.f9238a[wheel_type.ordinal()];
        if (i10 == 1) {
            x5.d dVar = new x5.d();
            dVar.c = (Paint) c0.b.k().f7596b;
            dVar.d = new float[3];
            return dVar;
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("wrong WHEEL_TYPE");
        }
        x5.c cVar = new x5.c();
        cVar.c = (Paint) c0.b.k().f7596b;
        cVar.d = new float[3];
        cVar.f9434e = 1.2f;
        return cVar;
    }
}
