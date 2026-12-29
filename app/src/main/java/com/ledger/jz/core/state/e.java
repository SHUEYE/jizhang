package com.ledger.jz.core.state;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends n {
    public static final boolean d;
    public final Provider c = null;

    static {
        boolean z4 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, d.class.getClassLoader());
            z4 = true;
        } catch (ClassNotFoundException unused) {
        }
        d = z4;
    }
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.k.e(protocols, "protocols");
    }
    public final String f(SSLSocket sSLSocket) {
        return null;
    }
    public final SSLContext k() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.c);
        kotlin.jvm.internal.k.d(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }
    public final X509TrustManager m() throws NoSuchAlgorithmException, KeyStoreException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            kotlin.jvm.internal.k.b(trustManagers);
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    if (trustManager != null) {
                        return (X509TrustManager) trustManager;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                }
            }
            String string = Arrays.toString(trustManagers);
            kotlin.jvm.internal.k.d(string, "toString(this)");
            throw new IllegalStateException(kotlin.jvm.internal.k.i(string, "Unexpected default trust managers: ").toString());
        } catch (NoSuchProviderException e) {
            throw new KeyStoreException(e);
        }
    }
}
