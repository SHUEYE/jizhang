package t1;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f9007b;
    public final File[] c;
    public final File[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9009f;
    public final /* synthetic */ c g;

    public b(c cVar, String str) {
        this.g = cVar;
        this.f9006a = str;
        int i10 = 1;
        this.f9007b = new long[i10];
        this.c = new File[i10];
        this.d = new File[i10];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i11 = 0; i11 < i10; i11++) {
            sb.append(i11);
            File[] fileArr = this.c;
            String string = sb.toString();
            File file = new File(".");
            fileArr[i11] = new File(file, string);
            sb.append(".tmp");
            this.d[i11] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long j3 : this.f9007b) {
            sb.append(' ');
            sb.append(j3);
        }
        return sb.toString();
    }
}
