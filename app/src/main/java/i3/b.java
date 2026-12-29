package i3;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f6486b;
    public boolean c;

    public b(String str, double d) {
        this.f6485a = str;
        this.f6486b = d;
    }

    public b(String str, double d, boolean z4) {
        this.f6485a = str;
        this.f6486b = d;
        this.c = z4;
    }
    public final int compareTo(Object obj) {
        b bVar = (b) obj;
        if (bVar.c) {
            return -1;
        }
        if (this.c) {
            return 1;
        }
        double d = bVar.f6486b;
        double d7 = this.f6486b;
        if (d > d7) {
            return 1;
        }
        return d < d7 ? -1 : 0;
    }
}
