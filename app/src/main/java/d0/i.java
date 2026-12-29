package d0;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6105b;

    public /* synthetic */ i(View view, int i10) {
        this.f6104a = i10;
        this.f6105b = view;
    }
    public final void run() {
        switch (this.f6104a) {
            case 0:
                this.f6105b.setEnabled(true);
                break;
            default:
                View view = this.f6105b;
                com.ledger.jz.core.state.d.f9452i0 = view.getHeight();
                com.ledger.jz.core.state.d.f9454j0 = view.getWidth();
                j7.c.a("updateCoverSize w" + com.ledger.jz.core.state.d.f9454j0 + " h" + com.ledger.jz.core.state.d.f9452i0);
                break;
        }
    }
}
