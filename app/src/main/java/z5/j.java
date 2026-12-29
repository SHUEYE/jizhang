package z5;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f9582a;

    public j(n nVar) {
        this.f9582a = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[Catch: ArrayIndexOutOfBoundsException -> 0x002c, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x002c, blocks: (B:3:0x0003, B:5:0x0015, B:8:0x001d, B:10:0x0023, B:11:0x0027), top: B:15:0x0003 }] */
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        n nVar = this.f9582a;
        try {
            float fD = nVar.d();
            float x2 = motionEvent.getX();
            float y3 = motionEvent.getY();
            float f3 = nVar.d;
            if (fD < f3) {
                nVar.e(f3, x2, y3, true);
            } else if (fD >= f3) {
                float f7 = nVar.f9592e;
                if (fD < f7) {
                    nVar.e(f7, x2, y3, true);
                } else {
                    nVar.e(nVar.c, x2, y3, true);
                }
            } else {
                nVar.e(nVar.c, x2, y3, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF rectF;
        n nVar = this.f9582a;
        View.OnClickListener onClickListener = nVar.f9602p;
        if (onClickListener != null) {
            onClickListener.onClick(nVar.f9594h);
        }
        nVar.b();
        Matrix matrixC = nVar.c();
        Drawable drawable = nVar.f9594h.getDrawable();
        if (drawable != null) {
            rectF = nVar.f9600n;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrixC.mapRect(rectF);
        } else {
            rectF = null;
        }
        float x2 = motionEvent.getX();
        float y3 = motionEvent.getY();
        if (rectF == null || !rectF.contains(x2, y3)) {
            return false;
        }
        rectF.width();
        rectF.height();
        return true;
    }
}
