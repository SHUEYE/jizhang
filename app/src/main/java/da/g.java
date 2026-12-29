package da;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0.a f6183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6184b;
    public final e c;
    public boolean d;

    public g(e eVar, Looper looper) {
        super(looper);
        this.c = eVar;
        this.f6184b = 10;
        this.f6183a = new o0.a(15, false);
    }

    public final void a(p pVar, Object obj) {
        j jVarA = j.a(pVar, obj);
        synchronized (this) {
            try {
                this.f6183a.k(jVarA);
                if (!this.d) {
                    this.d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                j jVarV = this.f6183a.v();
                if (jVarV == null) {
                    synchronized (this) {
                        jVarV = this.f6183a.v();
                        if (jVarV == null) {
                            this.d = false;
                            return;
                        }
                    }
                }
                this.c.c(jVarV);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f6184b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.d = true;
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }
}
