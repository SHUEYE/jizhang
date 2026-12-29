package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeMenuLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6058b;
    public int c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6060f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f6064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f6065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f6066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f6067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6070q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OverScroller f6071r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public VelocityTracker f6072s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6073t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f6074u;

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6057a = 0;
        this.f6058b = 0;
        this.c = 0;
        this.d = 0.5f;
        this.f6059e = 200;
        this.f6070q = true;
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n2.g.SwipeMenuLayout);
        this.f6057a = typedArrayObtainStyledAttributes.getResourceId(n2.g.SwipeMenuLayout_leftViewId, 0);
        this.f6058b = typedArrayObtainStyledAttributes.getResourceId(n2.g.SwipeMenuLayout_contentViewId, 0);
        this.c = typedArrayObtainStyledAttributes.getResourceId(n2.g.SwipeMenuLayout_rightViewId, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f6060f = viewConfiguration.getScaledTouchSlop();
        this.f6073t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6074u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6071r = new OverScroller(getContext());
    }

    public final boolean a() {
        d dVar = this.f6065l;
        if (dVar != null) {
            int scrollX = getScrollX();
            int i10 = (-dVar.f6080b.getWidth()) * dVar.f6079a;
            if (scrollX <= i10 && i10 != 0) {
                return true;
            }
        }
        h hVar = this.f6066m;
        if (hVar == null) {
            return false;
        }
        int scrollX2 = getScrollX();
        int i11 = (-hVar.f6080b.getWidth()) * hVar.f6079a;
        return scrollX2 >= i11 && i11 != 0;
    }

    public final void b(int i10, int i11) {
        h hVar;
        if (this.f6067n != null) {
            if (Math.abs(getScrollX()) < this.f6067n.f6080b.getWidth() * this.d) {
                c();
                return;
            }
            int iAbs = Math.abs(i10);
            int i12 = this.f6060f;
            if (iAbs <= i12 && Math.abs(i11) <= i12) {
                if (a()) {
                    c();
                    return;
                } else {
                    d(this.f6059e);
                    return;
                }
            }
            d dVar = this.f6065l;
            if ((dVar == null || getScrollX() >= (-dVar.f6080b.getWidth()) * dVar.f6079a) && ((hVar = this.f6066m) == null || getScrollX() <= (-hVar.f6080b.getWidth()) * hVar.f6079a)) {
                d(this.f6059e);
            } else {
                c();
            }
        }
    }

    public final void c() {
        int i10 = this.f6059e;
        c cVar = this.f6067n;
        if (cVar != null) {
            cVar.a(this.f6071r, getScrollX(), i10);
            invalidate();
        }
    }
    public final void computeScroll() {
        c cVar;
        OverScroller overScroller = this.f6071r;
        if (!overScroller.computeScrollOffset() || (cVar = this.f6067n) == null) {
            return;
        }
        if (cVar instanceof h) {
            scrollTo(Math.abs(overScroller.getCurrX()), 0);
            invalidate();
        } else {
            scrollTo(-Math.abs(overScroller.getCurrX()), 0);
            invalidate();
        }
    }

    public final void d(int i10) {
        c cVar = this.f6067n;
        if (cVar != null) {
            cVar.b(this.f6071r, getScrollX(), i10);
            invalidate();
        }
    }

    public float getOpenPercent() {
        return this.d;
    }
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f6057a;
        if (i10 != 0 && this.f6065l == null) {
            this.f6065l = new d(1, findViewById(i10));
        }
        int i11 = this.c;
        if (i11 != 0 && this.f6066m == null) {
            this.f6066m = new h(-1, findViewById(i11));
        }
        int i12 = this.f6058b;
        if (i12 != 0 && this.f6064k == null) {
            this.f6064k = findViewById(i12);
            return;
        }
        TextView textView = new TextView(getContext());
        textView.setClickable(true);
        textView.setGravity(17);
        textView.setTextSize(16.0f);
        textView.setText("You may not have set the ContentView.");
        this.f6064k = textView;
        addView(textView);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (this.f6070q) {
            int action = motionEvent.getAction();
            if (action == 0) {
                int x2 = (int) motionEvent.getX();
                this.g = x2;
                this.f6062i = x2;
                this.f6063j = (int) motionEvent.getY();
                return false;
            }
            if (action == 1) {
                c cVar = this.f6067n;
                if (cVar != null) {
                    if (cVar.d(motionEvent.getX(), getWidth())) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                if (a() && z4) {
                    c();
                    return true;
                }
            } else if (action == 2) {
                int x7 = (int) (motionEvent.getX() - this.f6062i);
                int y3 = (int) (motionEvent.getY() - this.f6063j);
                if (Math.abs(x7) > this.f6060f && Math.abs(x7) > Math.abs(y3)) {
                    return true;
                }
            } else if (action == 3) {
                OverScroller overScroller = this.f6071r;
                if (!overScroller.isFinished()) {
                    overScroller.abortAnimation();
                    return false;
                }
            }
            return false;
        }
        return zOnInterceptTouchEvent;
    }
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        View view = this.f6064k;
        if (view != null) {
            int measuredWidthAndState = view.getMeasuredWidthAndState();
            int measuredHeightAndState = this.f6064k.getMeasuredHeightAndState();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f6064k.getLayoutParams();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop() + layoutParams.topMargin;
            this.f6064k.layout(paddingLeft, paddingTop, measuredWidthAndState + paddingLeft, measuredHeightAndState + paddingTop);
        }
        d dVar = this.f6065l;
        if (dVar != null) {
            View view2 = dVar.f6080b;
            int measuredWidthAndState2 = view2.getMeasuredWidthAndState();
            int measuredHeightAndState2 = view2.getMeasuredHeightAndState();
            int paddingTop2 = getPaddingTop() + ((FrameLayout.LayoutParams) view2.getLayoutParams()).topMargin;
            view2.layout(-measuredWidthAndState2, paddingTop2, 0, measuredHeightAndState2 + paddingTop2);
        }
        h hVar = this.f6066m;
        if (hVar != null) {
            View view3 = hVar.f6080b;
            int measuredWidthAndState3 = view3.getMeasuredWidthAndState();
            int measuredHeightAndState3 = view3.getMeasuredHeightAndState();
            int paddingTop3 = getPaddingTop() + ((FrameLayout.LayoutParams) view3.getLayoutParams()).topMargin;
            int measuredWidthAndState4 = getMeasuredWidthAndState();
            view3.layout(measuredWidthAndState4, paddingTop3, measuredWidthAndState3 + measuredWidthAndState4, measuredHeightAndState3 + paddingTop3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ce, code lost:
    
        if (r4 != 0) goto L79;
     */
    // Verified restoration copied from java-methods/com/yanzhenjie/recyclerview/SwipeMenuLayout.java; raw DEX member names.
    // Restoration source copied from java-methods/com/yanzhenjie/recyclerview/SwipeMenuLayout.java; raw DEX member names. See current build validation report.
    public final boolean onTouchEvent(android.view.MotionEvent event) {
    if (!this.f6070q) {
        return super.onTouchEvent(event);
    }
    if (this.f6072s == null) {
        this.f6072s = android.view.VelocityTracker.obtain();
    }
    this.f6072s.addMovement(event);
    int action = event.getAction();
    if (action == 0) {
        this.g = (int) event.getX();
        this.f6061h = (int) event.getY();
    } else {
        int touchSlop = this.f6060f;
        if (action == 3) {
            this.f6069p = false;
            android.widget.OverScroller scroller = this.f6071r;
            if (!scroller.isFinished()) {
                scroller.abortAnimation();
            } else {
                int dx = (int) ((float) this.f6062i - event.getX());
                int dy = (int) ((float) this.f6063j - event.getY());
                this.b(dx, dy);
            }
        } else if (action == 2) {
            int dx = (int) ((float) this.g - event.getX());
            int dy = (int) ((float) this.f6061h - event.getY());
            if (!this.f6069p && Math.abs(dx) > touchSlop && Math.abs(dx) > Math.abs(dy)) {
                this.f6069p = true;
            }
            if (this.f6069p) {
                if (this.f6067n == null || this.f6068o) {
                    if (dx < 0) {
                        this.f6067n = this.f6065l != null ? this.f6065l : this.f6066m;
                    } else {
                        this.f6067n = this.f6066m != null ? this.f6066m : this.f6065l;
                    }
                }
                this.scrollBy(dx, 0);
                this.g = (int) event.getX();
                this.f6061h = (int) event.getY();
                this.f6068o = false;
            }
        } else if (action == 1) {
            int dx = (int) ((float) this.f6062i - event.getX());
            int dy = (int) ((float) this.f6063j - event.getY());
            this.f6069p = false;
            this.f6072s.computeCurrentVelocity(1000, (float) this.f6074u);
            int velocity = (int) this.f6072s.getXVelocity();
            int speed = Math.abs(velocity);
            if (speed > this.f6073t) {
                if (this.f6067n != null) {
                    int scrollPosition = this.getScrollX();
                    int distance = (int) (event.getX() - (float) scrollPosition);
                    int width = this.f6067n.f6080b.getWidth();
                    int halfWidth = width / 2;
                    float fraction = Math.min(1.0f, ((float) Math.abs(distance) * 1.0f) / (float) width);
                    float influence = (float) ((double) (fraction - 0.5f) * 0.4712389167638204d);
                    float influencedDistance = (float) Math.sin((double) influence) * (float) halfWidth + (float) halfWidth;
                    int duration;
                    if (speed > 0) {
                        duration = Math.round(Math.abs(influencedDistance / (float) speed) * 1000.0f) * 4;
                    } else {
                        duration = (int) (((float) Math.abs(distance) / (float) width + 1.0f) * 100.0f);
                    }
                    duration = Math.min(duration, this.f6059e);
                    com.yanzhenjie.recyclerview.c active = this.f6067n;
                    if (active instanceof com.yanzhenjie.recyclerview.h) {
                        if (velocity < 0) {
                            this.d(duration);
                        } else if (active != null) {
                            active.a(this.f6071r, this.getScrollX(), duration);
                            this.invalidate();
                        }
                    } else if (velocity > 0) {
                        this.d(duration);
                    } else if (active != null) {
                        active.a(this.f6071r, this.getScrollX(), duration);
                        this.invalidate();
                    }
                    androidx.core.view.ViewCompat.postInvalidateOnAnimation(this);
                }
            } else {
                this.b(dx, dy);
            }
            this.f6072s.clear();
            this.f6072s.recycle();
            this.f6072s = null;
            if (Math.abs((float) this.f6062i - event.getX()) > (float) touchSlop
                    || Math.abs((float) this.f6063j - event.getY()) > (float) touchSlop) {
                event.setAction(3);
                super.onTouchEvent(event);
                return true;
            }
            com.yanzhenjie.recyclerview.d left = this.f6065l;
            if (left != null) {
                int scroll = this.getScrollX();
                int edge = -left.f6080b.getWidth() * left.f6079a;
                if (scroll <= edge && edge != 0) {
                    event.setAction(3);
                    super.onTouchEvent(event);
                    return true;
                }
            }
            com.yanzhenjie.recyclerview.h right = this.f6066m;
            if (right != null) {
                int scroll = this.getScrollX();
                int edge = -right.f6080b.getWidth() * right.f6079a;
                if (scroll >= edge && edge != 0) {
                    event.setAction(3);
                    super.onTouchEvent(event);
                    return true;
                }
            }
        }
    }
    return super.onTouchEvent(event);
}
    public final void scrollTo(int i10, int i11) {
        c cVar = this.f6067n;
        if (cVar == null) {
            super.scrollTo(i10, i11);
            return;
        }
        c.Checker cVarC = cVar.c(i10, i11);
        this.f6068o = cVarC.c;
        if (cVarC.f3897a != getScrollX()) {
            super.scrollTo(cVarC.f3897a, cVarC.f3898b);
        }
    }

    public void setOpenPercent(float f3) {
        this.d = f3;
    }

    public void setScrollerDuration(int i10) {
        this.f6059e = i10;
    }

    public void setSwipeEnable(boolean z4) {
        this.f6070q = z4;
    }
}
