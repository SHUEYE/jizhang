package com.andrognito.patternlockview;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f734b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PatternLockView f736f;

    public b(PatternLockView patternLockView, f fVar, float f3, float f7, float f10, float f11) {
        this.f736f = patternLockView;
        this.f733a = fVar;
        this.f734b = f3;
        this.c = f7;
        this.d = f10;
        this.f735e = f11;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f3 = 1.0f - fFloatValue;
        float f7 = (this.c * fFloatValue) + (this.f734b * f3);
        f fVar = this.f733a;
        fVar.f742b = f7;
        fVar.c = (fFloatValue * this.f735e) + (f3 * this.d);
        this.f736f.invalidate();
    }
}
