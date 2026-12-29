package com.alicloud.databox.opensdk.io;

import android.os.Handler;
import com.alicloud.databox.opensdk.AliyunpanClientConfig$AppLevel;
import com.alicloud.databox.opensdk.http.AliyunpanExceedMaxConcurrencyException;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends a8.a {
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AliyunpanClientConfig$AppLevel f533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ThreadPoolExecutor f534f;
    public final ThreadPoolExecutor g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.alicloud.databox.opensdk.e client, String str, AliyunpanClientConfig$AppLevel appLevel) {
        super(client);
        kotlin.jvm.internal.k.e(client, "client");
        kotlin.jvm.internal.k.e(appLevel, "appLevel");
        this.d = str;
        this.f533e = appLevel;
        this.f534f = a8.a.a(2, "download-group");
        this.g = a8.a.a(appLevel.getDownloadTaskLimit(), "download-task");
    }

    public final void c(d dVar, File file, LinkedHashSet linkedHashSet, ArrayList arrayList) throws ExecutionException {
        ThreadPoolExecutor threadPoolExecutor;
        Handler handler;
        g gVar;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new c(this, dVar, (g) it.next(), file));
        }
        Iterator it2 = arrayList2.iterator();
        int iMin = 1;
        while (it2.hasNext()) {
            ArrayList arrayList3 = new ArrayList(iMin);
            for (int i10 = 0; i10 < iMin; i10++) {
                if (it2.hasNext()) {
                    arrayList3.add(it2.next());
                }
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            Iterator it3 = arrayList3.iterator();
            while (true) {
                boolean zHasNext = it3.hasNext();
                threadPoolExecutor = this.g;
                if (!zHasNext) {
                    break;
                } else {
                    arrayList4.add(threadPoolExecutor.submit((Callable) it3.next()));
                }
            }
            Iterator it4 = arrayList4.iterator();
            while (true) {
                boolean zHasNext2 = it4.hasNext();
                handler = (Handler) this.f45b;
                if (!zHasNext2) {
                    break;
                }
                if (zHasNext2) {
                    try {
                        gVar = (g) ((Future) it4.next()).get();
                    } catch (InterruptedException ie) {
                        throw new ExecutionException(ie);
                    } catch (ExecutionException e2) {
                        if (!(e2.getCause() instanceof AliyunpanExceedMaxConcurrencyException)) {
                            throw e2;
                        }
                        gVar = null;
                    }
                    if (dVar.f524a.get()) {
                        final d abortTask = dVar;
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                Iterator it = abortTask.f525b.iterator();
                                while (it.hasNext()) {
                                    ((com.alicloud.databox.opensdk.i) it.next()).accept(j.f541a);
                                }
                                ((ConcurrentHashMap) e.this.c).remove(abortTask);
                            }
                        });
                        throw new ExecutionException(new InterruptedException("download is cancel"));
                    }
                    if (gVar != null) {
                        linkedHashSet.add(gVar);
                        long j3 = 0;
                        if (!linkedHashSet.isEmpty()) {
                            Iterator it5 = linkedHashSet.iterator();
                            while (it5.hasNext()) {
                                j3 += ((g) it5.next()).c;
                            }
                        }
                        handler.post(new f(dVar, j3, dVar.f530j));
                    }
                }
            }
            if (dVar.f524a.get()) {
                final d abortTask2 = dVar;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Iterator it = abortTask2.f525b.iterator();
                        while (it.hasNext()) {
                            ((com.alicloud.databox.opensdk.i) it.next()).accept(j.f541a);
                        }
                        ((ConcurrentHashMap) e.this.c).remove(abortTask2);
                    }
                });
                throw new ExecutionException(new InterruptedException("download is cancel"));
            }
            if (threadPoolExecutor.getQueue().isEmpty()) {
                iMin = Math.min(threadPoolExecutor.getCorePoolSize(), iMin + 1);
            }
        }
    }
}
