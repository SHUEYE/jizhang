package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import k0.a;
import z5.c;
import z5.d;
import z5.e;
import z5.f;
import z5.g;
import z5.h;
import z5.i;
import z5.n;
import z5.o;

/* JADX INFO: loaded from: classes.dex */
public class PhotoView extends AppCompatImageView {
    private n attacher;
    private ImageView.ScaleType pendingScaleType;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init();
    }

    private void init() {
        this.attacher = new n(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.pendingScaleType;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.pendingScaleType = null;
        }
    }

    public n getAttacher() {
        return this.attacher;
    }

    public void getDisplayMatrix(Matrix matrix) {
        matrix.set(this.attacher.c());
    }

    public RectF getDisplayRect() {
        n nVar = this.attacher;
        nVar.b();
        Matrix matrixC = nVar.c();
        Drawable drawable = nVar.f9594h.getDrawable();
        if (drawable == null) {
            return null;
        }
        RectF rectF = nVar.f9600n;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrixC.mapRect(rectF);
        return rectF;
    }
    public Matrix getImageMatrix() {
        return this.attacher.f9598l;
    }

    public float getMaximumScale() {
        return this.attacher.f9592e;
    }

    public float getMediumScale() {
        return this.attacher.d;
    }

    public float getMinimumScale() {
        return this.attacher.c;
    }

    public float getScale() {
        return this.attacher.d();
    }
    public ImageView.ScaleType getScaleType() {
        return this.attacher.v;
    }

    public void getSuppMatrix(Matrix matrix) {
        matrix.set(this.attacher.f9599m);
    }

    public boolean isZoomable() {
        return this.attacher.f9607u;
    }

    public void setAllowParentInterceptOnEdge(boolean z4) {
        this.attacher.f9593f = z4;
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        n nVar = this.attacher;
        if (matrix == null) {
            nVar.getClass();
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        if (nVar.f9594h.getDrawable() == null) {
            return false;
        }
        nVar.f9599m.set(matrix);
        nVar.a();
        return true;
    }
    public boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        if (frame) {
            this.attacher.f();
        }
        return frame;
    }
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        n nVar = this.attacher;
        if (nVar != null) {
            nVar.f();
        }
    }
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        n nVar = this.attacher;
        if (nVar != null) {
            nVar.f();
        }
    }
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        n nVar = this.attacher;
        if (nVar != null) {
            nVar.f();
        }
    }

    public void setMaximumScale(float f3) {
        n nVar = this.attacher;
        a.p(nVar.c, nVar.d, f3);
        nVar.f9592e = f3;
    }

    public void setMediumScale(float f3) {
        n nVar = this.attacher;
        a.p(nVar.c, f3, nVar.f9592e);
        nVar.d = f3;
    }

    public void setMinimumScale(float f3) {
        n nVar = this.attacher;
        a.p(f3, nVar.d, nVar.f9592e);
        nVar.c = f3;
    }
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.attacher.f9602p = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.attacher.f9595i.setOnDoubleTapListener(onDoubleTapListener);
    }
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.attacher.f9603q = onLongClickListener;
    }

    public void setOnMatrixChangeListener(c cVar) {
        this.attacher.getClass();
    }

    public void setOnOutsidePhotoTapListener(d dVar) {
        this.attacher.getClass();
    }

    public void setOnPhotoTapListener(e eVar) {
        this.attacher.getClass();
    }

    public void setOnScaleChangeListener(f fVar) {
        this.attacher.getClass();
    }

    public void setOnSingleFlingListener(g gVar) {
        this.attacher.getClass();
    }

    public void setOnViewDragListener(h hVar) {
        this.attacher.getClass();
    }

    public void setOnViewTapListener(i iVar) {
        this.attacher.getClass();
    }

    public void setRotationBy(float f3) {
        n nVar = this.attacher;
        nVar.f9599m.postRotate(f3 % 360.0f);
        nVar.a();
    }

    public void setRotationTo(float f3) {
        n nVar = this.attacher;
        nVar.f9599m.setRotate(f3 % 360.0f);
        nVar.a();
    }

    public void setScale(float f3) {
        n nVar = this.attacher;
        PhotoView photoView = nVar.f9594h;
        nVar.e(f3, photoView.getRight() / 2, photoView.getBottom() / 2, false);
    }

    public void setScale(float f3, float f7, float f10, boolean z4) {
        this.attacher.e(f3, f7, f10, z4);
    }

    public void setScale(float f3, boolean z4) {
        n nVar = this.attacher;
        PhotoView photoView = nVar.f9594h;
        nVar.e(f3, photoView.getRight() / 2, photoView.getBottom() / 2, z4);
    }

    public void setScaleLevels(float f3, float f7, float f10) {
        n nVar = this.attacher;
        nVar.getClass();
        a.p(f3, f7, f10);
        nVar.c = f3;
        nVar.d = f7;
        nVar.f9592e = f10;
    }
    public void setScaleType(ImageView.ScaleType scaleType) {
        n nVar = this.attacher;
        if (nVar == null) {
            this.pendingScaleType = scaleType;
            return;
        }
        nVar.getClass();
        if (scaleType == null) {
            return;
        }
        if (o.f9609a[scaleType.ordinal()] == 1) {
            throw new IllegalStateException("Matrix scale type is not supported");
        }
        if (scaleType != nVar.v) {
            nVar.v = scaleType;
            nVar.f();
        }
    }

    public boolean setSuppMatrix(Matrix matrix) {
        n nVar = this.attacher;
        if (matrix == null) {
            nVar.getClass();
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        if (nVar.f9594h.getDrawable() == null) {
            return false;
        }
        nVar.f9599m.set(matrix);
        nVar.a();
        return true;
    }

    public void setZoomTransitionDuration(int i10) {
        this.attacher.f9591b = i10;
    }

    public void setZoomable(boolean z4) {
        n nVar = this.attacher;
        nVar.f9607u = z4;
        nVar.f();
    }
}
