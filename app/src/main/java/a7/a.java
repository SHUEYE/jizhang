package a7;

import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f42a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f43b;
    public final int c;

    public a(Type type) {
        Objects.requireNonNull(type);
        Type typeA = com.google.gson.internal.$Gson$Types.canonicalize(type);
        this.f43b = typeA;
        this.f42a = com.google.gson.internal.$Gson$Types.getRawType(typeA);
        this.c = typeA.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return com.google.gson.internal.$Gson$Types.equals(this.f43b, ((a) obj).f43b);
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return com.google.gson.internal.$Gson$Types.typeToString(this.f43b);
    }
}
