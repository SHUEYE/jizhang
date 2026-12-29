package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CalendarView f4088b;

    public /* synthetic */ j(CalendarView calendarView, int i10) {
        this.f4087a = i10;
        this.f4088b = calendarView;
    }
    public final void onAnimationEnd(Animator animator) {
        switch (this.f4087a) {
            case 0:
                super.onAnimationEnd(animator);
                this.f4088b.f4037f.setVisibility(0);
                break;
            default:
                super.onAnimationEnd(animator);
                CalendarView calendarView = this.f4088b;
                calendarView.f4034a.getClass();
                CalendarLayout calendarLayout = calendarView.g;
                if (calendarLayout != null) {
                    ViewGroup viewGroup = calendarLayout.f4020h;
                    if (viewGroup != null) {
                        viewGroup.setTranslationY(calendarLayout.getHeight() - calendarLayout.d.getHeight());
                        calendarLayout.f4020h.setVisibility(0);
                        calendarLayout.f4020h.animate().translationY(0.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter() {});
                    }
                    if (calendarView.g.d.getVisibility() == 0) {
                        calendarView.f4035b.setVisibility(0);
                    } else {
                        calendarView.c.setVisibility(0);
                        calendarView.g.d(240);
                    }
                } else {
                    calendarView.f4035b.setVisibility(0);
                }
                calendarView.f4035b.clearAnimation();
                break;
        }
    }
}
