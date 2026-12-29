package y9;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f9504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f9505b;

    public l(k kVar) {
        this.f9504a = kVar;
    }
    public final boolean a(SSLSocket sSLSocket) {
        return this.f9504a.a(sSLSocket);
    }
    public final boolean b() {
        return true;
    }
    public final String c(SSLSocket sSLSocket) {
        m mVarE = e(sSLSocket);
        if (mVarE == null) {
            return null;
        }
        return mVarE.c(sSLSocket);
    }
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.k.e(protocols, "protocols");
        m mVarE = e(sSLSocket);
        if (mVarE == null) {
            return;
        }
        mVarE.d(sSLSocket, str, protocols);
    }

    public final synchronized m e(SSLSocket sSLSocket) {
        try {
            if (this.f9505b == null && this.f9504a.a(sSLSocket)) {
                this.f9505b = this.f9504a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9505b;
    }
}
