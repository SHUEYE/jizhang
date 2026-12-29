package com.cxincx.jz.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.core.view.GravityCompat;
import com.cxincx.base.activity.BaseApplication;
import com.hjq.toast.style.BlackToastStyle;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends BlackToastStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2487a;
    public final Drawable getBackgroundDrawable(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        int i10 = com.cxincx.jz.core.state.d.f9457m;
        if (i10 == 0) {
            gradientDrawable.setColor(context.getColor(com.cxincx.jz.R.color.loading_bg));
        } else if (i10 == 1) {
            gradientDrawable.setColor(context.getColor(com.cxincx.jz.R.color.loading_bg_light));
        } else {
            gradientDrawable.setColor(context.getColor(com.cxincx.jz.R.color.loading_bg_night));
        }
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 24.0f, context.getResources().getDisplayMetrics()));
        return gradientDrawable;
    }
    public final int getGravity() {
        return 80;
    }
    public final int getHorizontalPadding(Context context) {
        return (int) TypedValue.applyDimension(1, 24.0f, context.getResources().getDisplayMetrics());
    }
    public final int getTextColor(Context context) {
        int i10 = com.cxincx.jz.core.state.d.f9457m;
        if (i10 != 0) {
            return i10 == 1 ? context.getColor(com.cxincx.jz.R.color.loading_text_light) : context.getColor(com.cxincx.jz.R.color.loading_text_night);
        }
        return context.getColor(com.cxincx.jz.R.color.loading_text);
    }
    public final int getTextGravity(Context context) {
        return GravityCompat.START;
    }
    public final float getTextSize(Context context) {
        return TypedValue.applyDimension(2, 14.0f, context.getResources().getDisplayMetrics());
    }
    public final float getTranslationZ(Context context) {
        return TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
    }
    public final int getVerticalPadding(Context context) {
        return (int) TypedValue.applyDimension(1, 12.0f, context.getResources().getDisplayMetrics());
    }
    public final int getYOffset() {
        if (f2487a == 0) {
            DisplayMetrics displayMetrics = BaseApplication.f1092a.getApplicationContext().getResources().getDisplayMetrics();
            int i10 = displayMetrics.widthPixels;
            int i11 = displayMetrics.heightPixels;
            if (i10 <= i11) {
                i10 = i11;
            }
            f2487a = (int) (i10 / 5.0f);
        }
        return f2487a;
    }
}
