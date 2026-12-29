package z5;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9585b;
    public final long c = System.currentTimeMillis();
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f9587f;

    public l(n nVar, float f3, float f7, float f10, float f11) {
        this.f9587f = nVar;
        this.f9584a = f10;
        this.f9585b = f11;
        this.d = f3;
        this.f9586e = f7;
    }
    public final void run() {
        float fCurrentTimeMillis = (System.currentTimeMillis() - this.c) * 1.0f;
        n nVar = this.f9587f;
        float interpolation = nVar.f9590a.getInterpolation(Math.min(1.0f, fCurrentTimeMillis / nVar.f9591b));
        float f3 = this.f9586e;
        float f7 = this.d;
        nVar.f9608w.m(androidx.appcompat.app.f.b(f3, f7, interpolation, f7) / nVar.d(), this.f9584a, this.f9585b);
        if (interpolation < 1.0f) {
            nVar.f9594h.postOnAnimation(this);
        }
    }
}
