package w3;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static void a(FloatingActionButton floatingActionButton) {
        int i10;
        int i11 = d.f9443b;
        if (i11 == 1) {
            i10 = 1;
        } else {
            i10 = i11 == 2 ? 3 : 5;
        }
        ViewGroup.LayoutParams layoutParams = floatingActionButton.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = i10 | 80;
            floatingActionButton.setLayoutParams(layoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = floatingActionButton.getLayoutParams();
        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.gravity = i10 | 80;
            floatingActionButton.setLayoutParams(layoutParams4);
            return;
        }
        ViewGroup.LayoutParams layoutParams5 = floatingActionButton.getLayoutParams();
        if (layoutParams5 instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
            layoutParams6.removeRule(14);
            layoutParams6.removeRule(9);
            layoutParams6.removeRule(11);
            if (i11 == 1) {
                layoutParams6.addRule(14);
            } else if (i11 == 2) {
                layoutParams6.addRule(9);
            } else {
                layoutParams6.addRule(11);
            }
            floatingActionButton.setLayoutParams(layoutParams6);
        }
    }
}
