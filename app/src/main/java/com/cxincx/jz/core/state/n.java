package com.cxincx.jz.core.state;

import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile n f9477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f9478b;

    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[PHI: r4
  0x0074: PHI (r4v3 com.cxincx.jz.core.state.n) = (r4v2 com.cxincx.jz.core.state.n), (r4v4 com.cxincx.jz.core.state.n) binds: [B:64:0x0161, B:25:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[PHI: r3
  0x0096: PHI (r3v26 com.cxincx.jz.core.state.n) = (r3v15 com.cxincx.jz.core.state.n), (r3v20 com.cxincx.jz.core.state.n), (r3v24 com.cxincx.jz.core.state.n), (r3v29 com.cxincx.jz.core.state.n) binds: [B:55:0x00e4, B:49:0x00d6, B:41:0x00b6, B:33:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        n kVar;
        String jvmVersion;
        n nVar = new n();
        n jVar = null;
        try {
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            for (Map.Entry entry : ((java.util.Map<?, ?>) y9.c.f9496b).entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (y9.c.f9495a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(y9.d.f9497a);
                }
            }
            nVar = a.d ? new a() : null;
            if (nVar == null) {
                jVar = c.f9440e ? new c() : null;
                kotlin.jvm.internal.k.b(jVar);
                nVar = jVar;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            kVar = h.d ? new h() : null;
            if (kVar != null) {
                nVar = kVar;
            } else if (!"BC".equals(Security.getProviders()[0].getName())) {
                if (e.d) {
                    kVar = new e();
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    nVar = kVar;
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (m.d) {
                        kVar = new m();
                    } else {
                        kVar = null;
                    }
                    if (kVar != null) {
                        nVar = kVar;
                    } else {
                        if (k.c) {
                            kVar = new k();
                        } else {
                            kVar = null;
                        }
                        if (kVar != null) {
                            nVar = kVar;
                        } else {
                            jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                            kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls2 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                                Class<?> clientProviderClass = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                                Class<?> serverProviderClass = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                                Method getMethod = cls.getMethod("get", SSLSocket.class);
                                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                                kotlin.jvm.internal.k.d(putMethod, "putMethod");
                                kotlin.jvm.internal.k.d(getMethod, "getMethod");
                                kotlin.jvm.internal.k.d(removeMethod, "removeMethod");
                                kotlin.jvm.internal.k.d(clientProviderClass, "clientProviderClass");
                                kotlin.jvm.internal.k.d(serverProviderClass, "serverProviderClass");
                                jVar = new j(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
                            }
                            if (jVar != null) {
                                nVar = jVar;
                            } else {
                                nVar = new n();
                            }
                        }
                    }
                } else {
                    if (k.c) {
                        kVar = new k();
                    } else {
                        kVar = null;
                    }
                    if (kVar != null) {
                        nVar = kVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                        kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls4 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> clientProviderClass2 = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> serverProviderClass2 = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Method putMethod2 = cls3.getMethod("put", SSLSocket.class, cls4);
                            Method getMethod2 = cls3.getMethod("get", SSLSocket.class);
                            Method removeMethod2 = cls3.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.k.d(putMethod2, "putMethod");
                            kotlin.jvm.internal.k.d(getMethod2, "getMethod");
                            kotlin.jvm.internal.k.d(removeMethod2, "removeMethod");
                            kotlin.jvm.internal.k.d(clientProviderClass2, "clientProviderClass");
                            kotlin.jvm.internal.k.d(serverProviderClass2, "serverProviderClass");
                            jVar = new j(putMethod2, getMethod2, removeMethod2, clientProviderClass2, serverProviderClass2);
                        }
                        if (jVar != null) {
                            nVar = jVar;
                        } else {
                            nVar = new n();
                        }
                    }
                }
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (k.c) {
                    kVar = new k();
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    nVar = kVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                    kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls6 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Class<?> clientProviderClass3 = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Class<?> serverProviderClass3 = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Method putMethod3 = cls5.getMethod("put", SSLSocket.class, cls6);
                        Method getMethod3 = cls5.getMethod("get", SSLSocket.class);
                        Method removeMethod3 = cls5.getMethod("remove", SSLSocket.class);
                        kotlin.jvm.internal.k.d(putMethod3, "putMethod");
                        kotlin.jvm.internal.k.d(getMethod3, "getMethod");
                        kotlin.jvm.internal.k.d(removeMethod3, "removeMethod");
                        kotlin.jvm.internal.k.d(clientProviderClass3, "clientProviderClass");
                        kotlin.jvm.internal.k.d(serverProviderClass3, "serverProviderClass");
                        jVar = new j(putMethod3, getMethod3, removeMethod3, clientProviderClass3, serverProviderClass3);
                    }
                    if (jVar != null) {
                        nVar = jVar;
                    } else {
                        nVar = new n();
                    }
                }
            } else {
                if (m.d) {
                    kVar = new m();
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    nVar = kVar;
                } else {
                    if (k.c) {
                        kVar = new k();
                    } else {
                        kVar = null;
                    }
                    if (kVar != null) {
                        nVar = kVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                        kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls8 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> clientProviderClass4 = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> serverProviderClass4 = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Method putMethod4 = cls7.getMethod("put", SSLSocket.class, cls8);
                            Method getMethod4 = cls7.getMethod("get", SSLSocket.class);
                            Method removeMethod4 = cls7.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.k.d(putMethod4, "putMethod");
                            kotlin.jvm.internal.k.d(getMethod4, "getMethod");
                            kotlin.jvm.internal.k.d(removeMethod4, "removeMethod");
                            kotlin.jvm.internal.k.d(clientProviderClass4, "clientProviderClass");
                            kotlin.jvm.internal.k.d(serverProviderClass4, "serverProviderClass");
                            jVar = new j(putMethod4, getMethod4, removeMethod4, clientProviderClass4, serverProviderClass4);
                        }
                        if (jVar != null) {
                            nVar = jVar;
                        } else {
                            nVar = new n();
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (e.d) {
                kVar = new e();
            } else {
                kVar = null;
            }
            if (kVar != null) {
                nVar = kVar;
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (k.c) {
                    kVar = new k();
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    nVar = kVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                    kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls10 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Class<?> clientProviderClass5 = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Class<?> serverProviderClass5 = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Method putMethod5 = cls9.getMethod("put", SSLSocket.class, cls10);
                        Method getMethod5 = cls9.getMethod("get", SSLSocket.class);
                        Method removeMethod5 = cls9.getMethod("remove", SSLSocket.class);
                        kotlin.jvm.internal.k.d(putMethod5, "putMethod");
                        kotlin.jvm.internal.k.d(getMethod5, "getMethod");
                        kotlin.jvm.internal.k.d(removeMethod5, "removeMethod");
                        kotlin.jvm.internal.k.d(clientProviderClass5, "clientProviderClass");
                        kotlin.jvm.internal.k.d(serverProviderClass5, "serverProviderClass");
                        jVar = new j(putMethod5, getMethod5, removeMethod5, clientProviderClass5, serverProviderClass5);
                    }
                    if (jVar != null) {
                        nVar = jVar;
                    } else {
                        nVar = new n();
                    }
                }
            } else {
                if (m.d) {
                    kVar = new m();
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    nVar = kVar;
                } else {
                    if (k.c) {
                        kVar = new k();
                    } else {
                        kVar = null;
                    }
                    if (kVar != null) {
                        nVar = kVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                        kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls12 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> clientProviderClass6 = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> serverProviderClass6 = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Method putMethod6 = cls11.getMethod("put", SSLSocket.class, cls12);
                            Method getMethod6 = cls11.getMethod("get", SSLSocket.class);
                            Method removeMethod6 = cls11.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.k.d(putMethod6, "putMethod");
                            kotlin.jvm.internal.k.d(getMethod6, "getMethod");
                            kotlin.jvm.internal.k.d(removeMethod6, "removeMethod");
                            kotlin.jvm.internal.k.d(clientProviderClass6, "clientProviderClass");
                            kotlin.jvm.internal.k.d(serverProviderClass6, "serverProviderClass");
                            jVar = new j(putMethod6, getMethod6, removeMethod6, clientProviderClass6, serverProviderClass6);
                        }
                        if (jVar != null) {
                            nVar = jVar;
                        } else {
                            nVar = new n();
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (k.c) {
                kVar = new k();
            } else {
                kVar = null;
            }
            if (kVar != null) {
                nVar = kVar;
            } else {
                jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                try {
                    kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        try {
                            Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls14 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> clientProviderClass7 = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Class<?> serverProviderClass7 = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                            Method putMethod7 = cls13.getMethod("put", SSLSocket.class, cls14);
                            Method getMethod7 = cls13.getMethod("get", SSLSocket.class);
                            Method removeMethod7 = cls13.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.k.d(putMethod7, "putMethod");
                            kotlin.jvm.internal.k.d(getMethod7, "getMethod");
                            kotlin.jvm.internal.k.d(removeMethod7, "removeMethod");
                            kotlin.jvm.internal.k.d(clientProviderClass7, "clientProviderClass");
                            kotlin.jvm.internal.k.d(serverProviderClass7, "serverProviderClass");
                            jVar = new j(putMethod7, getMethod7, removeMethod7, clientProviderClass7, serverProviderClass7);
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (jVar != null) {
                    nVar = jVar;
                } else {
                    nVar = new n();
                }
            }
        } else {
            if (m.d) {
                kVar = new m();
            } else {
                kVar = null;
            }
            if (kVar != null) {
                nVar = kVar;
            } else {
                if (k.c) {
                    kVar = new k();
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    nVar = kVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", EnvironmentCompat.MEDIA_UNKNOWN);
                    kotlin.jvm.internal.k.d(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls16 = Class.forName(kotlin.jvm.internal.k.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Class<?> clientProviderClass8 = Class.forName(kotlin.jvm.internal.k.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Class<?> serverProviderClass8 = Class.forName(kotlin.jvm.internal.k.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        Method putMethod8 = cls15.getMethod("put", SSLSocket.class, cls16);
                        Method getMethod8 = cls15.getMethod("get", SSLSocket.class);
                        Method removeMethod8 = cls15.getMethod("remove", SSLSocket.class);
                        kotlin.jvm.internal.k.d(putMethod8, "putMethod");
                        kotlin.jvm.internal.k.d(getMethod8, "getMethod");
                        kotlin.jvm.internal.k.d(removeMethod8, "removeMethod");
                        kotlin.jvm.internal.k.d(clientProviderClass8, "clientProviderClass");
                        kotlin.jvm.internal.k.d(serverProviderClass8, "serverProviderClass");
                        jVar = new j(putMethod8, getMethod8, removeMethod8, clientProviderClass8, serverProviderClass8);
                    }
                    if (jVar != null) {
                        nVar = jVar;
                    } else {
                        nVar = new n();
                    }
                }
            }
        }
        } catch (Exception _e) {
        }
        f9477a = nVar;
        f9478b = Logger.getLogger(n.class.getName());
    }

    public static void i(String message, int i10, Throwable th) {
        kotlin.jvm.internal.k.e(message, "message");
        f9478b.log(i10 == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public o1.h b(X509TrustManager x509TrustManager) {
        return new ba.a(c(x509TrustManager));
    }

    public ba.d c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        kotlin.jvm.internal.k.d(acceptedIssuers, "trustManager.acceptedIssuers");
        return new ba.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.k.e(protocols, "protocols");
    }

    public void e(Socket socket, InetSocketAddress address, int i10) throws IOException {
        kotlin.jvm.internal.k.e(address, "address");
        socket.connect(address, i10);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (f9478b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String hostname) {
        kotlin.jvm.internal.k.e(hostname, "hostname");
        return true;
    }

    public void j(Object obj, String message) {
        kotlin.jvm.internal.k.e(message, "message");
        if (obj == null) {
            message = kotlin.jvm.internal.k.i(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);", message);
        }
        i(message, 5, (Throwable) obj);
    }

    public SSLContext k() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        kotlin.jvm.internal.k.d(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory l(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextK = k();
            sSLContextK.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextK.getSocketFactory();
            kotlin.jvm.internal.k.d(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e2) {
            throw new AssertionError(kotlin.jvm.internal.k.i(e2, "No System TLS: "), e2);
        }
    }

    public X509TrustManager m() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
