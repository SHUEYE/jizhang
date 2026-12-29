package l5;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.cxincx.jz.widget.keyboard.KeyboardWidget;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyboardWidget f7598b;

    public /* synthetic */ b(KeyboardWidget keyboardWidget, int i10) {
        this.f7597a = i10;
        this.f7598b = keyboardWidget;
    }
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f7597a) {
            case 0:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                KeyboardWidget keyboardWidget = this.f7598b;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) keyboardWidget.f2499a.keyboardLayoutCalculate.getLayoutParams();
                layoutParams.width = iIntValue;
                keyboardWidget.f2499a.keyboardLayoutCalculate.setLayoutParams(layoutParams);
                break;
            case 1:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                KeyboardWidget keyboardWidget2 = this.f7598b;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) keyboardWidget2.f2499a.keyboardLayoutCalculate.getLayoutParams();
                layoutParams2.width = iIntValue2;
                keyboardWidget2.f2499a.keyboardLayoutCalculate.setLayoutParams(layoutParams2);
                break;
            case 2:
                int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                KeyboardWidget keyboardWidget3 = this.f7598b;
                ViewGroup.LayoutParams layoutParams3 = keyboardWidget3.f2499a.keyboardTvDisplay.getLayoutParams();
                layoutParams3.height = iIntValue3;
                keyboardWidget3.f2499a.keyboardTvDisplay.setLayoutParams(layoutParams3);
                break;
            default:
                int iIntValue4 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                KeyboardWidget keyboardWidget4 = this.f7598b;
                ViewGroup.LayoutParams layoutParams4 = keyboardWidget4.f2499a.keyboardTvDisplay.getLayoutParams();
                layoutParams4.height = iIntValue4;
                keyboardWidget4.f2499a.keyboardTvDisplay.setLayoutParams(layoutParams4);
                break;
        }
    }
}
