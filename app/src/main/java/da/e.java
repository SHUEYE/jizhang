package da;

import android.os.Looper;
import com.cxincx.jz.entity.h0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile e f6164r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final f f6165s = new f();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final HashMap f6166t = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6168b;
    public final ConcurrentHashMap c;
    public final b d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f6169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f6170f;
    public final a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a8.e f6171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f6172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ExecutorService f6173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f6174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f6175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f6176m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f6177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6179p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final h f6180q;

    public e(f fVar) {
        fVar.getClass();
        this.f6180q = new h0(18);
        this.f6167a = new HashMap();
        this.f6168b = new HashMap();
        this.c = new ConcurrentHashMap();
        this.f6169e = new h0(18);
        this.f6170f = new g(this, Looper.getMainLooper());
        this.g = new a(this);
        this.f6171h = new a8.e(this);
        ArrayList arrayList = fVar.f6182b;
        this.f6179p = arrayList != null ? arrayList.size() : 0;
        ArrayList arrayList2 = fVar.f6182b;
        o oVar = new o();
        oVar.f6200a = arrayList2;
        this.f6172i = oVar;
        this.f6174k = true;
        this.f6175l = true;
        this.f6176m = true;
        this.f6177n = true;
        this.f6178o = true;
        this.f6173j = fVar.f6181a;
    }

    public static void a(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                a(arrayList, cls.getInterfaces());
            }
        }
    }

    public static e b() {
        e eVar;
        e eVar2 = f6164r;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (e.class) {
            try {
                eVar = f6164r;
                if (eVar == null) {
                    eVar = new e(f6165s);
                    f6164r = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public final void c(j jVar) {
        Object obj = jVar.f6187a;
        p pVar = jVar.f6188b;
        jVar.f6187a = null;
        jVar.f6188b = null;
        jVar.c = null;
        ArrayList arrayList = j.d;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(jVar);
            }
        }
        if (pVar.c) {
            d(pVar, obj);
        }
    }

    public final void d(p pVar, Object obj) {
        try {
            pVar.f6202b.f6191a.invoke(pVar.f6201a, obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unexpected exception", e2);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            boolean z4 = obj instanceof l;
            boolean z7 = this.f6174k;
            h hVar = this.f6180q;
            if (!z4) {
                if (z7) {
                    hVar.o(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f6201a.getClass(), cause);
                }
                if (this.f6176m) {
                    e(new l(cause, obj, pVar.f6201a));
                    return;
                }
                return;
            }
            if (z7) {
                Level level = Level.SEVERE;
                hVar.o(level, "SubscriberExceptionEvent subscriber " + pVar.f6201a.getClass() + " threw an exception", cause);
                l lVar = (l) obj;
                hVar.o(level, "Initial event " + lVar.f6190b + " caused exception in " + lVar.c, lVar.f6189a);
            }
        }
    }

    public final void e(Object obj) {
        d dVar = (d) this.d.get();
        ArrayList arrayList = dVar.f6162a;
        arrayList.add(obj);
        if (dVar.f6163b) {
            return;
        }
        dVar.c = Looper.getMainLooper() == Looper.myLooper();
        dVar.f6163b = true;
        while (!arrayList.isEmpty()) {
            try {
                f(arrayList.remove(0), dVar);
            } catch (Throwable th) {
                dVar.f6163b = false;
                dVar.c = false;
                throw th;
            }
        }
        dVar.f6163b = false;
        dVar.c = false;
    }

    public final void f(Object obj, d dVar) {
        boolean zG;
        List list;
        Class<?> cls = obj.getClass();
        if (this.f6178o) {
            HashMap map = f6166t;
            synchronized (map) {
                try {
                    List list2 = (List) map.get(cls);
                    list = list2;
                    if (list2 == null) {
                        ArrayList arrayList = new ArrayList();
                        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                            arrayList.add(superclass);
                            a(arrayList, superclass.getInterfaces());
                        }
                        f6166t.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = list.size();
            zG = false;
            for (int i10 = 0; i10 < size; i10++) {
                zG |= g(obj, dVar, (Class) list.get(i10));
            }
        } else {
            zG = g(obj, dVar, cls);
        }
        if (zG) {
            return;
        }
        if (this.f6175l) {
            this.f6180q.b(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f6177n || cls == i.class || cls == l.class) {
            return;
        }
        e(new i(obj));
    }

    public final boolean g(Object obj, d dVar, Class cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f6167a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (p pVar : copyOnWriteArrayList) {
            dVar.d = obj;
            h(pVar, obj, dVar.c);
        }
        return true;
    }

    public final void h(p pVar, Object obj, boolean z4) {
        int i10 = pVar.f6202b.f6192b.ordinal() + 1;
        if (i10 == 1) {
            d(pVar, obj);
            return;
        }
        g gVar = this.f6170f;
        if (i10 == 2) {
            if (z4) {
                d(pVar, obj);
                return;
            } else {
                gVar.a(pVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            if (gVar != null) {
                gVar.a(pVar, obj);
                return;
            } else {
                d(pVar, obj);
                return;
            }
        }
        if (i10 != 4) {
            if (i10 != 5) {
                throw new IllegalStateException("Unknown thread mode: " + pVar.f6202b.f6192b);
            }
            a8.e eVar = this.f6171h;
            eVar.getClass();
            ((o0.a) eVar.f52b).k(j.a(pVar, obj));
            ((e) eVar.c).f6173j.execute(eVar);
            return;
        }
        if (!z4) {
            d(pVar, obj);
            return;
        }
        a aVar = this.g;
        aVar.getClass();
        j jVarA = j.a(pVar, obj);
        synchronized (aVar) {
            try {
                aVar.f6158a.k(jVarA);
                if (!aVar.c) {
                    aVar.c = true;
                    aVar.f6159b.f6173j.execute(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Object obj) {
        List listA = this.f6172i.a(obj.getClass());
        synchronized (this) {
            try {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    j(obj, (m) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Object obj, m mVar) {
        Object value;
        Class cls = mVar.c;
        p pVar = new p(obj, mVar);
        HashMap map = this.f6167a;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) map.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            map.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 != size) {
                if (mVar.d <= ((p) copyOnWriteArrayList.get(i10)).f6202b.d) {
                }
            }
            copyOnWriteArrayList.add(i10, pVar);
            break;
        }
        HashMap map2 = this.f6168b;
        List arrayList = (List) map2.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map2.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (mVar.f6193e) {
            ConcurrentHashMap concurrentHashMap = this.c;
            h0 h0Var = this.f6169e;
            if (!this.f6178o) {
                Object obj2 = concurrentHashMap.get(cls);
                if (obj2 != null) {
                    h(pVar, obj2, Looper.getMainLooper() == Looper.myLooper());
                    return;
                }
                return;
            }
            for (Map.Entry entry : ((java.util.Map<?, ?>) concurrentHashMap).entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey()) && (value = entry.getValue()) != null) {
                    h(pVar, value, Looper.getMainLooper() == Looper.myLooper());
                }
            }
        }
    }

    public final synchronized void k(Object obj) {
        try {
            List list = (List) this.f6168b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    List list2 = (List) this.f6167a.get((Class) it.next());
                    if (list2 != null) {
                        int size = list2.size();
                        int i10 = 0;
                        while (i10 < size) {
                            p pVar = (p) list2.get(i10);
                            if (pVar.f6201a == obj) {
                                pVar.c = false;
                                list2.remove(i10);
                                i10--;
                                size--;
                            }
                            i10++;
                        }
                    }
                }
                this.f6168b.remove(obj);
            } else {
                this.f6180q.b(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String toString() {
        return "EventBus[indexCount=" + this.f6179p + ", eventInheritance=" + this.f6178o + "]";
    }
}
