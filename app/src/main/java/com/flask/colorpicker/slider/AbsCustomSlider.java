package com.flask.colorpicker.slider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import v5.d;
import v5.g;
import y5.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbsCustomSlider extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f2594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Canvas f2595b;
    public Bitmap c;
    public Canvas d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2597f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2600j;

    public AbsCustomSlider(Context context) {
        super(context);
        this.f2597f = 20;
        this.g = 5;
        this.f2598h = 1.0f;
        this.f2599i = false;
        this.f2600j = false;
        d(context, null);
    }

    public AbsCustomSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2597f = 20;
        this.g = 5;
        this.f2598h = 1.0f;
        this.f2599i = false;
        this.f2600j = false;
        d(context, attributeSet);
    }

    public AbsCustomSlider(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2597f = 20;
        this.g = 5;
        this.f2598h = 1.0f;
        this.f2599i = false;
        this.f2600j = false;
        d(context, attributeSet);
    }

    public void a() {
        int width;
        int height;
        if (this.f2600j) {
            width = getHeight();
            height = getWidth();
        } else {
            width = getWidth();
            height = getHeight();
        }
        int iMax = Math.max(width - (this.f2596e * 2), 1);
        int i10 = this.g;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.c = Bitmap.createBitmap(iMax, i10, config);
        this.d = new Canvas(this.c);
        Bitmap bitmap = this.f2594a;
        if (bitmap != null && bitmap.getWidth() == width && this.f2594a.getHeight() == height) {
            return;
        }
        Bitmap bitmap2 = this.f2594a;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f2594a = Bitmap.createBitmap(width, height, config);
        this.f2595b = new Canvas(this.f2594a);
    }

    public abstract void b(Canvas canvas);

    public abstract void c(Canvas canvas, float f3, float f7);

    public final void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, v5.g.AbsCustomSlider, 0, 0);
        try {
            this.f2600j = typedArrayObtainStyledAttributes.getBoolean(v5.g.AbsCustomSlider_inVerticalOrientation, this.f2600j);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public abstract void e(float f3);

    public final void f() {
        this.f2597f = getResources().getDimensionPixelSize(v5.d.default_slider_handler_radius);
        this.g = getResources().getDimensionPixelSize(v5.d.default_slider_bar_height);
        this.f2596e = this.f2597f;
        if (this.c == null) {
            a();
        }
        b(this.d);
        invalidate();
    }
    public final void onDraw(Canvas canvas) {
        int width;
        int height;
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.f2600j) {
            width = getHeight();
            height = getWidth();
            canvas.rotate(-90.0f);
            canvas.translate(-width, 0.0f);
        } else {
            width = getWidth();
            height = getHeight();
        }
        if (this.c == null || (canvas2 = this.f2595b) == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        Canvas canvas3 = this.f2595b;
        Bitmap bitmap = this.c;
        canvas3.drawBitmap(bitmap, this.f2596e, (height - bitmap.getHeight()) / 2, (Paint) null);
        int i10 = this.f2597f;
        c(this.f2595b, (this.f2598h * (width - (i10 * 2))) + i10, height / 2.0f);
        canvas.drawBitmap(this.f2594a, 0.0f, 0.0f, (Paint) null);
    }
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != 0) {
            i10 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i10) : 0;
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 != 0) {
            i11 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? View.MeasureSpec.getSize(i11) : 0;
        }
        setMeasuredDimension(i10, i11);
    }
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        f();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.c != null) {
                if (this.f2600j) {
                    this.f2598h = 1.0f - ((motionEvent.getY() - this.f2596e) / this.c.getWidth());
                } else {
                    this.f2598h = (motionEvent.getX() - this.f2596e) / this.c.getWidth();
                }
                float fMax = Math.max(0.0f, Math.min(this.f2598h, 1.0f));
                this.f2598h = fMax;
                e(fMax);
                invalidate();
            }
        } else if (action == 1) {
            e(this.f2598h);
            invalidate();
        } else if (action == 2) {
            if (this.c != null) {
                if (this.f2600j) {
                    this.f2598h = 1.0f - ((motionEvent.getY() - this.f2596e) / this.c.getWidth());
                } else {
                    this.f2598h = (motionEvent.getX() - this.f2596e) / this.c.getWidth();
                }
                float fMax2 = Math.max(0.0f, Math.min(this.f2598h, 1.0f));
                this.f2598h = fMax2;
                e(fMax2);
                invalidate();
            }
        }
        return true;
    }

    public void setOnValueChangedListener(a aVar) {
    }

    public void setShowBorder(boolean z4) {
        this.f2599i = z4;
    }
}
