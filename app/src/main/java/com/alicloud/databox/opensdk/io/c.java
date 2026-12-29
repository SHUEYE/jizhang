package com.alicloud.databox.opensdk.io;

import com.alicloud.databox.opensdk.AliyunpanException;
import com.alicloud.databox.opensdk.http.AliyunpanExceedMaxConcurrencyException;
import com.alicloud.databox.opensdk.http.AliyunpanUrlExpiredException;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f523b;
    public final File c;
    public final /* synthetic */ e d;

    public c(e eVar, d downloadTask, g taskChunk, File file) {
        kotlin.jvm.internal.k.e(downloadTask, "downloadTask");
        kotlin.jvm.internal.k.e(taskChunk, "taskChunk");
        this.d = eVar;
        this.f522a = downloadTask;
        this.f523b = taskChunk;
        this.c = file;
    }

    public final Object call() throws Exception {
        g gVar = this.f523b;
        d dVar = this.f522a;
        String strA = dVar.a();
        if (strA == null || strA.length() == 0) {
            throw new AliyunpanUrlExpiredException(AliyunpanException.CODE_DOWNLOAD_ERROR, "download valid url is null or empty");
        }
        AtomicBoolean atomicBoolean = dVar.f524a;
        if (atomicBoolean.get()) {
            throw new InterruptedException("download is cancel");
        }
        String msg = "start download ".concat(strA);
        kotlin.jvm.internal.k.e(msg, "msg");
        try {
            OkHttpClient client = ((com.alicloud.databox.opensdk.e) this.d.f44a).d;
            long start = gVar.f538b;
            long end = gVar.c + start - 1;
            Request req = new Request.Builder()
                .url(strA)
                .addHeader("Range", "bytes=" + start + "-" + end)
                .build();
            Response resp = client.newCall(req).execute();
            try {
                if (!resp.isSuccessful()) {
                    throw new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "download failed: " + resp.code());
                }
                ResponseBody body = resp.body();
                if (body != null) {
                    InputStream is = body.byteStream();
                    RandomAccessFile raf = new RandomAccessFile(this.c, "rw");
                    try {
                        raf.seek(start);
                        byte[] buf = new byte[8192];
                        int len;
                        while ((len = is.read(buf)) != -1) {
                            raf.write(buf, 0, len);
                        }
                    } finally {
                        raf.close();
                        is.close();
                    }
                }
            } finally {
                resp.close();
            }
            return gVar;
        } catch (Exception e2) {
            if (e2 instanceof AliyunpanExceedMaxConcurrencyException) {
                Thread.sleep(500L);
                if (atomicBoolean.get()) {
                    throw new InterruptedException("download is cancel");
                }
                Thread.sleep(500L);
            }
            throw e2;
        }
    }
}
