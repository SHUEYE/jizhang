package com.cxincx.jz.core.state;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f9440e;
    public final ArrayList c;
    public final w8.d d;

    static {
        boolean z4 = false;
        if ("Dalvik".equals(System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT < 30) {
            z4 = true;
        }
        f9440e = z4;
    }

    public c() throws NoSuchMethodException {
        y9.n nVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName(kotlin.jvm.internal.k.i(".OpenSSLSocketImpl", "com.android.org.conscrypt"));
            Class.forName(kotlin.jvm.internal.k.i(".OpenSSLSocketFactoryImpl", "com.android.org.conscrypt"));
            Class.forName(kotlin.jvm.internal.k.i(".SSLParametersImpl", "com.android.org.conscrypt"));
            nVar = new y9.n(cls);
        } catch (Exception e2) {
            n.f9477a.getClass();
            n.i("unable to load android socket classes", 5, e2);
            nVar = null;
        }
        List arrayListJ = java.util.Arrays.asList(nVar, new y9.l(y9.f.f9498f), new y9.l(y9.j.f9503a), new y9.l(y9.h.f9502a));
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListJ) {
            if (obj != null && ((y9.m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method = cls2.getMethod("open", String.class);
            method2 = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new w8.d(method3, method, method2);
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
    public final ba.d c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress address, int i10) throws IOException {
        kotlin.jvm.internal.k.e(address, "address");
        try {
            socket.connect(address, i10);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
        }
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
    public final Object g() {
        w8.d dVar = this.d;
        dVar.getClass();
        Method method = dVar.f9306a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = dVar.f9307b;
                kotlin.jvm.internal.k.b(method2);
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }
    public final boolean h(String hostname) {
        kotlin.jvm.internal.k.e(hostname, "hostname");
        return Build.VERSION.SDK_INT >= 24 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname) : NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }
    public final void j(Object obj, String message) {
        kotlin.jvm.internal.k.e(message, "message");
        w8.d dVar = this.d;
        dVar.getClass();
        if (obj != null) {
            try {
                Method method = dVar.c;
                kotlin.jvm.internal.k.b(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        n.i(message, 5, null);
    }
}
