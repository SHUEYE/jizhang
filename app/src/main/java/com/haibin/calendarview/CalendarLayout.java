package com.haibin.calendarview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class CalendarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4017b;
    public boolean c;
    public MonthViewPager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CalendarView f4018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeekViewPager f4019f;
    public YearViewPager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewGroup f4020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4022j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4025m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4026n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4028p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final VelocityTracker f4030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4032t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public v f4033u;

    public CalendarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4024l = 0;
        this.f4028p = false;
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e0.CalendarLayout);
        this.f4029q = typedArrayObtainStyledAttributes.getResourceId(e0.CalendarLayout_calendar_content_view_id, 0);
        this.f4017b = typedArrayObtainStyledAttributes.getInt(e0.CalendarLayout_default_status, 0);
        this.f4022j = typedArrayObtainStyledAttributes.getInt(e0.CalendarLayout_calendar_show_mode, 0);
        this.f4021i = typedArrayObtainStyledAttributes.getInt(e0.CalendarLayout_gesture_mode, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f4030r = VelocityTracker.obtain();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        viewConfiguration.getScaledTouchSlop();
        this.f4031s = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public static void a(CalendarLayout calendarLayout) {
        if (calendarLayout.f4019f.getVisibility() != 0) {
            v vVar = calendarLayout.f4033u;
        }
        WeekViewPager weekViewPager = calendarLayout.f4019f;
        if (weekViewPager != null && weekViewPager.getAdapter() != null) {
            calendarLayout.f4019f.getAdapter().notifyDataSetChanged();
            calendarLayout.f4019f.setVisibility(0);
        }
        calendarLayout.d.setVisibility(4);
    }

    private int getCalendarViewHeight() {
        if (this.d.getVisibility() == 0) {
            return this.d.getHeight() + this.f4033u.g0;
        }
        v vVar = this.f4033u;
        return vVar.g0 + vVar.f4096e0;
    }

    public final boolean b(int i10) {
        int i11 = 0;
        if (this.f4028p || this.f4022j == 1 || this.f4020h == null) {
            return false;
        }
        if (this.d.getVisibility() != 0) {
            this.f4019f.setVisibility(8);
            if (this.d.getVisibility() != 0) {
                v vVar = this.f4033u;
            }
            this.c = false;
            this.d.setVisibility(0);
        }
        ViewGroup viewGroup = this.f4020h;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(i10);
        objectAnimatorOfFloat.addUpdateListener(new g(this, i11));
        objectAnimatorOfFloat.addListener(new h(this, i11));
        objectAnimatorOfFloat.start();
        return true;
    }

    public final boolean c() {
        ViewGroup viewGroup = this.f4020h;
        if (viewGroup instanceof RecyclerView) {
            return ((RecyclerView) viewGroup).computeVerticalScrollOffset() == 0;
        }
        if (!(viewGroup instanceof AbsListView)) {
            return viewGroup.getScrollY() == 0;
        }
        AbsListView absListView = (AbsListView) viewGroup;
        return absListView.getFirstVisiblePosition() == 0 && absListView.getChildAt(0).getTop() == 0;
    }

    public final boolean d(int i10) {
        ViewGroup viewGroup;
        int i11 = 1;
        if (this.f4021i == 2) {
            requestLayout();
        }
        if (this.f4028p || (viewGroup = this.f4020h) == null) {
            return false;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -this.f4023k);
        objectAnimatorOfFloat.setDuration(i10);
        objectAnimatorOfFloat.addUpdateListener(new g(this, i11));
        objectAnimatorOfFloat.addListener(new h(this, i11));
        objectAnimatorOfFloat.start();
        return true;
    }
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (!this.f4028p && this.f4021i != 2) {
            if (this.g == null || (calendarView = this.f4018e) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f4020h) == null || viewGroup.getVisibility() != 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int i10 = this.f4022j;
            if (i10 == 2 || i10 == 1) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (this.g.getVisibility() == 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            this.f4033u.getClass();
            int action = motionEvent.getAction();
            float y3 = motionEvent.getY();
            if (action != 2 || y3 - this.f4026n <= 0.0f || this.f4020h.getTranslationY() != (-this.f4023k) || !c()) {
                return super.dispatchTouchEvent(motionEvent);
            }
            requestDisallowInterceptTouchEvent(false);
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        this.d.setTranslationY(this.f4024l * ((this.f4020h.getTranslationY() * 1.0f) / this.f4023k));
    }

    public final void f() {
        ViewGroup viewGroup;
        v vVar = this.f4033u;
        Calendar calendar = vVar.f4119s0;
        if (vVar.c == 0) {
            this.f4023k = this.f4032t * 5;
        } else {
            this.f4023k = a0.j(calendar.getYear(), calendar.getMonth(), this.f4032t, this.f4033u.f4091b) - this.f4032t;
        }
        if (this.f4019f.getVisibility() != 0 || (viewGroup = this.f4020h) == null) {
            return;
        }
        viewGroup.setTranslationY(-this.f4023k);
    }

    public final void g(int i10) {
        this.f4024l = (((i10 + 7) / 7) - 1) * this.f4032t;
    }

    public final void h(int i10) {
        this.f4024l = (i10 - 1) * this.f4032t;
    }
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.d = (MonthViewPager) findViewById(c0.vp_month);
        this.f4019f = (WeekViewPager) findViewById(c0.vp_week);
        if (getChildCount() > 0) {
            this.f4018e = (CalendarView) getChildAt(0);
        }
        this.f4020h = (ViewGroup) findViewById(this.f4029q);
        this.g = (YearViewPager) findViewById(c0.selectLayout);
    }
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.f4028p) {
            return true;
        }
        if (this.f4021i == 2) {
            return false;
        }
        if (this.g == null || (calendarView = this.f4018e) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f4020h) == null || viewGroup.getVisibility() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int i10 = this.f4022j;
        if (i10 == 2 || i10 == 1) {
            return false;
        }
        if (this.g.getVisibility() == 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.f4033u.getClass();
        int action = motionEvent.getAction();
        float y3 = motionEvent.getY();
        float x2 = motionEvent.getX();
        if (action == 0) {
            this.f4016a = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f4025m = y3;
            this.f4026n = y3;
            this.f4027o = x2;
        } else if (action == 2) {
            float f3 = y3 - this.f4026n;
            float f7 = x2 - this.f4027o;
            if (f3 < 0.0f && this.f4020h.getTranslationY() == (-this.f4023k)) {
                return false;
            }
            if (f3 > 0.0f && this.f4020h.getTranslationY() == (-this.f4023k)) {
                v vVar = this.f4033u;
                if (y3 >= vVar.f4096e0 + vVar.g0 && !c()) {
                    return false;
                }
            }
            if (f3 > 0.0f && this.f4020h.getTranslationY() == 0.0f && y3 >= a0.d(getContext(), 98.0f)) {
                return false;
            }
            if (Math.abs(f3) > Math.abs(f7) && ((f3 > 0.0f && this.f4020h.getTranslationY() <= 0.0f) || (f3 < 0.0f && this.f4020h.getTranslationY() >= (-this.f4023k)))) {
                this.f4026n = y3;
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
    public final void onMeasure(int i10, int i11) {
        if (this.f4020h == null || this.f4018e == null) {
            super.onMeasure(i10, i11);
            return;
        }
        int year = this.f4033u.f4119s0.getYear();
        int month = this.f4033u.f4119s0.getMonth();
        int iD = a0.d(getContext(), 1.0f);
        v vVar = this.f4033u;
        int i12 = iD + vVar.g0;
        int iK = a0.k(year, month, vVar.f4096e0, vVar.f4091b, vVar.c) + i12;
        int size = View.MeasureSpec.getSize(i11);
        if (this.f4033u.f0) {
            super.onMeasure(i10, i11);
            this.f4020h.measure(i10, View.MeasureSpec.makeMeasureSpec((size - i12) - this.f4033u.f4096e0, 1073741824));
            ViewGroup viewGroup = this.f4020h;
            viewGroup.layout(viewGroup.getLeft(), this.f4020h.getTop(), this.f4020h.getRight(), this.f4020h.getBottom());
            return;
        }
        if (iK >= size && this.d.getHeight() > 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(iK + i12 + this.f4033u.g0, 1073741824);
            size = iK;
        } else if (iK < size && this.d.getHeight() > 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        if (this.f4022j == 2 || this.f4018e.getVisibility() == 8) {
            iK = this.f4018e.getVisibility() == 8 ? 0 : this.f4018e.getHeight();
        } else if (this.f4021i != 2 || this.f4028p || this.d.getVisibility() != 0) {
            size -= i12;
            iK = this.f4032t;
        }
        int i13 = size - iK;
        super.onMeasure(i10, i11);
        this.f4020h.measure(i10, View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
        ViewGroup viewGroup2 = this.f4020h;
        viewGroup2.layout(viewGroup2.getLeft(), this.f4020h.getTop(), this.f4020h.getRight(), this.f4020h.getBottom());
    }
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        if (bundle.getBoolean("isExpand")) {
            post(new f(this, 0));
        } else {
            post(new f(this, 1));
        }
        super.onRestoreInstanceState(parcelable2);
    }
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putBoolean("isExpand", this.d.getVisibility() == 0);
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        CalendarView calendarView;
        int iFindPointerIndex;
        if (this.f4021i == 2 || (i10 = this.f4022j) == 2 || i10 == 1 || this.f4033u == null || this.f4020h == null || (calendarView = this.f4018e) == null || calendarView.getVisibility() == 8) {
            return false;
        }
        int action = motionEvent.getAction();
        float y3 = motionEvent.getY();
        VelocityTracker velocityTracker = this.f4030r;
        velocityTracker.addMovement(motionEvent);
        if (action == 0) {
            this.f4016a = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f4025m = y3;
            this.f4026n = y3;
            return true;
        }
        if (action == 1) {
            velocityTracker.computeCurrentVelocity(1000, this.f4031s);
            float yVelocity = velocityTracker.getYVelocity();
            if (this.f4020h.getTranslationY() == 0.0f || this.f4020h.getTranslationY() == this.f4023k) {
                b(240);
            } else {
                if (Math.abs(yVelocity) >= 800.0f) {
                    if (yVelocity < 0.0f) {
                        d(240);
                    } else {
                        b(240);
                    }
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getY() - this.f4025m > 0.0f) {
                    b(240);
                } else {
                    d(240);
                }
            }
        } else if (action == 2) {
            if (motionEvent.findPointerIndex(this.f4016a) == -1) {
                this.f4016a = -1;
            }
            if (this.f4016a == -1) {
                this.f4026n = y3;
                this.f4016a = 1;
            }
            float f3 = y3 - this.f4026n;
            if (f3 < 0.0f && this.f4020h.getTranslationY() == (-this.f4023k)) {
                this.f4026n = y3;
                motionEvent.setAction(0);
                dispatchTouchEvent(motionEvent);
                this.f4019f.setVisibility(0);
                this.d.setVisibility(4);
                if (!this.c) {
                    this.f4033u.getClass();
                }
                this.c = true;
                return true;
            }
            this.f4019f.setVisibility(8);
            this.d.setVisibility(0);
            if (f3 > 0.0f && this.f4020h.getTranslationY() + f3 >= 0.0f) {
                this.f4020h.setTranslationY(0.0f);
                e();
                this.f4026n = y3;
                return super.onTouchEvent(motionEvent);
            }
            if (f3 < 0.0f) {
                float translationY = this.f4020h.getTranslationY() + f3;
                float f7 = -this.f4023k;
                if (translationY <= f7) {
                    this.f4020h.setTranslationY(f7);
                    e();
                    this.f4026n = y3;
                    return super.onTouchEvent(motionEvent);
                }
            }
            ViewGroup viewGroup = this.f4020h;
            viewGroup.setTranslationY(viewGroup.getTranslationY() + f3);
            e();
            this.f4026n = y3;
        } else if (action == 3) {
            iFindPointerIndex = motionEvent.findPointerIndex(this.f4016a);
            if (iFindPointerIndex == -1) {
                this.f4016a = -1;
            }
            if (this.f4016a != -1) {
                this.f4026n = motionEvent.getY(iFindPointerIndex);
            }
        } else if (action == 5) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f4016a = pointerId;
            if (pointerId == 0) {
                this.f4026n = motionEvent.getY(pointerId);
            }
        } else if (action == 6) {
            iFindPointerIndex = motionEvent.findPointerIndex(this.f4016a);
            if (iFindPointerIndex == -1) {
                this.f4016a = -1;
            }
            if (this.f4016a != -1) {
                this.f4026n = motionEvent.getY(iFindPointerIndex);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setup(v vVar) {
        this.f4033u = vVar;
        this.f4032t = vVar.f4096e0;
        Calendar calendarB = vVar.f4117r0.isAvailable() ? vVar.f4117r0 : vVar.b();
        g((calendarB.getDay() + a0.m(calendarB, this.f4033u.f4091b)) - 1);
        f();
    }
}
