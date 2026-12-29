package com.ledger.jz.setting.auto;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoWidget f2086b;

    public /* synthetic */ t(AutoWidget autoWidget, int i10) {
        this.f2085a = i10;
        this.f2086b = autoWidget;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.auto.AutoWidget.e(com.ledger.jz.setting.auto.AutoWidget, android.animation.ValueAnimator):void */
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2085a) {
            case 0:
                this.f2086b.lambda$startEnterAnimation$0(valueAnimator);
                break;
            case 1:
                this.f2086b.lambda$startExitAnimation$1(valueAnimator);
                break;
            case 2:
                this.f2086b.lambda$toggleBgView$2(valueAnimator);
                break;
            default:
                this.f2086b.lambda$toggleBgView$3(valueAnimator);
                break;
        }
    }
}
