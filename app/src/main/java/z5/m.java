package z5;

import android.content.Context;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OverScroller f9588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9589b;
    public int c;
    public final /* synthetic */ n d;

    public m(n nVar, Context context) {
        this.d = nVar;
        this.f9588a = new OverScroller(context);
    }
    public final void run() {
        OverScroller overScroller = this.f9588a;
        if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            n nVar = this.d;
            nVar.f9599m.postTranslate(this.f9589b - currX, this.c - currY);
            nVar.a();
            this.f9589b = currX;
            this.c = currY;
            nVar.f9594h.postOnAnimation(this);
        }
    }
}
