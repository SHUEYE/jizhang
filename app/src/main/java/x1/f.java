package x1;

import androidx.core.util.Pools;
import m2.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public final j f9417a = new j(1000);
    public final Pools.Pool f9418b = null;

    public final String a(v1.d dVar) {
        return dVar == null ? "" : String.valueOf(dVar.hashCode());
    }

    public final String b(v1.d dVar) {
        String str;
        synchronized (this.f9417a) {
            str = (String) this.f9417a.a(dVar);
        }
        if (str == null) {
            str = a(dVar);
        }
        synchronized (this.f9417a) {
            this.f9417a.d(dVar, str);
        }
        return str;
    }
}
