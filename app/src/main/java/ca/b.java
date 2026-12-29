package ca;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a[] f363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f364b;
    public int c;
    public volatile int d;

    public final void a(long j3, Class cls) {
        int i10 = ((((int) (j3 >>> 32)) ^ ((int) j3)) & Integer.MAX_VALUE) % this.f364b;
        a aVar = this.f363a[i10];
        for (a aVar2 = aVar; aVar2 != null; aVar2 = (a) aVar2.c) {
            if (aVar2.f361a == j3) {
                aVar2.f362b = cls;
                return;
            }
        }
        a[] aVarArr = this.f363a;
        a aVar3 = new a(null);
        aVar3.f361a = j3;
        aVar3.f362b = cls;
        aVar3.c = aVar;
        aVarArr[i10] = aVar3;
        this.d++;
        if (this.d > this.c) {
            int i11 = this.f364b;
            int i12 = i11 * 2;
            a[] aVarArr2 = new a[i12];
            for (a aVar4 : this.f363a) {
                while (aVar4 != null) {
                    long j4 = aVar4.f361a;
                    int i13 = ((((int) j4) ^ ((int) (j4 >>> 32))) & Integer.MAX_VALUE) % i12;
                    a aVar5 = (a) aVar4.c;
                    aVar4.c = aVarArr2[i13];
                    aVarArr2[i13] = aVar4;
                    aVar4 = aVar5;
                }
            }
            this.f363a = aVarArr2;
            this.f364b = i12;
            this.c = (i11 * 8) / 3;
        }
    }
}
