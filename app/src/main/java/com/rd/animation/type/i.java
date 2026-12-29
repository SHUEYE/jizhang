package com.rd.animation.type;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends l {
    public i(k7.b bVar) {
        super(bVar);
    }

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o7.g f4163i;
    public final /* bridge */ /* synthetic */ l f(float f3) {
        g(f3);
        return this;
    }

    public final void g(float f3) {
        Animator animator = this.c;
        if (animator != null) {
            long j3 = (long) (f3 * this.f4146a);
            int size = ((AnimatorSet) animator).getChildAnimations().size();
            for (int i10 = 0; i10 < size; i10++) {
                ValueAnimator valueAnimator = (ValueAnimator) ((AnimatorSet) this.c).getChildAnimations().get(i10);
                long startDelay = j3 - valueAnimator.getStartDelay();
                long duration = valueAnimator.getDuration();
                if (startDelay > duration) {
                    startDelay = duration;
                } else if (startDelay < 0) {
                    startDelay = 0;
                }
                if ((i10 != size - 1 || startDelay > 0) && valueAnimator.getValues() != null && valueAnimator.getValues().length > 0) {
                    valueAnimator.setCurrentPlayTime(startDelay);
                }
            }
        }
    }
}
