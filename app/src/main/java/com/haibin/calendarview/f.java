package com.haibin.calendarview;

import android.animation.ObjectAnimator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CalendarLayout f4079b;

    public /* synthetic */ f(CalendarLayout calendarLayout, int i10) {
        this.f4078a = i10;
        this.f4079b = calendarLayout;
    }
    public final void run() {
        CalendarLayout calendarLayout = this.f4079b;
        switch (this.f4078a) {
            case 0:
                calendarLayout.b(0);
                break;
            case 1:
                calendarLayout.d(0);
                break;
            default:
                ViewGroup viewGroup = calendarLayout.f4020h;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -calendarLayout.f4023k);
                objectAnimatorOfFloat.setDuration(0L);
                objectAnimatorOfFloat.addUpdateListener(new com.cxincx.jz.setting.auto.u(6, this));
                objectAnimatorOfFloat.addListener(new com.andrognito.patternlockview.c(8, this));
                objectAnimatorOfFloat.start();
                break;
        }
    }
}
