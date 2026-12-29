package f6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public static int a(int i10, int i11) {
        return ColorUtils.setAlphaComponent(i10, (Color.alpha(i10) * i11) / 255);
    }

    public static int b(Context context, int i10, int i11) {
        Integer numD = d(context, i10);
        return numD != null ? numD.intValue() : i11;
    }

    private static TypedValue resolveAttr(Context context, int i10) {
        TypedValue tv = new TypedValue();
        return context.getTheme().resolveAttribute(i10, tv, true) ? tv : null;
    }

    public static int c(Context context, int i10, String str) {
        TypedValue tv = resolveAttr(context, i10);
        return tv != null ? h(context, tv) : 0;
    }

    public static Integer d(Context context, int i10) {
        TypedValue typedValueA = resolveAttr(context, i10);
        if (typedValueA != null) {
            return Integer.valueOf(h(context, typedValueA));
        }
        return null;
    }

    public static ColorStateList e(Context context, int i10) {
        TypedValue typedValueA = resolveAttr(context, i10);
        if (typedValueA == null) {
            return null;
        }
        int i11 = typedValueA.resourceId;
        if (i11 != 0) {
            return ContextCompat.getColorStateList(context, i11);
        }
        int i12 = typedValueA.data;
        if (i12 != 0) {
            return ColorStateList.valueOf(i12);
        }
        return null;
    }

    public static boolean f(int i10) {
        return i10 != 0 && ColorUtils.calculateLuminance(i10) > 0.5d;
    }

    public static int g(float f3, int i10, int i11) {
        return ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i11, Math.round(Color.alpha(i11) * f3)), i10);
    }

    public static int h(Context context, TypedValue typedValue) {
        int i10 = typedValue.resourceId;
        return i10 != 0 ? ContextCompat.getColor(context, i10) : typedValue.data;
    }
}
