package com.alicloud.databox.opensdk.io;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f538b;
    public final long c;

    public g(int i10, long j3, long j4) {
        this.f537a = i10;
        this.f538b = j3;
        this.c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f537a == gVar.f537a && this.f538b == gVar.f538b && this.c == gVar.c;
    }

    public final int hashCode() {
        int i10 = this.f537a * 31;
        long j3 = this.f538b;
        int i11 = (i10 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.c;
        return i11 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final String toString() {
        return "TaskChunk(chunkIndex=" + this.f537a + ", chunkStart=" + this.f538b + ", chunkSize=" + this.c + ')';
    }
}
