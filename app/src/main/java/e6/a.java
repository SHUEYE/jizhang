package e6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f6216b;

    public /* synthetic */ a(g gVar, int i10) {
        this.f6215a = i10;
        this.f6216b = gVar;
    }
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6215a) {
            case 0:
                this.f6216b.destroyCircularRevealCache();
                break;
            default:
                g gVar = this.f6216b;
                f revealInfo = gVar.getRevealInfo();
                revealInfo.c = Float.MAX_VALUE;
                gVar.setRevealInfo(revealInfo);
                break;
        }
    }
    public void onAnimationStart(Animator animator) {
        switch (this.f6215a) {
            case 0:
                this.f6216b.buildCircularRevealCache();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
