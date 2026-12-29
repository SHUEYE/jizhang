package n8;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f7789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7790b;
    public a c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o3.c f7792f;
    public k8.b g;

    public g(b bVar, Object obj) {
        this.f7789a = bVar;
        this.f7790b = obj;
    }

    public final d a(a aVar) {
        h hVar;
        if (this.d) {
            hVar = new h(aVar);
            aVar = hVar;
        } else {
            hVar = null;
        }
        this.c = aVar;
        d dVar = new d();
        b bVar = this.f7789a;
        dVar.f7786b = bVar;
        Object obj = this.f7790b;
        dVar.c = obj;
        dVar.d = aVar;
        if (hVar != null) {
            hVar.f7794b = dVar;
        }
        if (this.f7792f != null || this.g != null) {
            aVar = new f(this, dVar);
        }
        bVar.c(aVar, obj);
        if (!this.f7791e) {
            bVar.b(aVar, obj);
        }
        return dVar;
    }
}
