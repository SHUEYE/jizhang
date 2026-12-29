package com.haibin.calendarview;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CalendarLayout f4083b;

    public /* synthetic */ g(CalendarLayout calendarLayout, int i10) {
        this.f4082a = i10;
        this.f4083b = calendarLayout;
    }
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f4082a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f;
                CalendarLayout calendarLayout = this.f4083b;
                calendarLayout.d.setTranslationY(calendarLayout.f4024l * (fFloatValue / calendarLayout.f4023k));
                calendarLayout.f4028p = true;
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f;
                CalendarLayout calendarLayout2 = this.f4083b;
                calendarLayout2.d.setTranslationY(calendarLayout2.f4024l * (fFloatValue2 / calendarLayout2.f4023k));
                calendarLayout2.f4028p = true;
                break;
        }
    }
}
