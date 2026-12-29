package da;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f6188b;
    public j c;

    public static j a(p pVar, Object obj) {
        ArrayList arrayList = d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size <= 0) {
                    j jVar = new j();
                    jVar.f6187a = obj;
                    jVar.f6188b = pVar;
                    return jVar;
                }
                j jVar2 = (j) arrayList.remove(size - 1);
                jVar2.f6187a = obj;
                jVar2.f6188b = pVar;
                jVar2.c = null;
                return jVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
