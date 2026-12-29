package com.flask.colorpicker.slider;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import c0.b;
import com.flask.colorpicker.ColorPickerView;
import l5.a;

/* JADX INFO: loaded from: classes3.dex */
public class AlphaSlider extends AbsCustomSlider {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f2602l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint f2603m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint f2604n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f2605o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Paint f2606p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bitmap f2607q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Canvas f2608r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorPickerView f2609s;

    public AlphaSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2602l = (Paint) b.k().f7596b;
        this.f2603m = (Paint) b.k().f7596b;
        this.f2604n = (Paint) b.k().f7596b;
        a aVarK = b.k();
        Paint paint = (Paint) aVarK.f7596b;
        paint.setColor(-1);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        aVarK.o();
        this.f2605o = paint;
        this.f2606p = (Paint) b.k().f7596b;
    }

    public AlphaSlider(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2602l = (Paint) b.k().f7596b;
        this.f2603m = (Paint) b.k().f7596b;
        this.f2604n = (Paint) b.k().f7596b;
        a aVarK = b.k();
        Paint paint = (Paint) aVarK.f7596b;
        paint.setColor(-1);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        aVarK.o();
        this.f2605o = paint;
        this.f2606p = (Paint) b.k().f7596b;
    }
    public final void a() {
        super.a();
        this.f2602l.setShader(b.d(this.g * 2));
        this.f2607q = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        this.f2608r = new Canvas(this.f2607q);
    }
    public final void b(Canvas canvas) {
        int width = canvas.getWidth();
        float height = canvas.getHeight();
        canvas.drawRect(0.0f, 0.0f, width, height, this.f2602l);
        int iMax = Math.max(2, width / 256);
        int i10 = 0;
        while (i10 <= width) {
            float f3 = i10;
            int i11 = this.f2601k;
            Paint paint = this.f2603m;
            paint.setColor(i11);
            paint.setAlpha(Math.round((f3 / (width - 1)) * 255.0f));
            i10 += iMax;
            float f7 = height;
            canvas.drawRect(f3, 0.0f, i10, f7, this.f2603m);
            height = f7;
        }
    }
    public final void c(Canvas canvas, float f3, float f7) {
        Paint paint = this.f2604n;
        paint.setColor(this.f2601k);
        paint.setAlpha(Math.round(this.f2598h * 255.0f));
        if (this.f2599i) {
            canvas.drawCircle(f3, f7, this.f2597f, this.f2605o);
        }
        if (this.f2598h >= 1.0f) {
            canvas.drawCircle(f3, f7, this.f2597f * 0.75f, paint);
            return;
        }
        this.f2608r.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f2608r.drawCircle(f3, f7, (this.f2597f * 0.75f) + 4.0f, this.f2602l);
        this.f2608r.drawCircle(f3, f7, (this.f2597f * 0.75f) + 4.0f, paint);
        a aVarK = b.k();
        Paint paint2 = (Paint) aVarK.f7596b;
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(6.0f);
        aVarK.o();
        this.f2606p = paint2;
        this.f2608r.drawCircle(f3, f7, (paint2.getStrokeWidth() / 2.0f) + (this.f2597f * 0.75f), this.f2606p);
        canvas.drawBitmap(this.f2607q, 0.0f, 0.0f, (Paint) null);
    }
    public final void e(float f3) {
        ColorPickerView colorPickerView = this.f2609s;
        if (colorPickerView != null) {
            colorPickerView.setAlphaValue(f3);
        }
    }

    public void setColor(int i10) {
        this.f2601k = i10;
        this.f2598h = Color.alpha(i10) / 255.0f;
        if (this.c != null) {
            f();
            invalidate();
        }
    }

    public void setColorPicker(ColorPickerView colorPickerView) {
        this.f2609s = colorPickerView;
    }
}
