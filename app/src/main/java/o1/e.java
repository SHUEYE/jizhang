package o1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements ServiceConnection {
    public final /* synthetic */ g f7881a;

    public e(g gVar) {
        this.f7881a = gVar;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f7881a.f7883b = null;
    }
}
