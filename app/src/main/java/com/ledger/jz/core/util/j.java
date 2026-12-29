package com.ledger.jz.core.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.ledger.base.activity.BaseApplication;
import com.google.android.material.card.MaterialCardView;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static Drawable a(Context context, int i10, int i11) {
        Drawable drawable = ContextCompat.getDrawable(context, i10);
        if (drawable == null) {
            return null;
        }
        Drawable drawableWrap = DrawableCompat.wrap(drawable.mutate());
        DrawableCompat.setTint(drawableWrap, i11);
        return drawableWrap;
    }

    public static void b(View view) {
        if (Build.VERSION.SDK_INT < 31) {
            view.performHapticFeedback(3, 2);
            return;
        }
        if (f1.b.q()) {
            try {
                if (Settings.System.getInt(BaseApplication.f1092a.getContentResolver(), "haptic_feedback_enabled", 1) != 1) {
                    view.performHapticFeedback(3, 2);
                    return;
                }
            } catch (Exception e2) {
                w.H(e2);
            }
        }
        try {
            Vibrator defaultVibrator = ((android.os.VibratorManager) view.getContext().getSystemService(android.content.Context.VIBRATOR_MANAGER_SERVICE)).getDefaultVibrator();
            if (defaultVibrator.hasVibrator()) {
                defaultVibrator.vibrate(VibrationEffect.createPredefined(0));
            }
        } catch (Exception unused) {
            view.performHapticFeedback(3, 2);
        }
    }

    public static void c(MaterialCardView materialCardView, float f3, float f7, float f10, float f11) {
        materialCardView.setShapeAppearanceModel(materialCardView.getShapeAppearanceModel().toBuilder().setTopLeftCornerSize(f3).setTopRightCornerSize(f7).setBottomRightCornerSize(f10).setBottomLeftCornerSize(f11).build());
    }

    public static void d(TextView textView, int i10, int i11) {
        Drawable drawableA = a(textView.getContext(), i10, i11);
        if (drawableA != null) {
            drawableA.setBounds(0, 0, drawableA.getMinimumWidth(), drawableA.getMinimumHeight());
            textView.setCompoundDrawables(drawableA, null, null, null);
        }
    }

    public static void e(TextView textView, int i10, int i11) {
        Drawable drawableA = a(textView.getContext(), i10, i11);
        if (drawableA != null) {
            drawableA.setBounds(0, 0, drawableA.getMinimumWidth(), drawableA.getMinimumHeight());
            textView.setCompoundDrawables(null, null, drawableA, null);
        }
    }

    public static void f(TextView textView, int i10) {
        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), i10);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView.setCompoundDrawables(null, drawable, null, null);
        }
    }

    public static void g(FrameLayout frameLayout, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        marginLayoutParams.topMargin = i11;
        marginLayoutParams.rightMargin = i12;
        marginLayoutParams.leftMargin = i10;
        marginLayoutParams.bottomMargin = 0;
        frameLayout.setLayoutParams(marginLayoutParams);
    }

    public static void h(int i10, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.bottomMargin != i10) {
            marginLayoutParams.bottomMargin = i10;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void i(int i10, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.leftMargin != i10) {
            marginLayoutParams.leftMargin = i10;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.leftMargin == 0 && marginLayoutParams.rightMargin == 0) {
            return;
        }
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        view.setLayoutParams(marginLayoutParams);
    }

    public static void k(int i10, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.rightMargin != i10) {
            marginLayoutParams.rightMargin = i10;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void l(int i10, View view) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    public static void m(int i10, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.height != i10) {
            layoutParams.height = i10;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void n(int i10, View view, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.height == i11 && layoutParams.width == i10) {
            return;
        }
        layoutParams.height = i11;
        layoutParams.width = i10;
        view.setLayoutParams(layoutParams);
    }
}
