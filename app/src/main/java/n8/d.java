package n8;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f7785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f7786b;
    public Object c;
    public a d;

    public final synchronized void a() {
        this.f7785a = true;
        b bVar = this.f7786b;
        if (bVar != null) {
            bVar.a(this.d, this.c);
            this.f7786b = null;
            this.d = null;
            this.c = null;
        }
    }
}
