package e6;

import android.util.Property;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f6223a = new e(Integer.class, "circularRevealScrimColor");

    public e(Class cls, String str) {
        super(cls, str);
    }
    public final Object get(Object obj) {
        return Integer.valueOf(((g) obj).getCircularRevealScrimColor());
    }
    public final void set(Object obj, Object obj2) {
        ((g) obj).setCircularRevealScrimColor(((Integer) obj2).intValue());
    }
}
