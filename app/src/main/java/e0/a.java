package e0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6204b;
    public final LinkedBlockingQueue c;

    public a(int i10) {
        this.f6203a = i10;
        switch (i10) {
            case 1:
                this.f6204b = false;
                this.c = new LinkedBlockingQueue();
                break;
            default:
                this.f6204b = false;
                this.c = new LinkedBlockingQueue();
                break;
        }
    }

    private final void b(ComponentName componentName) {
    }

    private final void c(ComponentName componentName) {
    }

    public final IBinder a() {
        switch (this.f6203a) {
            case 0:
                if (this.f6204b) {
                    throw new IllegalStateException();
                }
                this.f6204b = true;
                try {
                    try {
                    return (IBinder) this.c.poll(5L, TimeUnit.SECONDS);
                } catch (Exception _e) {
                    throw new RuntimeException(_e);
                }
                } catch (Exception _e) {
                    throw new RuntimeException(_e);
                }
            default:
                if (this.f6204b) {
                    throw new IllegalStateException();
                }
                this.f6204b = true;
                try {
                    try {
                    return (IBinder) this.c.poll(5L, TimeUnit.SECONDS);
                } catch (Exception _e) {
                    throw new RuntimeException(_e);
                }
                } catch (Exception _e) {
                    throw new RuntimeException(_e);
                }
        }
    }
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.f6203a) {
            case 0:
                try {
                    this.c.put(iBinder);
                } catch (InterruptedException unused) {
                    return;
                }
                break;
            default:
                try {
                    this.c.put(iBinder);
                } catch (InterruptedException unused2) {
                    return;
                }
                break;
        }
    }
    public final void onServiceDisconnected(ComponentName componentName) {
        int i10 = this.f6203a;
    }
}
