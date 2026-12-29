package a0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1a;

    public b(d dVar) {
        this.f1a = dVar;
    }
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f1a.f3a = iBinder;
        synchronized (this.f1a.d) {
            this.f1a.d.notify();
        }
    }
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f1a.f3a = null;
    }
}
