package z5;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.core.view.MotionEventCompat;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9575a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9576b = 0;
    public final ScaleGestureDetector c;
    public VelocityTracker d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9578f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f9579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l5.a f9581j;

    public b(Context context, l5.a aVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f9580i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f9579h = viewConfiguration.getScaledTouchSlop();
        this.f9581j = aVar;
        this.c = new ScaleGestureDetector(context, new a(this));
    }

    public final void a(MotionEvent motionEvent) {
        float x2;
        float y3;
        float x7;
        float y4;
        RectF rectF;
        int iRound;
        int i10;
        int iRound2;
        int i11;
        float x10;
        float y7;
        int i12;
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            l5.a aVar = this.f9581j;
            if (action == 1) {
                this.f9575a = -1;
                if (this.f9577e && this.d != null) {
                    try {
                        x7 = motionEvent.getX(this.f9576b);
                    } catch (Exception unused) {
                        x7 = motionEvent.getX();
                    }
                    this.f9578f = x7;
                    try {
                        y4 = motionEvent.getY(this.f9576b);
                    } catch (Exception unused2) {
                        y4 = motionEvent.getY();
                    }
                    this.g = y4;
                    this.d.addMovement(motionEvent);
                    this.d.computeCurrentVelocity(1000);
                    float xVelocity = this.d.getXVelocity();
                    float yVelocity = this.d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f9580i) {
                        n nVar = (n) aVar.f7596b;
                        m mVar = new m(nVar, nVar.f9594h.getContext());
                        nVar.f9604r = mVar;
                        PhotoView photoView = nVar.f9594h;
                        int width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
                        int height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
                        int i13 = (int) (-xVelocity);
                        int i14 = (int) (-yVelocity);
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
                        if (rectF != null) {
                            int iRound3 = Math.round(-rectF.left);
                            float f3 = width;
                            if (f3 < rectF.width()) {
                                iRound = Math.round(rectF.width() - f3);
                                i10 = 0;
                            } else {
                                iRound = iRound3;
                                i10 = iRound;
                            }
                            int iRound4 = Math.round(-rectF.top);
                            float f7 = height;
                            if (f7 < rectF.height()) {
                                iRound2 = Math.round(rectF.height() - f7);
                                i11 = 0;
                            } else {
                                iRound2 = iRound4;
                                i11 = iRound2;
                            }
                            mVar.f9589b = iRound3;
                            mVar.c = iRound4;
                            if (iRound3 != iRound || iRound4 != iRound2) {
                                mVar.f9588a.fling(iRound3, iRound4, i13, i14, i10, iRound, i11, iRound2, 0, 0);
                            }
                        }
                        photoView.post(nVar.f9604r);
                    }
                }
                VelocityTracker velocityTracker = this.d;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.d = null;
                }
            } else if (action == 2) {
                try {
                    x10 = motionEvent.getX(this.f9576b);
                } catch (Exception unused3) {
                    x10 = motionEvent.getX();
                }
                try {
                    y7 = motionEvent.getY(this.f9576b);
                } catch (Exception unused4) {
                    y7 = motionEvent.getY();
                }
                float f10 = x10 - this.f9578f;
                float f11 = y7 - this.g;
                if (!this.f9577e) {
                    this.f9577e = Math.sqrt((double) ((f11 * f11) + (f10 * f10))) >= ((double) this.f9579h);
                }
                if (this.f9577e) {
                    n nVar2 = (n) aVar.f7596b;
                    if (!nVar2.f9596j.c.isInProgress()) {
                        nVar2.f9599m.postTranslate(f10, f11);
                        nVar2.a();
                        ViewParent parent = nVar2.f9594h.getParent();
                        if (nVar2.f9593f && !nVar2.f9596j.c.isInProgress() && !nVar2.g) {
                            int i15 = nVar2.f9605s;
                            if ((i15 == 2 || ((i15 == 0 && f10 >= 1.0f) || ((i15 == 1 && f10 <= -1.0f) || (((i12 = nVar2.f9606t) == 0 && f11 >= 1.0f) || (i12 == 1 && f11 <= -1.0f))))) && parent != null) {
                                parent.requestDisallowInterceptTouchEvent(false);
                            }
                        } else if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f9578f = x10;
                    this.g = y7;
                    VelocityTracker velocityTracker2 = this.d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                }
            } else if (action == 3) {
                this.f9575a = -1;
                VelocityTracker velocityTracker3 = this.d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.d = null;
                }
            } else if (action == 6) {
                int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                if (motionEvent.getPointerId(action2) == this.f9575a) {
                    int i16 = action2 != 0 ? 0 : 1;
                    this.f9575a = motionEvent.getPointerId(i16);
                    this.f9578f = motionEvent.getX(i16);
                    this.g = motionEvent.getY(i16);
                }
            }
        } else {
            this.f9575a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            try {
                x2 = motionEvent.getX(this.f9576b);
            } catch (Exception unused5) {
                x2 = motionEvent.getX();
            }
            this.f9578f = x2;
            try {
                y3 = motionEvent.getY(this.f9576b);
            } catch (Exception unused6) {
                y3 = motionEvent.getY();
            }
            this.g = y3;
            this.f9577e = false;
        }
        int i17 = this.f9575a;
        this.f9576b = motionEvent.findPointerIndex(i17 != -1 ? i17 : 0);
    }
}
