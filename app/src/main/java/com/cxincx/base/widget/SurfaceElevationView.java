package com.cxincx.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.material.elevation.SurfaceColors;

/* JADX INFO: loaded from: classes3.dex */
public class SurfaceElevationView extends View {
    public SurfaceElevationView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackgroundColor(SurfaceColors.SURFACE_1.getColor(getContext()));
    }

    public SurfaceElevationView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setBackgroundColor(SurfaceColors.SURFACE_1.getColor(getContext()));
    }
}
