package i4;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements X509TrustManager {
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
    }
    public final X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
