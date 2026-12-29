package f1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;
import v1.d;
import v1.g;
import x1.f;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements x1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6237b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6238e;
    public File a(d dVar) {
        String strB = ((f) this.f6237b).b(dVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(dVar);
        }
        try {
            l5.a aVarS = null;
            if (aVarS != null) {
                return ((File[]) aVarS.f7596b)[0];
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
    public void b(d dVar, c4.b bVar) {
    }

    public synchronized t1.c c() {
        try {
            if (((t1.c) this.f6238e) == null) {
                this.f6238e = t1.c.q((File) this.c, this.f6236a);
            }
        } catch (Throwable th) {
            throw (th instanceof RuntimeException) ? (RuntimeException) th : new RuntimeException(th);
        }
        return (t1.c) this.f6238e;
    }
}
