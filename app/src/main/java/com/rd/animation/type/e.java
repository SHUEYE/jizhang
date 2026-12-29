package com.rd.animation.type;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {
    public e(k7.b bVar) {
        super(bVar);
    }
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4154f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o7.b f4156i;
    public final Animator a() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        return animatorSet;
    }

    public final ValueAnimator d(int i10, int i11, long j3, DropAnimation$AnimationType dropAnimation$AnimationType) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j3);
        valueAnimatorOfInt.addUpdateListener(new c(this, dropAnimation$AnimationType));
        return valueAnimatorOfInt;
    }

    public final void e(int i10, int i11, int i12, int i13, int i14) {
        if (this.d == i10 && this.f4153e == i11 && this.f4154f == i12 && this.g == i13 && this.f4155h == i14) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.c = animatorSet;
        this.d = i10;
        this.f4153e = i11;
        this.f4154f = i12;
        this.g = i13;
        this.f4155h = i14;
        int i15 = (int) (((double) i14) / 1.5d);
        long j3 = this.f4146a;
        long j4 = j3 / 2;
        ValueAnimator valueAnimatorD = d(i10, i11, j3, DropAnimation$AnimationType.Width);
        DropAnimation$AnimationType dropAnimation$AnimationType = DropAnimation$AnimationType.Height;
        ValueAnimator valueAnimatorD2 = d(i12, i13, j4, dropAnimation$AnimationType);
        DropAnimation$AnimationType dropAnimation$AnimationType2 = DropAnimation$AnimationType.Radius;
        ValueAnimator valueAnimatorD3 = d(i14, i15, j4, dropAnimation$AnimationType2);
        ValueAnimator valueAnimatorD4 = d(i13, i12, j4, dropAnimation$AnimationType);
        ((AnimatorSet) this.c).play(valueAnimatorD2).with(valueAnimatorD3).with(valueAnimatorD).before(valueAnimatorD4).before(d(i15, i14, j4, dropAnimation$AnimationType2));
    }
}
