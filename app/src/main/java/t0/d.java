// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package t0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.f;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.ledger.base.activity.BaseApplication;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import jxl.common.AssertionFailed;
import kotlin.jvm.internal.k;
import kotlin.text.m;
import com.ledger.jz.core.state.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    

    

    

    

    

    public static void f(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    

    

    public static ImageView.ScaleType i(int i10) {
        if (i10 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i10 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i10 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i10 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i10 != 5) {
            return i10 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }



    public static void l(double d, byte[] bArr, int i10) {
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        bArr[i10] = (byte) (255 & jDoubleToLongBits);
        bArr[i10 + 1] = (byte) ((65280 & jDoubleToLongBits) >> 8);
        bArr[i10 + 2] = (byte) ((16711680 & jDoubleToLongBits) >> 16);
        bArr[i10 + 3] = (byte) (((-16777216) & jDoubleToLongBits) >> 24);
        bArr[i10 + 4] = (byte) ((1095216660480L & jDoubleToLongBits) >> 32);
        bArr[i10 + 5] = (byte) ((280375465082880L & jDoubleToLongBits) >> 40);
        bArr[i10 + 6] = (byte) ((71776119061217280L & jDoubleToLongBits) >> 48);
        bArr[i10 + 7] = (byte) ((jDoubleToLongBits & (-72057594037927936L)) >> 56);
    }

    public static double m(byte[] bArr, int i10) {
        int iK = com.ledger.jz.core.state.d.k(bArr[i10], bArr[i10 + 1], bArr[i10 + 2], bArr[i10 + 3]);
        int iK2 = com.ledger.jz.core.state.d.k(bArr[i10 + 4], bArr[i10 + 5], bArr[i10 + 6], bArr[i10 + 7]);
        boolean z4 = (Integer.MIN_VALUE & iK2) != 0;
        long j3 = ((long) (iK2 & Integer.MAX_VALUE)) * 4294967296L;
        long j4 = iK;
        if (iK < 0) {
            j4 += 4294967296L;
        }
        double dLongBitsToDouble = Double.longBitsToDouble(j3 + j4);
        return z4 ? -dLongBitsToDouble : dLongBitsToDouble;
    }

    public static boolean n(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static void o(Object obj, String str) {
        h1.a.x(BaseApplication.f1092a, "jz_app_config", str, obj);
    }

    public static void p(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void q(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z4 = onLongClickListener != null;
        boolean z7 = zHasOnClickListeners || z4;
        checkableImageButton.setFocusable(z7);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        if (Build.VERSION.SDK_INT >= 26 || !z7 || z4) {
            checkableImageButton.setLongClickable(z4);
        }
        checkableImageButton.setImportantForAccessibility(z7 ? 1 : 2);
    }

    public static void r(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener, CharSequence charSequence) {
        if (!checkableImageButton.isFocusable()) {
            charSequence = null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            checkableImageButton.setTooltipText(charSequence);
        } else if (onLongClickListener == null) {
            TooltipCompat.setTooltipText(checkableImageButton, charSequence);
        }
    }

    public static void s(String str, boolean z4) {
        if (!z4) {
            throw new AssertionFailed(str);
        }
    }

    public static void t(boolean z4) {
        if (!z4) {
            throw new AssertionFailed();
        }
    }
}
