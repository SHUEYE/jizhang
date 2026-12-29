package i1;

import android.database.ContentObserver;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f6469b;

    public b() {
        super(null);
    }

    public b(android.os.Handler handler) {
        super(handler);
    }

    public final void onChange(boolean z4) {
        if (this.f6469b != null) {
            a.o(this.f6468a);
        }
    }
}
