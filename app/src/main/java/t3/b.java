package t3;

import android.content.Context;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9027b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b() {
        super(null);
        this.f9027b = 0;
    }

    public /* synthetic */ b(Context context, int i10) {
        super(context);
        this.f9027b = i10;
    }
    public final int a() {
        switch (this.f9027b) {
            case 0:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_9);
            case 1:
                return l3.b.c(this.f9028a, 1, 0, false, 0);
            case 2:
                return f6.e.b(this.f9028a, a6.c.colorPrimaryContainer, ViewCompat.MEASURED_STATE_MASK);
            default:
                return l3.b.c(this.f9028a, 0, 0, false, 0);
        }
    }
    public final int b() {
        switch (this.f9027b) {
            case 0:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_9);
            case 1:
                return l3.b.d(this.f9028a, 1, 0, false, 0);
            case 2:
                return f6.e.b(this.f9028a, a6.c.colorOnPrimaryContainer, ViewCompat.MEASURED_STATE_MASK);
            default:
                return l3.b.d(this.f9028a, 0, 0, false, 0);
        }
    }
}
