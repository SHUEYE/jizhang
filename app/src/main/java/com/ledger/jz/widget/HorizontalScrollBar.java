package com.ledger.jz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class HorizontalScrollBar extends View {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f2426p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f2427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f2428b;
    public RectF c;
    public RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f2429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f2430f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f2435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2436m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2437n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RecyclerView f2438o;

    public HorizontalScrollBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 436207616;
        this.f2431h = -10354450;
        this.f2432i = b(4.0f);
        this.f2433j = b(2.0f);
        this.f2434k = b(8.0f);
        this.f2435l = 0.0f;
        this.f2436m = 0;
        this.f2437n = 0;
        c(attributeSet);
    }

    public HorizontalScrollBar(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.g = 436207616;
        this.f2431h = -10354450;
        this.f2432i = b(4.0f);
        this.f2433j = b(2.0f);
        this.f2434k = b(8.0f);
        this.f2435l = 0.0f;
        this.f2436m = 0;
        this.f2437n = 0;
        c(attributeSet);
    }

    public final void a(RecyclerView recyclerView) {
        this.f2438o = recyclerView;
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ledger.jz.widget.HorizontalScrollBar.1
            public void onScrolled(RecyclerView recyclerView2, int i10, int i11) {
                HorizontalScrollBar horizontalScrollBar = HorizontalScrollBar.this;
                int i12 = HorizontalScrollBar.f2426p;
                horizontalScrollBar.d();
            }
        });
        recyclerView.addOnLayoutChangeListener(new i(0, this));
    }

    public final int b(float f3) {
        return f1.b.j(getContext(), f3);
    }

    public final void c(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.ledger.jz.R.styleable.HorizontalScrollBar);
            this.g = typedArrayObtainStyledAttributes.getColor(com.ledger.jz.R.styleable.HorizontalScrollBar_scrollBarBackground, this.g);
            this.f2431h = typedArrayObtainStyledAttributes.getColor(com.ledger.jz.R.styleable.HorizontalScrollBar_scrollBarProgress, this.f2431h);
            this.f2432i = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ledger.jz.R.styleable.HorizontalScrollBar_scrollBarHeight, this.f2432i);
            this.f2433j = typedArrayObtainStyledAttributes.getDimension(com.ledger.jz.R.styleable.HorizontalScrollBar_scrollBarCornerRadius, this.f2433j);
            this.f2434k = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ledger.jz.R.styleable.HorizontalScrollBar_scrollBarPadding, this.f2434k);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint(1);
        this.f2427a = paint;
        paint.setColor(this.g);
        Paint paint2 = this.f2427a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.f2428b = paint3;
        paint3.setColor(this.f2431h);
        this.f2428b.setStyle(style);
        this.c = new RectF();
        this.d = new RectF();
        this.f2429e = new Path();
        this.f2430f = new Path();
        setMinimumWidth(b(80.0f));
    }

    public final void d() {
        RecyclerView recyclerView = this.f2438o;
        if (recyclerView == null) {
            return;
        }
        this.f2436m = recyclerView.computeHorizontalScrollRange();
        int width = this.f2438o.getWidth();
        this.f2437n = width;
        if (this.f2436m > width) {
            int iComputeHorizontalScrollOffset = this.f2438o.computeHorizontalScrollOffset();
            int i10 = this.f2436m - this.f2437n;
            if (i10 > 0) {
                this.f2435l = Math.max(0.0f, Math.min(1.0f, ((float) iComputeHorizontalScrollOffset) / ((float) i10)));
            } else {
                this.f2435l = 0.0f;
            }
        } else {
            this.f2435l = 0.0f;
        }
        invalidate();
    }

    public float getProgress() {
        return this.f2435l;
    }
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.c;
        float f3 = this.f2433j;
        Paint paint = this.f2427a;
        Path path = this.f2429e;
        path.reset();
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f3, f3, direction);
        canvas.drawPath(path, paint);
        int i10 = this.f2436m;
        int i11 = this.f2437n;
        if (i10 <= i11 || i11 <= 0) {
            this.d.set(this.c);
            RectF rectF2 = this.d;
            float f7 = this.f2433j;
            Paint paint2 = this.f2428b;
            Path path2 = this.f2430f;
            path2.reset();
            path2.addRoundRect(rectF2, f7, f7, direction);
            canvas.drawPath(path2, paint2);
            return;
        }
        float fMax = Math.max(b(10.0f), this.c.width() * (((float) this.f2437n) / ((float) this.f2436m)));
        float fWidth = this.c.width() - fMax;
        float f10 = this.c.left;
        float fMax2 = Math.max(f10, Math.min((this.f2435l * fWidth) + f10, fWidth));
        RectF rectF3 = this.d;
        RectF rectF4 = this.c;
        rectF3.set(fMax2, rectF4.top, fMax + fMax2, rectF4.bottom);
        RectF rectF5 = this.d;
        float f11 = this.f2433j;
        Paint paint3 = this.f2428b;
        Path path3 = this.f2430f;
        path3.reset();
        path3.addRoundRect(rectF5, f11, f11, direction);
        canvas.drawPath(path3, paint3);
    }
    public final void onMeasure(int i10, int i11) {
        int iB = b(80.0f);
        setMeasuredDimension(iB, (this.f2434k * 2) + this.f2432i);
        int i12 = this.f2434k;
        this.c.set(0, i12, iB, this.f2432i + i12);
    }
    public void setBackgroundColor(int i10) {
        this.g = i10;
        this.f2427a.setColor(i10);
        invalidate();
    }

    public void setCornerRadius(float f3) {
        this.f2433j = b(f3);
        invalidate();
    }

    public void setProgressColor(int i10) {
        this.f2431h = i10;
        this.f2428b.setColor(i10);
        invalidate();
    }

    public void setScrollBarHeight(int i10) {
        this.f2432i = b(i10);
        requestLayout();
    }

    public void setScrollBarPadding(int i10) {
        this.f2434k = b(i10);
        requestLayout();
    }

    public void setScrollBarTotalLength(int i10) {
        setMinimumWidth(b(i10));
        requestLayout();
    }
}
