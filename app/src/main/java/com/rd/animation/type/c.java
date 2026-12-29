package com.rd.animation.type;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DropAnimation$AnimationType f4150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f4151b;

    public c(e eVar, DropAnimation$AnimationType dropAnimation$AnimationType) {
        this.f4151b = eVar;
        this.f4150a = dropAnimation$AnimationType;
    }
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        e eVar = this.f4151b;
        eVar.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i10 = d.f4152a[this.f4150a.ordinal()];
        o7.b bVar = eVar.f4156i;
        if (i10 == 1) {
            bVar.f7909a = iIntValue;
        } else if (i10 == 2) {
            bVar.f7910b = iIntValue;
        } else if (i10 == 3) {
            bVar.c = iIntValue;
        }
        k7.b bVar2 = eVar.f4147b;
        if (bVar2 != null) {
            bVar2.a(bVar);
        }
    }
}
