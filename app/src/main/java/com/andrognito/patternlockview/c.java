package com.andrognito.patternlockview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.haibin.calendarview.CalendarLayout;
import com.haibin.calendarview.v;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f738b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f737a = i10;
        this.f738b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f737a) {
            case 0:
                ((f) this.f738b).d = null;
                break;
            case 1:
                a aVar = (a) this.f738b;
                if (aVar != null) {
                    aVar.run();
                }
                break;
            case 8:
                super.onAnimationEnd(animator);
                com.haibin.calendarview.f fVar = (com.haibin.calendarview.f) this.f738b;
                CalendarLayout calendarLayout = fVar.f4079b;
                calendarLayout.f4028p = false;
                calendarLayout.c = true;
                CalendarLayout.a(calendarLayout);
                v vVar = fVar.f4079b.f4033u;
                if (vVar != null) {
                    vVar.getClass();
                }
                break;
            case 10:
                View view = (View) this.f738b;
                if (view != null) {
                    view.setVisibility(0);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }
}
