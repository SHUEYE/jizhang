package b0;

import a8.e;
import android.net.ConnectivityManager;
import android.net.Network;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f228b;
    public final /* synthetic */ String c;
    public final /* synthetic */ HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f230f;

    public b(d dVar, ConnectivityManager connectivityManager, String str, String str2, HashMap map, String str3) {
        this.f230f = dVar;
        this.f227a = connectivityManager;
        this.f228b = str;
        this.c = str2;
        this.d = map;
        this.f229e = str3;
    }
    public final void onAvailable(Network network) {
        f1.b.c("mspl", "AlipayChinaMobileBridge checkNetworkAndRequest onAvailable");
        try {
            if (!this.f227a.getNetworkCapabilities(network).hasTransport(0)) {
                f1.b.c("mspl", "AlipayChinaMobileBridge sendNetworkByWifiBridge net error ");
                return;
            }
            d dVar = this.f230f;
            String str = this.f228b;
            String str2 = this.c;
            HashMap map = this.d;
            String str3 = this.f229e;
            e eVar = new e(2, this, this);
            dVar.getClass();
            f1.b.c("mspl", "AlipayChinaMobileBridge sendNetworkAsync");
            new Thread(new c(dVar, network, str, str2, map, str3, eVar)).start();
        } catch (Throwable th) {
            f1.b.d(th);
        }
    }
}
