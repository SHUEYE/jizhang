package l5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.cxincx.jz.widget.keyboard.KeyboardWidget;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyboardWidget f7600b;

    public /* synthetic */ c(KeyboardWidget keyboardWidget, int i10) {
        this.f7599a = i10;
        this.f7600b = keyboardWidget;
    }
    public final void onAnimationEnd(Animator animator) {
        switch (this.f7599a) {
            case 0:
                KeyboardWidget keyboardWidget = this.f7600b;
                keyboardWidget.f2499a.keyboardLayoutCalculate.setVisibility(8);
                keyboardWidget.f2499a.keyboardLayoutCalculate.setAlpha(1.0f);
                break;
            default:
                KeyboardWidget keyboardWidget2 = this.f7600b;
                keyboardWidget2.f2499a.keyboardTvDisplay.setVisibility(8);
                keyboardWidget2.f2499a.keyboardTvDisplay.setAlpha(1.0f);
                keyboardWidget2.i("");
                break;
        }
    }
}
