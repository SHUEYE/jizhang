package da;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f6199b = new ConcurrentHashMap();
    public static final n[] c = new n[4];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f6200a;

    public static ArrayList b(n nVar) {
        ArrayList arrayList = new ArrayList(nVar.f6195a);
        nVar.f6195a.clear();
        nVar.f6196b.clear();
        nVar.c.clear();
        nVar.d.setLength(0);
        nVar.f6197e = null;
        nVar.f6198f = false;
        synchronized (c) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    n[] nVarArr = c;
                    if (nVarArr[i10] == null) {
                        nVarArr[i10] = nVar;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    public static n c() {
        synchronized (c) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    n[] nVarArr = c;
                    n nVar = nVarArr[i10];
                    if (nVar != null) {
                        nVarArr[i10] = null;
                        return nVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new n();
        }
    }

    public final List a(Class cls) {
        fa.a aVar;
        Method[] methods;
        k kVar;
        int length;
        m[] mVarArr;
        List list = (List) f6199b.get(cls);
        if (list != null) {
            return list;
        }
        n nVarC = c();
        nVarC.f6197e = cls;
        nVarC.f6198f = false;
        while (nVarC.f6197e != null) {
            ArrayList arrayList = this.f6200a;
            aVar = null;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        aVar = null;
                        break;
                    }
                    fa.b bVar = (fa.b) it.next();
                    Class cls2 = nVarC.f6197e;
                    ((y2.a) bVar).getClass();
                    aVar = (fa.a) y2.a.f9489a.get(cls2);
                    if (aVar == null) {
                        aVar = null;
                    }
                } while (aVar == null);
            }
            if (aVar != null) {
                synchronized (aVar) {
                    length = aVar.f6283b.length;
                    mVarArr = new m[length];
                    for (int i10 = 0; i10 < length; i10++) {
                        c4.b bVar2 = aVar.f6283b[i10];
                        mVarArr[i10] = aVar.a((String) bVar2.f333b, (Class) bVar2.d, (ThreadMode) bVar2.c);
                    }
                }
                for (int i11 = 0; i11 < length; i11++) {
                    m mVar = mVarArr[i11];
                    if (nVarC.a(mVar.f6191a, mVar.c)) {
                        nVarC.f6195a.add(mVar);
                    }
                }
            } else {
                try {
                    try {
                        methods = nVarC.f6197e.getDeclaredMethods();
                    } catch (LinkageError e2) {
                        throw new EventBusException(androidx.appcompat.app.f.m("Could not inspect methods of ".concat(nVarC.f6197e.getName()), ". Please make this class visible to EventBus annotation processor to avoid reflection."), e2);
                    }
                } catch (Throwable unused) {
                    methods = nVarC.f6197e.getMethods();
                    nVarC.f6198f = true;
                }
                for (Method method : methods) {
                    int modifiers = method.getModifiers();
                    if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == 1 && (kVar = (k) method.getAnnotation(k.class)) != null) {
                            Class<?> cls3 = parameterTypes[0];
                            if (nVarC.a(method, cls3)) {
                                nVarC.f6195a.add(new m(method, cls3, kVar.threadMode(), kVar.priority(), kVar.sticky()));
                            }
                        }
                    }
                }
            }
            if (nVarC.f6198f) {
                nVarC.f6197e = null;
            } else {
                Class superclass = nVarC.f6197e.getSuperclass();
                nVarC.f6197e = superclass;
                String name = superclass.getName();
                if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                    nVarC.f6197e = null;
                }
            }
        }
        ArrayList arrayListB = b(nVarC);
        if (!arrayListB.isEmpty()) {
            f6199b.put(cls, arrayListB);
            return arrayListB;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
