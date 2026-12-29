package y9;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public class f implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f9498f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f9499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f9500b;
    public final Method c;
    public final Method d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f9501e;

    public f(Class cls) {
        this.f9499a = cls;
        try {
            Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
            kotlin.jvm.internal.k.d(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
            this.f9500b = declaredMethod;
            this.c = cls.getMethod("setHostname", String.class);
            this.d = cls.getMethod("getAlpnSelectedProtocol", null);
            this.f9501e = cls.getMethod("setAlpnProtocols", byte[].class);
        } catch (NoSuchMethodException _e) {
            throw new RuntimeException(_e);
        }
    }
    public final boolean a(SSLSocket sSLSocket) {
        return this.f9499a.isInstance(sSLSocket);
    }
    public final boolean b() {
        boolean z4 = com.cxincx.jz.core.state.c.f9440e;
        return com.cxincx.jz.core.state.c.f9440e;
    }
    public final String c(SSLSocket sSLSocket) {
        if (this.f9499a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, kotlin.text.c.f7288a);
                }
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e5) {
                Throwable cause = e5.getCause();
                if (!(cause instanceof NullPointerException) || !kotlin.jvm.internal.k.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e5);
                }
            }
        }
        return null;
    }
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.k.e(protocols, "protocols");
        if (this.f9499a.isInstance(sSLSocket)) {
            try {
                this.f9500b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.c.invoke(sSLSocket, str);
                }
                Method method = this.f9501e;
                com.cxincx.jz.core.state.n nVar = com.cxincx.jz.core.state.n.f9477a;
                method.invoke(sSLSocket, new byte[0]);
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e5) {
                throw new AssertionError(e5);
            }
        }
    }
}
