package com.cxincx.jz.setting.auto;

import android.animation.Animator;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f2089a;

    public v(w wVar) {
        this.f2089a = wVar;
    }
    public final void onAnimationCancel(Animator animator) {
    }
    public final void onAnimationEnd(Animator animator) {
        this.f2089a.f2091b.mBinding.layoutTip.setVisibility(8);
    }
    public final void onAnimationRepeat(Animator animator) {
    }
    public final void onAnimationStart(Animator animator) {
    }
}
