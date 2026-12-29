package f6;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f6277a;
    public final boolean b() {
        if (this.f6277a == null) {
            try {
                Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                declaredMethod.setAccessible(true);
                Long l7 = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                l7.longValue();
                this.f6277a = l7;
            } catch (Exception unused) {
                this.f6277a = -1L;
            }
        }
        return this.f6277a.longValue() >= 40100;
    }
}
