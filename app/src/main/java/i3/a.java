package i3;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends b {
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6479f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f6481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f6482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f6483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6484l;

    public a(String str, double d, double d7) {
        super(str, 0.0d);
        this.f6479f = -1L;
        this.f6481i = d;
        this.f6482j = d7;
        this.f6483k = d7 - d;
        double d10 = d + d7;
        Math.ceil((d / d10) * 100.0d);
        Math.ceil((d7 / d10) * 100.0d);
    }

    public a(String str, double d, Object obj, long j3, int i10) {
        super(str, d);
        this.g = obj;
        this.f6479f = j3;
        this.f6478e = i10;
    }
}
