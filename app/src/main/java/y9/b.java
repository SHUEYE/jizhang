package y9;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends o1.h {
    public final X509TrustManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X509TrustManagerExtensions f9494e;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.d = x509TrustManager;
        this.f9494e = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).d == this.d;
    }
    public final List f(String hostname, List chain) {
        kotlin.jvm.internal.k.e(chain, "chain");
        kotlin.jvm.internal.k.e(hostname, "hostname");
        Object[] array = chain.toArray(new X509Certificate[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        try {
            List<X509Certificate> listCheckServerTrusted = this.f9494e.checkServerTrusted((X509Certificate[]) array, "RSA", hostname);
            kotlin.jvm.internal.k.d(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.d);
    }
}
