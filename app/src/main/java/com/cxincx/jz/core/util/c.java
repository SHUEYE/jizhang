package com.cxincx.jz.core.util;

import android.content.Context;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static int a(Context context, int i10) {
        return (Math.min(255, Math.max(0, (int) 76.5f)) << 24) + (context.getColor(i10) & ViewCompat.MEASURED_SIZE_MASK);
    }

    public static int b(Context context) {
        return f6.e.b(context, R.attr.colorError, ViewCompat.MEASURED_STATE_MASK);
    }

    public static String c(int i10) {
        return "#" + Integer.toHexString(i10 & ViewCompat.MEASURED_SIZE_MASK);
    }

    public static int d(Context context) {
        return f6.e.b(context, a6.c.colorOnSurface, ViewCompat.MEASURED_STATE_MASK);
    }

    public static int e(Context context) {
        return f6.e.b(context, a6.c.colorOnSurfaceVariant, ViewCompat.MEASURED_STATE_MASK);
    }

    public static int f(Context context) {
        return f6.e.b(context, a6.c.colorOutline, ViewCompat.MEASURED_STATE_MASK);
    }

    public static int g(Context context) {
        return f6.e.b(context, R.attr.colorPrimary, ViewCompat.MEASURED_STATE_MASK);
    }

    public static int h(Context context) {
        return f6.e.b(context, a6.c.colorSurfaceContainerLow, ViewCompat.MEASURED_STATE_MASK);
    }

    public static int i(Context context) {
        return f6.e.b(context, android.R.attr.textColorPrimary, ViewCompat.MEASURED_STATE_MASK);
    }

    public static int j(Context context) {
        return f6.e.b(context, android.R.attr.textColorSecondary, ViewCompat.MEASURED_STATE_MASK);
    }
}
