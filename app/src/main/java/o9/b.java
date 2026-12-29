package o9;

import java.util.List;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends ZipHeaderBase {
    public int c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CompressionMethod f7969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7970f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7974k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f7975l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7976m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public EncryptionMethod f7977n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7978o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j f7979p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f7980q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7981r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f7982s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7983t;

    public b() {
        super(4);
        this.g = 0L;
        this.f7971h = 0L;
        this.f7972i = 0L;
        this.f7977n = EncryptionMethod.NONE;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            return this.f7975l.equals(((b) obj).f7975l);
        }
        return false;
    }
}
