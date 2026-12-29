package a2;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f15b;

    public d(Context context, int i10) {
        this.f14a = i10;
        switch (i10) {
            case 1:
                this.f15b = context.getApplicationContext();
                break;
            case 2:
                this.f15b = context;
                break;
            default:
                this.f15b = context.getApplicationContext();
                break;
        }
    }
    public final boolean b(Object obj) {
        switch (this.f14a) {
            case 0:
                Uri uri = (Uri) obj;
                return t0.d.n(uri) && !uri.getPathSegments().contains("video");
            case 1:
                Uri uri2 = (Uri) obj;
                return t0.d.n(uri2) && uri2.getPathSegments().contains("video");
            default:
                return t0.d.n((Uri) obj);
        }
    }
}
