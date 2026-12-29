package v1;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f9154e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f9156b;
    public final String c;
    public volatile byte[] d;

    public f(String str, Object obj, e eVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.c = str;
        this.f9155a = obj;
        this.f9156b = eVar;
    }

    public static f a(Object obj, String str) {
        return new f(str, obj, f9154e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.c.equals(((f) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return androidx.appcompat.app.f.q(new StringBuilder("Option{key='"), this.c, "'}");
    }
}
