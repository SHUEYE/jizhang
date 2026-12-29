package y9;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArraySet f9495a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f9496b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = okhttp3.OkHttpClient.class.getPackage();
        String name = r2 == null ? null : r2.getName();
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(okhttp3.OkHttpClient.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put("okhttp3.internal.http2.Http2", "okhttp.Http2");
        linkedHashMap.put("okhttp3.internal.concurrent.TaskRunner", "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f9496b = z.r(linkedHashMap);
    }
}
