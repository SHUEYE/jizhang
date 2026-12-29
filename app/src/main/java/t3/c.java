package t3;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9028a;

    public c(Context context) {
        this.f9028a = context;
    }

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public abstract String e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && d() == ((c) obj).d();
    }

    public void f() {
    }

    public abstract void g();

    public final void h(Intent intent) {
        this.f9028a.startActivity(intent);
    }
}
