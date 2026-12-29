package a8;

import android.os.Handler;
import com.alicloud.databox.opensdk.io.h;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f44a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f45b;
    public Object c;

    public a() {
    }

    public a(com.alicloud.databox.opensdk.e client) {
        k.e(client, "client");
        this.f44a = client;
        this.f45b = client.f511b;
        this.c = new ConcurrentHashMap();
    }

    public static ThreadPoolExecutor a(int i10, String str) {
        return new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new h(str));
    }

    public void b(com.alicloud.databox.opensdk.io.d task, Exception e2) {
        k.e(task, "task");
        k.e(e2, "e");
        ((Handler) this.f45b).post(new Runnable() {
            @Override
            public void run() {
            }
        });
    }
}
