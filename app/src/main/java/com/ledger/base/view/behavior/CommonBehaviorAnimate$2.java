package com.ledger.base.view.behavior;

import android.view.View;
import androidx.core.view.ViewPropertyAnimatorListener;

/* JADX INFO: loaded from: classes3.dex */
class CommonBehaviorAnimate$2 implements ViewPropertyAnimatorListener {
    public void onAnimationCancel(View view) {
    }
    public void onAnimationEnd(View view) {
    }
    public void onAnimationStart(View view) {
        view.setVisibility(0);
    }
}
