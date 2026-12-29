package com.tencent.cloud.qcloudasrsdk.onesentence.recorder;

import android.os.Handler;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final short[] f4636f;
    public final FileOutputStream g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c4.b f4639j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(c4.b bVar, Handler handler, short[] sArr, FileOutputStream fileOutputStream) {
        super(handler);
        this.f4639j = bVar;
        this.f4637h = false;
        this.f4638i = false;
        this.f4636f = sArr;
        this.g = fileOutputStream;
    }
    public final int a(int i10) {
        if (i10 == 1) {
            ((Handler) this.f4639j.d).post(new b(0, this));
            return 2;
        }
        if (i10 != 2) {
            return -1;
        }
        if (!this.f4637h && !this.f4638i) {
            return 2;
        }
        b(-1);
        return -1;
    }
}
