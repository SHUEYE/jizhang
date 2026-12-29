package b6;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f260a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FastOutSlowInInterpolator f261b = new FastOutSlowInInterpolator();
    public static final FastOutLinearInInterpolator c = new FastOutLinearInInterpolator();
    public static final LinearOutSlowInInterpolator d = new LinearOutSlowInInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f262e = new DecelerateInterpolator();

    public static float a(float f3, float f7, float f10) {
        return androidx.appcompat.app.f.b(f7, f3, f10, f3);
    }

    public static float b(float f3, float f7, float f10, float f11, float f12) {
        if (f12 <= f10) {
            return f3;
        }
        return f12 >= f11 ? f7 : a(f3, f7, (f12 - f10) / (f11 - f10));
    }

    public static int c(float f3, int i10, int i11) {
        return Math.round(f3 * (i11 - i10)) + i10;
    }
}
