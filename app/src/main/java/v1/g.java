package v1;

import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CachedHashCodeArrayMap f9157b = new CachedHashCodeArrayMap();

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: K */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f9157b.size(); i10++) {
            f fVar = (f) this.f9157b.keyAt(i10);
            Object objValueAt = this.f9157b.valueAt(i10);
            e eVar = fVar.f9156b;
            if (fVar.d == null) {
                fVar.d = fVar.c.getBytes(d.f9153a);
            }
            eVar.c(fVar.d, objValueAt, messageDigest);
        }
    }

    public final Object c(f fVar) {
        CachedHashCodeArrayMap cachedHashCodeArrayMap = this.f9157b;
        return cachedHashCodeArrayMap.containsKey(fVar) ? cachedHashCodeArrayMap.get(fVar) : fVar.f9155a;
    }
    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f9157b.equals(((g) obj).f9157b);
        }
        return false;
    }
    public final int hashCode() {
        return this.f9157b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f9157b + '}';
    }
}
