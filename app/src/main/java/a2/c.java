package a2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.ConnectivityManager;
import java.io.InputStream;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements m2.g {
    public static c c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f13b;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [a2.c.a():a2.c] */
    public /* synthetic */ c(int i10) {
        this.f12a = i10;
    }

    public /* synthetic */ c(Context context, int i10) {
        this.f12a = i10;
        this.f13b = context;
    }

    public static c a() {
        if (c == null) {
            c = new c(4);
        }
        return c;
    }

    public String b() {
        return "";
    }
    public Object get() {
        return (ConnectivityManager) this.f13b.getSystemService("connectivity");
    }
}
