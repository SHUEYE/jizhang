package y9;

import javax.net.ssl.SSLSocket;
import kotlin.text.s;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements k {
    public final boolean a(SSLSocket sSLSocket) {
        return s.A(sSLSocket.getClass().getName(), kotlin.jvm.internal.k.i(".", "com.google.android.gms.org.conscrypt"), false);
    }
    public final m b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError(kotlin.jvm.internal.k.i(cls, "No OpenSSLSocketImpl superclass of socket of type "));
            }
        }
        return new f(superclass);
    }
}
