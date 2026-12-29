package o9;

import java.util.Objects;
import net.lingala.zip4j.headers.HeaderSignature;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7989u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public byte[] f7990w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f7991x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f7992y;

    public e() {
        this.f799b = HeaderSignature.CENTRAL_DIRECTORY;
    }
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        e eVar = (e) obj;
        j jVar = this.f7979p;
        long j3 = jVar != null ? jVar.f8003e : this.f7991x;
        j jVar2 = eVar.f7979p;
        return j3 == (jVar2 != null ? jVar2.f8003e : eVar.f7991x);
    }

    public final int hashCode() {
        String str = this.f7975l;
        j jVar = this.f7979p;
        return Objects.hash(str, Long.valueOf(jVar != null ? jVar.f8003e : this.f7991x));
    }
    public final String toString() {
        return this.f7975l;
    }
}
