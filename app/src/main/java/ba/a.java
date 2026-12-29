package ba;

import androidx.appcompat.app.f;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.k;
import o1.h;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends h {
    public final d d;

    public a(d trustRootIndex) {
        k.e(trustRootIndex, "trustRootIndex");
        this.d = trustRootIndex;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a) && k.a(((a) obj).d, this.d);
    }
    public final List f(String hostname, List chain) {
        k.e(chain, "chain");
        k.e(hostname, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        k.d(objRemoveFirst, "queue.removeFirst()");
        arrayList.add(objRemoveFirst);
        int i10 = 0;
        boolean z4 = false;
        while (i10 < 9) {
            i10++;
            X509Certificate x509Certificate = (X509Certificate) f.d(arrayList, 1);
            X509Certificate x509CertificateA = this.d.a(x509Certificate);
            if (x509CertificateA != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(x509CertificateA)) {
                    arrayList.add(x509CertificateA);
                }
                if (k.a(x509CertificateA.getIssuerDN(), x509CertificateA.getSubjectDN())) {
                    try {
                        x509CertificateA.verify(x509CertificateA.getPublicKey());
                        return arrayList;
                    } catch (GeneralSecurityException unused) {
                    }
                }
                z4 = true;
            } else {
                Iterator it = arrayDeque.iterator();
                k.d(it, "queue.iterator()");
                while (true) {
                    if (!it.hasNext()) {
                        if (!z4) {
                            throw new RuntimeException(new SSLPeerUnverifiedException(k.i(x509Certificate, "Failed to find a trusted cert that signed ")));
                        }
                        return arrayList;
                    }
                    Object next = it.next();
                    if (next == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (k.a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate2.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate2);
                            break;
                        } catch (GeneralSecurityException unused2) {
                            continue;
                        }
                    }
                }
            }
        }
        throw new RuntimeException(new SSLPeerUnverifiedException(k.i(arrayList, "Certificate chain too long: ")));
    }

    public final int hashCode() {
        return this.d.hashCode();
    }
}
