package com.tencent.cloud.qcloudasrsdk.onesentence.recorder;

import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.app.f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4640f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioRecord f4641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FileOutputStream f4642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[] f4643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a8.d f4646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c4.b f4647n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c4.b bVar, Handler handler, String str, a8.d dVar) {
        super(handler);
        this.f4647n = bVar;
        this.f4640f = 16000;
        this.g = false;
        this.f4644k = "";
        this.f4645l = new ArrayList();
        this.f4644k = str;
        this.f4646m = dVar;
    }
    public final int a(int i10) {
        int i11 = 0;
        a8.d dVar = this.f4646m;
        if (i10 != 1) {
            Handler handler = this.c;
            ArrayList arrayList = this.f4645l;
            if (i10 != 2) {
                if (i10 == 3) {
                    this.f4641h.stop();
                    this.f4641h.release();
                    while (i11 < arrayList.size()) {
                        ((c) arrayList.get(i11)).f4638i = true;
                        i11++;
                    }
                    b(4);
                    return 4;
                }
                if (i10 == 4) {
                    if (arrayList.size() <= 0) {
                        b(5);
                        return 5;
                    }
                    e eVar = (e) arrayList.remove(0);
                    eVar.f4649b = this;
                    handler.post(eVar);
                    return 4;
                }
                if (i10 == 5) {
                    try {
                        this.f4642i.flush();
                        this.f4642i.close();
                    } catch (IOException e2) {
                        Log.getStackTraceString(e2);
                        this.d = e2;
                    }
                    b(-1);
                }
                return -1;
            }
            c4.b bVar = this.f4647n;
            if (((d) bVar.f333b).g) {
                b(3);
                return 3;
            }
            AudioRecord audioRecord = this.f4641h;
            short[] sArr = this.f4643j;
            int i12 = audioRecord.read(sArr, 0, sArr.length);
            if (i12 < 0) {
                this.d = new QCloudRecorder$InnerException(-1003, f.g(i12, "录音时发生异常: "));
                b(3);
                return 3;
            }
            int iAbs = 0;
            for (int i13 = 0; i13 < i12; i13++) {
                iAbs += Math.abs((int) this.f4643j[i13]);
            }
            if (i12 != 0) {
                Math.log10((iAbs / i12) + 1);
                l5.a aVar = dVar.f50a.d;
            }
            c cVar = new c(bVar, handler, Arrays.copyOf(this.f4643j, i12), this.f4642i);
            while (i11 < arrayList.size()) {
                try {
                    if (((c) arrayList.get(i11)).f4650e.getCount() == 0) {
                        c cVar2 = (c) arrayList.get(i11);
                        cVar2.f4650e.await();
                        Exception exc = cVar2.d;
                        if (exc != null) {
                            throw exc;
                        }
                    }
                    i11++;
                } catch (Exception e5) {
                    this.d = e5;
                    b(3);
                }
            }
            arrayList.add(cVar);
            b(2);
            return 2;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(this.f4640f, 16, 2);
        if (Build.VERSION.SDK_INT == 29) {
            this.f4641h = new AudioRecord(7, this.f4640f, 16, 2, minBufferSize);
        } else {
            this.f4641h = new AudioRecord(1, this.f4640f, 16, 2, minBufferSize);
        }
        this.f4643j = new short[minBufferSize / 2];
        this.f4641h.startRecording();
        try {
            this.f4642i = new FileOutputStream(new File(this.f4644k));
            a8.f fVar = dVar.f50a;
            if (fVar.d != null) {
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    fVar.d.l();
                } else {
                    a8.b.a().post(new a8.c(i11, dVar));
                }
            }
            b(2);
            return 2;
        } catch (FileNotFoundException e10) {
            Log.getStackTraceString(e10);
            this.d = new QCloudRecorder$InnerException(-1000, "录音文件创建失败");
            b(3);
        }
        return 3;
    }
}
