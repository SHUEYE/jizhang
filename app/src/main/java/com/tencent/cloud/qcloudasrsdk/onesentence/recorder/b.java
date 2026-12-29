package com.tencent.cloud.qcloudasrsdk.onesentence.recorder;

import android.util.Log;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4635b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f4634a = i10;
        this.f4635b = obj;
    }
    public final void run() {
        Object obj = this.f4635b;
        switch (this.f4634a) {
            case 0:
                c cVar = (c) obj;
                short[] sArr = cVar.f4636f;
                try {
                    if (cVar.f4638i) {
                        cVar.d = new QCloudRecorder$CancelException();
                        cVar.c.post(cVar);
                    } else {
                        FileOutputStream fileOutputStream = cVar.g;
                        byte[] bArr = new byte[sArr.length * 2];
                        for (int i10 = 0; i10 < sArr.length; i10++) {
                            int i11 = i10 * 2;
                            short s2 = sArr[i10];
                            bArr[i11] = (byte) (s2 & 255);
                            bArr[i11 + 1] = (byte) ((s2 >> 8) & 255);
                        }
                        fileOutputStream.write(bArr, 0, sArr.length);
                        cVar.d = null;
                        cVar.f4637h = true;
                        cVar.c.post(cVar);
                    }
                } catch (IOException e2) {
                    Log.getStackTraceString(e2);
                    cVar.d = e2;
                }
                break;
            default:
                d dVar = (d) ((c4.b) obj).f333b;
                if (dVar != null) {
                    dVar.g = true;
                }
                break;
        }
    }
}
