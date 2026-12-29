package e6;

import android.util.Property;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6222a = new d(f.class, "circularReveal");

    public d(Class cls, String str) {
        super(cls, str);
    }
    public final Object get(Object obj) {
        return ((g) obj).getRevealInfo();
    }
    public final void set(Object obj, Object obj2) {
        ((g) obj).setRevealInfo((f) obj2);
    }
}
