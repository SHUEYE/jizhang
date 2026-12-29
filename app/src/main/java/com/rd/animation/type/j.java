package com.rd.animation.type;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o7.h f4164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4165b;
    public final /* synthetic */ l c;

    public j(l lVar, o7.h hVar, boolean z4) {
        this.c = lVar;
        this.f4164a = hVar;
        this.f4165b = z4;
    }
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        l lVar = this.c;
        lVar.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        boolean z4 = lVar.g;
        o7.h hVar = this.f4164a;
        boolean z7 = this.f4165b;
        if (z4) {
            if (z7) {
                hVar.f7916a = iIntValue;
            } else {
                hVar.f7917b = iIntValue;
            }
        } else if (z7) {
            hVar.f7917b = iIntValue;
        } else {
            hVar.f7916a = iIntValue;
        }
        k7.b bVar = lVar.f4147b;
        if (bVar != null) {
            bVar.a(hVar);
        }
    }
}
