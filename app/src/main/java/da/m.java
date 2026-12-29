package da;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f6191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadMode f6192b;
    public final Class c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f6194f;

    public m(Method method, Class cls, ThreadMode threadMode, int i10, boolean z4) {
        this.f6191a = method;
        this.f6192b = threadMode;
        this.c = cls;
        this.d = i10;
        this.f6193e = z4;
    }

    public final synchronized void a() {
        if (this.f6194f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f6191a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f6191a.getName());
            sb.append('(');
            sb.append(this.c.getName());
            this.f6194f = sb.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        a();
        m mVar = (m) obj;
        mVar.a();
        return this.f6194f.equals(mVar.f6194f);
    }

    public final int hashCode() {
        return this.f6191a.hashCode();
    }
}
