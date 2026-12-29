package e4;

import android.os.Handler;
import com.alicloud.databox.opensdk.i;
import com.alicloud.databox.opensdk.io.f;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2.b f6214b;

    public /* synthetic */ e(v2.b bVar, int i10) {
        this.f6213a = i10;
        this.f6214b = bVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void accept(Object obj) {
        switch (this.f6213a) {
            case 0:
                com.alicloud.databox.opensdk.io.d dVar = (com.alicloud.databox.opensdk.io.d) obj;
                d dVar2 = new d(2, this);
                dVar.getClass();
                dVar.f525b.add(dVar2);
                com.alicloud.databox.opensdk.io.e eVar = dVar.c;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) eVar.c;
                if (!concurrentHashMap.containsKey(dVar)) {
                    ((Handler) eVar.f45b).post(new f(dVar, 0L, 0L));
                    Future<?> futureSubmit = eVar.f534f.submit(new com.alicloud.databox.opensdk.io.b(eVar, dVar, null, null, 0));
                    k.d(futureSubmit, "downloadGroupExecutor.su…)\n            }\n        }");
                    concurrentHashMap.put(dVar, futureSubmit);
                    break;
                }
                break;
            default:
                w.y("AliyunpanHelper", "downloadFile error:" + ((Exception) obj));
                this.f6214b.i(null);
                break;
        }
    }
}
