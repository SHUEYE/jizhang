package com.ledger.jz.core.state;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements ba.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f9438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f9439b;

    public b(X509TrustManager x509TrustManager, Method method) {
        this.f9438a = x509TrustManager;
        this.f9439b = method;
    }
    public final X509Certificate a(X509Certificate cert) {
        kotlin.jvm.internal.k.e(cert, "cert");
        try {
            Object objInvoke = this.f9439b.invoke(this.f9438a, cert);
            if (objInvoke != null) {
                return ((TrustAnchor) objInvoke).getTrustedCert();
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
        } catch (IllegalAccessException e2) {
            throw new AssertionError("unable to get issues and signature", e2);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.k.a(this.f9438a, bVar.f9438a) && kotlin.jvm.internal.k.a(this.f9439b, bVar.f9439b);
    }

    public final int hashCode() {
        return this.f9439b.hashCode() + (this.f9438a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f9438a + ", findByIssuerAndSignatureMethod=" + this.f9439b + ')';
    }
}
