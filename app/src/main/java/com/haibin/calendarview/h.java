package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CalendarLayout f4085b;

    public /* synthetic */ h(CalendarLayout calendarLayout, int i10) {
        this.f4084a = i10;
        this.f4085b = calendarLayout;
    }
    public final void onAnimationEnd(Animator animator) {
        switch (this.f4084a) {
            case 0:
                super.onAnimationEnd(animator);
                CalendarLayout calendarLayout = this.f4085b;
                calendarLayout.f4028p = false;
                if (calendarLayout.f4021i == 2) {
                    calendarLayout.requestLayout();
                }
                if (calendarLayout.d.getVisibility() != 0) {
                    v vVar = calendarLayout.f4033u;
                }
                calendarLayout.f4019f.setVisibility(8);
                calendarLayout.d.setVisibility(0);
                calendarLayout.f4033u.getClass();
                calendarLayout.c = false;
                break;
            default:
                super.onAnimationEnd(animator);
                CalendarLayout calendarLayout2 = this.f4085b;
                calendarLayout2.f4028p = false;
                CalendarLayout.a(calendarLayout2);
                calendarLayout2.c = true;
                break;
        }
    }
}
