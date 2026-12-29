package s9;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f8990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8991b;

    public /* synthetic */ a(String str, boolean z4) {
        this.f8990a = str;
        this.f8991b = z4;
    }
    public final Thread newThread(Runnable runnable) {
        String name = this.f8990a;
        k.e(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(this.f8991b);
        return thread;
    }
}
