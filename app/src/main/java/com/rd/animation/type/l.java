package com.rd.animation.type;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class l extends a {
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4169f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o7.h f4170h;

    public l(k7.b bVar) {
        super(bVar);
        this.f4170h = new o7.h();
    }
    public final Animator a() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        return animatorSet;
    }

    public final k d(boolean z4) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (z4) {
            int i14 = this.d;
            int i15 = this.f4169f;
            i10 = i14 + i15;
            int i16 = this.f4168e;
            i11 = i16 + i15;
            i12 = i14 - i15;
            i13 = i16 - i15;
        } else {
            int i17 = this.d;
            int i18 = this.f4169f;
            i10 = i17 - i18;
            int i19 = this.f4168e;
            i11 = i19 - i18;
            i12 = i17 + i18;
            i13 = i19 + i18;
        }
        return new k(i10, i11, i12, i13);
    }

    public final ValueAnimator e(int i10, int i11, long j3, boolean z4, o7.h hVar) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j3);
        valueAnimatorOfInt.addUpdateListener(new j(this, hVar, z4));
        return valueAnimatorOfInt;
    }

    public l f(float f3) {
        Animator animator = this.c;
        if (animator != null) {
            long j3 = (long) (f3 * this.f4146a);
            Iterator<Animator> it = ((AnimatorSet) animator).getChildAnimations().iterator();
            while (it.hasNext()) {
                ValueAnimator valueAnimator = (ValueAnimator) it.next();
                long duration = valueAnimator.getDuration();
                if (j3 <= duration) {
                    duration = j3;
                }
                valueAnimator.setCurrentPlayTime(duration);
                j3 -= duration;
            }
        }
        return this;
    }
}
