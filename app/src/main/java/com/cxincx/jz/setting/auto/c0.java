package com.cxincx.jz.setting.auto;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2023b;
    public final /* synthetic */ AutoWidget c;

    public /* synthetic */ c0(AutoWidget autoWidget, int i10) {
        this.f2023b = i10;
        this.c = autoWidget;
    }

    @Override
    public void onAnimationStart(Animation animation) {
    }

    @Override
    public void onAnimationRepeat(Animation animation) {
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        switch (this.f2023b) {
            case 0:
                this.c.mBgAnimating = false;
                break;
            default:
                AutoWidget autoWidget = this.c;
                autoWidget.dismissImmediately();
                autoWidget.mBgAnimating = false;
                break;
        }
    }
}
