package com.flask.colorpicker.slider;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import c0.b;
import com.flask.colorpicker.ColorPickerView;
import l5.a;

/* JADX INFO: loaded from: classes3.dex */
public class LightnessSlider extends AbsCustomSlider {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f2611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint f2612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint f2613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorPickerView f2614o;

    public LightnessSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2611l = (Paint) b.k().f7596b;
        this.f2612m = (Paint) b.k().f7596b;
        a aVarK = b.k();
        Paint paint = (Paint) aVarK.f7596b;
        paint.setColor(-1);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        aVarK.o();
        this.f2613n = paint;
    }

    public LightnessSlider(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2611l = (Paint) b.k().f7596b;
        this.f2612m = (Paint) b.k().f7596b;
        a aVarK = b.k();
        Paint paint = (Paint) aVarK.f7596b;
        paint.setColor(-1);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        aVarK.o();
        this.f2613n = paint;
    }
    public final void b(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        float[] fArr = new float[3];
        Color.colorToHSV(this.f2610k, fArr);
        int iMax = Math.max(2, width / 256);
        int i10 = 0;
        while (i10 <= width) {
            float f3 = i10;
            fArr[2] = f3 / (width - 1);
            this.f2611l.setColor(Color.HSVToColor(fArr));
            i10 += iMax;
            canvas.drawRect(f3, 0.0f, i10, height, this.f2611l);
        }
    }
    public final void c(Canvas canvas, float f3, float f7) {
        Paint paint = this.f2612m;
        int i10 = this.f2610k;
        float[] fArr = {0.0f, 0.0f, this.f2598h};
        Color.colorToHSV(i10, fArr);
        paint.setColor(Color.HSVToColor(fArr));
        if (this.f2599i) {
            canvas.drawCircle(f3, f7, this.f2597f, this.f2613n);
        }
        canvas.drawCircle(f3, f7, this.f2597f * 0.75f, paint);
    }
    public final void e(float f3) {
        ColorPickerView colorPickerView = this.f2614o;
        if (colorPickerView != null) {
            colorPickerView.setLightness(f3);
        }
    }

    public void setColor(int i10) {
        this.f2610k = i10;
        float[] fArr = new float[3];
        Color.colorToHSV(i10, fArr);
        this.f2598h = fArr[2];
        if (this.c != null) {
            f();
            invalidate();
        }
    }

    public void setColorPicker(ColorPickerView colorPickerView) {
        this.f2614o = colorPickerView;
    }
}
