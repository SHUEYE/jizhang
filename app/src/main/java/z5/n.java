package z5;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PhotoView f9594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public GestureDetector f9595i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f9596j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View.OnClickListener f9602p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View.OnLongClickListener f9603q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m f9604r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final l5.a f9608w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccelerateDecelerateInterpolator f9590a = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9591b = 200;
    public float c = 1.0f;
    public float d = 1.75f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9592e = 3.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9593f = true;
    public boolean g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f9597k = new Matrix();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f9598l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f9599m = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f9600n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f9601o = new float[9];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9605s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9606t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9607u = true;
    public ImageView.ScaleType v = ImageView.ScaleType.FIT_CENTER;

    public n(PhotoView photoView) {
        l5.a aVar = new l5.a(28, this);
        this.f9608w = aVar;
        this.f9594h = photoView;
        photoView.setOnTouchListener(this);
        photoView.addOnLayoutChangeListener(this);
        if (photoView.isInEditMode()) {
            return;
        }
        this.f9596j = new b(photoView.getContext(), aVar);
        GestureDetector gestureDetector = new GestureDetector(photoView.getContext(), new GestureDetector.SimpleOnGestureListener());
        this.f9595i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new j(this));
    }

    public final void a() {
        if (b()) {
            this.f9594h.setImageMatrix(c());
        }
    }

    public final boolean b() {
        RectF rectF;
        float f3;
        float f7;
        float f10;
        float f11;
        float f12;
        Matrix matrixC = c();
        Drawable drawable = this.f9594h.getDrawable();
        float f13 = 0.0f;
        if (drawable != null) {
            rectF = this.f9600n;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrixC.mapRect(rectF);
        } else {
            rectF = null;
        }
        if (rectF == null) {
            return false;
        }
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        PhotoView photoView = this.f9594h;
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        if (fHeight <= height) {
            int i10 = k.f9583a[this.v.ordinal()];
            if (i10 != 2) {
                if (i10 != 3) {
                    f11 = (height - fHeight) / 2.0f;
                    f12 = rectF.top;
                } else {
                    f11 = height - fHeight;
                    f12 = rectF.top;
                }
                f3 = f11 - f12;
            } else {
                f3 = -rectF.top;
            }
            this.f9606t = 2;
        } else {
            float f14 = rectF.top;
            if (f14 > 0.0f) {
                this.f9606t = 0;
                f3 = -f14;
            } else {
                float f15 = rectF.bottom;
                if (f15 < height) {
                    this.f9606t = 1;
                    f3 = height - f15;
                } else {
                    this.f9606t = -1;
                    f3 = 0.0f;
                }
            }
        }
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        if (fWidth <= width) {
            int i11 = k.f9583a[this.v.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    f7 = (width - fWidth) / 2.0f;
                    f10 = rectF.left;
                } else {
                    f7 = width - fWidth;
                    f10 = rectF.left;
                }
                f13 = f7 - f10;
            } else {
                f13 = -rectF.left;
            }
            this.f9605s = 2;
        } else {
            float f16 = rectF.left;
            if (f16 > 0.0f) {
                this.f9605s = 0;
                f13 = -f16;
            } else {
                float f17 = rectF.right;
                if (f17 < width) {
                    f13 = width - f17;
                    this.f9605s = 1;
                } else {
                    this.f9605s = -1;
                }
            }
        }
        this.f9599m.postTranslate(f13, f3);
        return true;
    }

    public final Matrix c() {
        Matrix matrix = this.f9598l;
        matrix.set(this.f9597k);
        matrix.postConcat(this.f9599m);
        return matrix;
    }

    public final float d() {
        Matrix matrix = this.f9599m;
        float[] fArr = this.f9601o;
        matrix.getValues(fArr);
        float fPow = (float) Math.pow(fArr[0], 2.0d);
        matrix.getValues(fArr);
        return (float) Math.sqrt(fPow + ((float) Math.pow(fArr[3], 2.0d)));
    }

    public final void e(float f3, float f7, float f10, boolean z4) {
        if (f3 < this.c || f3 > this.f9592e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z4) {
            this.f9594h.post(new l(this, d(), f3, f7, f10));
        } else {
            this.f9599m.setScale(f3, f3, f7, f10);
            a();
        }
    }

    public final void f() {
        if (this.f9607u) {
            g(this.f9594h.getDrawable());
            return;
        }
        Matrix matrix = this.f9599m;
        matrix.reset();
        matrix.postRotate(0.0f);
        a();
        this.f9594h.setImageMatrix(c());
        b();
    }

    public final void g(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        PhotoView photoView = this.f9594h;
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Matrix matrix = this.f9597k;
        matrix.reset();
        float f3 = intrinsicWidth;
        float f7 = width / f3;
        float f10 = intrinsicHeight;
        float f11 = height / f10;
        ImageView.ScaleType scaleType = this.v;
        if (scaleType == ImageView.ScaleType.CENTER) {
            matrix.postTranslate((width - f3) / 2.0f, (height - f10) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f7, f11);
            matrix.postScale(fMax, fMax);
            matrix.postTranslate((width - (f3 * fMax)) / 2.0f, (height - (f10 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f7, f11));
            matrix.postScale(fMin, fMin);
            matrix.postTranslate((width - (f3 * fMin)) / 2.0f, (height - (f10 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f3, f10);
            RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
            if (((int) 0.0f) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f10, f3);
            }
            int i10 = k.f9583a[this.v.ordinal()];
            if (i10 == 1) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i10 == 2) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i10 == 3) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i10 == 4) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        Matrix matrix2 = this.f9599m;
        matrix2.reset();
        matrix2.postRotate(0.0f);
        a();
        this.f9594h.setImageMatrix(c());
        b();
    }
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        g(this.f9594h.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4 = false;
        b bVar;
        GestureDetector gestureDetector;
        ScaleGestureDetector scaleGestureDetector;
        boolean zIsInProgress;
        boolean z7;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (!this.f9607u || ((ImageView) view).getDrawable() == null) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = null;
        if (action != 0) {
            if (action == 1 || action == 3) {
                float fD = d();
                float f3 = this.c;
                RectF rectF2 = this.f9600n;
                if (fD < f3) {
                    b();
                    Matrix matrixC = c();
                    Drawable drawable = this.f9594h.getDrawable();
                    if (drawable != null) {
                        rectF2.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        matrixC.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        RectF rectF3 = rectF;
                        view.post(new l(this, d(), this.c, rectF3.centerX(), rectF3.centerY()));
                        z4 = true;
                    }
                } else if (d() > this.f9592e) {
                    b();
                    Matrix matrixC2 = c();
                    Drawable drawable2 = this.f9594h.getDrawable();
                    if (drawable2 != null) {
                        rectF2.set(0.0f, 0.0f, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                        matrixC2.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        RectF rectF4 = rectF;
                        view.post(new l(this, d(), this.f9592e, rectF4.centerX(), rectF4.centerY()));
                        z4 = true;
                    }
                }
            }
            bVar = this.f9596j;
            if (bVar != null) {
                scaleGestureDetector = bVar.c;
                zIsInProgress = scaleGestureDetector.isInProgress();
                z7 = bVar.f9577e;
                try {
                    scaleGestureDetector.onTouchEvent(motionEvent);
                    bVar.a(motionEvent);
                } catch (IllegalArgumentException unused) {
                }
                if (!zIsInProgress || scaleGestureDetector.isInProgress()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z7 || bVar.f9577e) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z10 && z11) {
                    z12 = true;
                }
                this.g = z12;
                z4 = true;
            }
            gestureDetector = this.f9595i;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return z4;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        m mVar = this.f9604r;
        if (mVar != null) {
            mVar.f9588a.forceFinished(true);
            this.f9604r = null;
        }
        z4 = false;
        bVar = this.f9596j;
        if (bVar != null) {
            scaleGestureDetector = bVar.c;
            zIsInProgress = scaleGestureDetector.isInProgress();
            z7 = bVar.f9577e;
            scaleGestureDetector.onTouchEvent(motionEvent);
            bVar.a(motionEvent);
            if (zIsInProgress) {
                z10 = false;
            } else {
                z10 = false;
            }
            if (z7) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z10) {
                z12 = true;
            }
            this.g = z12;
            z4 = true;
        }
        gestureDetector = this.f9595i;
        if (gestureDetector == null) {
        }
        return z4;
    }
}
