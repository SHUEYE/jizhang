package u2;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.cxincx.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements OnApplyWindowInsetsListener, AccessibilityViewCommand {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9123b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(int i10, int i11, Object obj) {
        this.f9122a = i11;
        this.f9123b = obj;
        this.c = i10;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.f9122a) {
            case 0:
                j.h(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).bottom + this.c, (View) this.f9123b);
                break;
            default:
                j.l(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).bottom + this.c, (View) this.f9123b);
                break;
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        ((SideSheetBehavior) this.f9123b).setState(this.c);
        return true;
    }
}
