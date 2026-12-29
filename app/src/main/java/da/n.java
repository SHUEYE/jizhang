package da;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6195a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6196b = new HashMap();
    public final HashMap c = new HashMap();
    public final StringBuilder d = new StringBuilder(128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Class f6197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6198f;

    public final boolean a(Method method, Class cls) {
        HashMap map = this.f6196b;
        Object objPut = map.put(cls, method);
        if (objPut == null) {
            return true;
        }
        if (objPut instanceof Method) {
            if (!b((Method) objPut, cls)) {
                throw new IllegalStateException();
            }
            map.put(cls, this);
        }
        return b(method, cls);
    }

    public final boolean b(Method method, Class cls) {
        StringBuilder sb = this.d;
        sb.setLength(0);
        sb.append(method.getName());
        sb.append('>');
        sb.append(cls.getName());
        String string = sb.toString();
        Class<?> declaringClass = method.getDeclaringClass();
        HashMap map = this.c;
        Class cls2 = (Class) map.put(string, declaringClass);
        if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
            return true;
        }
        map.put(string, cls2);
        return false;
    }
}
