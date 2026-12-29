package x1;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9412e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActivityManager f9414b;
    public final l5.a c;
    public float d;

    static {
        f9412e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
    }

    public d(Context context) {
        this.d = f9412e;
        this.f9413a = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f9414b = activityManager;
        this.c = new l5.a(21, context.getResources().getDisplayMetrics());
        if (Build.VERSION.SDK_INT < 26 || !activityManager.isLowRamDevice()) {
            return;
        }
        this.d = 0.0f;
    }
}
