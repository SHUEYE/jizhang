package com.alicloud.databox.opensdk.io;

import android.os.Handler;
import com.alicloud.databox.opensdk.AliyunpanException;
import com.alicloud.databox.opensdk.http.AliyunpanUrlExpiredException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f520b;
    public final /* synthetic */ d c;
    public final /* synthetic */ List d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f521e;

    public /* synthetic */ b(e eVar, d dVar, List list, LinkedHashSet linkedHashSet, int i10) {
        this.f519a = i10;
        this.f520b = eVar;
        this.c = dVar;
        this.d = list;
        this.f521e = linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    public final void run() {
        ArrayList arrayList;
        switch (this.f519a) {
            case 0:
                e this$0 = this.f520b;
                kotlin.jvm.internal.k.e(this$0, "this$0");
                String str = this$0.d;
                d downloadTask = this.c;
                kotlin.jvm.internal.k.e(downloadTask, "$downloadTask");
                int i10 = downloadTask.g;
                String str2 = downloadTask.f529i;
                boolean z4 = downloadTask.f524a.get();
                Handler handler = (Handler) this$0.f45b;
                if (z4) {
                    final d abortTask = downloadTask;
                    final e abortDownloader = this$0;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            Iterator it = abortTask.f525b.iterator();
                            while (it.hasNext()) {
                                ((com.alicloud.databox.opensdk.i) it.next()).accept(j.f541a);
                            }
                            ((ConcurrentHashMap) abortDownloader.c).remove(abortTask);
                        }
                    });
                    return;
                }
                try {
                    File file = new File(str, str2);
                    if (!file.exists()) {
                        file = null;
                    } else if (!file.isFile()) {
                        throw new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "exit same folder");
                    }
                    if (file != null) {
                        final String path = file.getPath();
                        kotlin.jvm.internal.k.d(path, "hasLocalFile.path");
                        final d doneTask = downloadTask;
                        final e doneDownloader = this$0;
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                Iterator it = doneTask.f525b.iterator();
                                while (it.hasNext()) {
                                    ((com.alicloud.databox.opensdk.i) it.next()).accept(new k(path));
                                }
                                ((ConcurrentHashMap) doneDownloader.c).remove(doneTask);
                            }
                        });
                        return;
                    }
                    String strA = downloadTask.a();
                    if (strA == null) {
                        try {
                            strA = ((com.alicloud.databox.opensdk.e) this$0.f44a).d(new c4.b(downloadTask.d, downloadTask.f526e, Integer.valueOf(i10))).f548b.b().optString("url");
                            kotlin.jvm.internal.k.d(strA, "resultResponse.data.asJS…Object().optString(\"url\")");
                            downloadTask.f531k = strA;
                            downloadTask.f532l = Long.valueOf((System.currentTimeMillis() / 1000) + i10);
                        } catch (Exception e2) {
                            this$0.b(downloadTask, e2);
                            return;
                        }
                    }
                    if (strA.length() == 0) {
                        this$0.b(downloadTask, new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "download url is empty"));
                        return;
                    }
                    File file2 = new File(str);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    File file3 = new File(file2, androidx.appcompat.app.f.m(str2, ".download"));
                    if (!file3.exists()) {
                        file3.createNewFile();
                    }
                    List arrayList2 = this.d;
                    if (arrayList2 == null) {
                        long j3 = downloadTask.f530j;
                        if (j3 <= 2097152) {
                            arrayList2 = h4.b.K(new g(0, 0L, j3));
                        } else {
                            arrayList2 = new ArrayList();
                            long jMax = Math.max(2097152L, j3 / 10000L);
                            int i11 = (int) (j3 / jMax);
                            long j4 = j3 % jMax;
                            int i12 = 0;
                            while (i12 < i11) {
                                long j9 = jMax;
                                int i13 = i12;
                                arrayList2.add(new g(i13, i12 * j9, i12 == i11 + (-1) ? jMax + j4 : jMax));
                                i12 = i13 + 1;
                                jMax = j9;
                            }
                        }
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashSet linkedHashSet2 = this.f521e;
                    if (linkedHashSet2 != null) {
                        linkedHashSet.addAll(linkedHashSet2);
                    }
                    long j10 = 0;
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            j10 += ((g) it.next()).c;
                        }
                    }
                    handler.post(new f(downloadTask, j10, downloadTask.f530j));
                    if (linkedHashSet.isEmpty()) {
                        arrayList = new ArrayList(arrayList2);
                    } else {
                        arrayList = new ArrayList();
                        for (Object obj : arrayList2) {
                            if (!linkedHashSet.contains((g) obj)) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    int i14 = 6;
                    while (!arrayList.isEmpty() && i14 > 0) {
                        try {
                            this$0.c(downloadTask, file3, linkedHashSet, arrayList);
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : arrayList) {
                                if (!linkedHashSet.contains((g) obj2)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            i14--;
                            arrayList = arrayList3;
                        } catch (Exception e5) {
                            List list = arrayList2;
                            if (!(e5 instanceof ExecutionException)) {
                                this$0.b(downloadTask, e5);
                                return;
                            }
                            Throwable cause = e5.getCause();
                            if (cause instanceof InterruptedException) {
                                final d abortTask2 = downloadTask;
                                final e abortDownloader2 = this$0;
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        Iterator it = abortTask2.f525b.iterator();
                                        while (it.hasNext()) {
                                            ((com.alicloud.databox.opensdk.i) it.next()).accept(j.f541a);
                                        }
                                        ((ConcurrentHashMap) abortDownloader2.c).remove(abortTask2);
                                    }
                                });
                                return;
                            }
                            if (cause instanceof AliyunpanUrlExpiredException) {
                                handler.post(new b(this$0, downloadTask, list, linkedHashSet, 1));
                                return;
                            } else if (cause instanceof IOException) {
                                this$0.b(downloadTask, (Exception) cause);
                                return;
                            } else {
                                this$0.b(downloadTask, e5);
                                return;
                            }
                        }
                    }
                    if (arrayList2.size() != linkedHashSet.size()) {
                        handler.post(new b(this$0, downloadTask, arrayList2, linkedHashSet, 1));
                        return;
                    }
                    try {
                        File file4 = new File(str, str2);
                        if (!file3.renameTo(file4)) {
                            throw new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "doneDownloadFile failed");
                        }
                        final String path2 = file4.getPath();
                        kotlin.jvm.internal.k.d(path2, "doneDownloadFile.path");
                        final d doneTask2 = downloadTask;
                        final e doneDownloader2 = this$0;
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                Iterator it = doneTask2.f525b.iterator();
                                while (it.hasNext()) {
                                    ((com.alicloud.databox.opensdk.i) it.next()).accept(new k(path2));
                                }
                                ((ConcurrentHashMap) doneDownloader2.c).remove(doneTask2);
                            }
                        });
                        return;
                    } catch (Exception e10) {
                        this$0.b(downloadTask, e10);
                        return;
                    }
                } catch (Exception e11) {
                    this$0.b(downloadTask, e11);
                    return;
                }
            default:
                e this$02 = this.f520b;
                kotlin.jvm.internal.k.e(this$02, "this$0");
                d downloadTask2 = this.c;
                kotlin.jvm.internal.k.e(downloadTask2, "$downloadTask");
                List list2 = this.d;
                LinkedHashSet linkedHashSet3 = this.f521e;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this$02.c;
                Future<?> futureSubmit = this$02.f534f.submit(new b(this$02, downloadTask2, list2, linkedHashSet3, 0));
                kotlin.jvm.internal.k.d(futureSubmit, "downloadGroupExecutor.su…)\n            }\n        }");
                concurrentHashMap.put(downloadTask2, futureSubmit);
                return;
        }
    }
}
