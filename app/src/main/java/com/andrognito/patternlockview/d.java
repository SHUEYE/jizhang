package com.andrognito.patternlockview;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PatternLockView f740b;

    public d(PatternLockView patternLockView, f fVar) {
        this.f740b = patternLockView;
        this.f739a = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f739a.f741a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f740b.invalidate();
    }
}
