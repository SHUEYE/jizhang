package com.cxincx.jz.core.state;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends n {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = "Dalvik".equals(System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List arrayListJ = java.util.Arrays.asList((!"Dalvik".equals(System.getProperty("java.vm.name")) || Build.VERSION.SDK_INT < 29) ? null : new y9.a(), new y9.l(y9.f.f9498f), new y9.l(y9.j.f9503a), new y9.l(y9.h.f9502a));
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListJ) {
            if (obj != null && ((y9.m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }
    public final o1.h b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        y9.b bVar = x509TrustManagerExtensions != null ? new y9.b(x509TrustManager, x509TrustManagerExtensions) : null;
        return bVar == null ? new ba.a(c(x509TrustManager)) : bVar;
    }
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Object next;
        kotlin.jvm.internal.k.e(protocols, "protocols");
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((y9.m) next).a(sSLSocket));
        y9.m mVar = (y9.m) next;
        if (mVar == null) {
            return;
        }
        mVar.d(sSLSocket, str, protocols);
    }
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((y9.m) next).a(sSLSocket));
        y9.m mVar = (y9.m) next;
        if (mVar == null) {
            return null;
        }
        return mVar.c(sSLSocket);
    }
    public final boolean h(String hostname) {
        kotlin.jvm.internal.k.e(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
