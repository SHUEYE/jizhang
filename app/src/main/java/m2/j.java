package m2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7634a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7635b;
    public long c;

    public j(long j3) {
        this.f7635b = j3;
    }

    public final synchronized Object a(Object obj) {
        i iVar;
        iVar = (i) this.f7634a.get(obj);
        return iVar != null ? iVar.f7632a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public void c(Object obj, Object obj2) {
    }

    public final synchronized Object d(Object obj, Object obj2) {
        int iB = b(obj2);
        long j3 = iB;
        if (j3 >= this.f7635b) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.c += j3;
        }
        i iVar = (i) this.f7634a.put(obj, obj2 == null ? null : new i(iB, obj2));
        if (iVar != null) {
            this.c -= (long) iVar.f7633b;
            if (!iVar.f7632a.equals(obj2)) {
                c(obj, iVar.f7632a);
            }
        }
        e(this.f7635b);
        return iVar != null ? iVar.f7632a : null;
    }

    public final synchronized void e(long j3) {
        while (this.c > j3) {
            Iterator it = this.f7634a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            i iVar = (i) entry.getValue();
            this.c -= (long) iVar.f7633b;
            Object key = entry.getKey();
            it.remove();
            c(key, iVar.f7632a);
        }
    }
}
