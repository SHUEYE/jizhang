package da;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i f6185b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6186a;

    public i() {
        this.f6186a = new Object();
        new Handler(Looper.getMainLooper());
    }

    public i(Object obj) {
        this.f6186a = obj;
    }

    public void a() {
        synchronized (this.f6186a) {
        }
    }
}
