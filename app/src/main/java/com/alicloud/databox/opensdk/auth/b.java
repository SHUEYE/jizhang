package com.alicloud.databox.opensdk.auth;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f502b;
    public final long c;

    public b(String str, String str2, long j3) {
        this.f501a = str;
        this.f502b = str2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return k.a(this.f501a, bVar.f501a) && k.a(this.f502b, bVar.f502b) && this.c == bVar.c;
    }

    public final int hashCode() {
        int iHashCode = (this.f502b.hashCode() + (this.f501a.hashCode() * 31)) * 31;
        long j3 = this.c;
        return iHashCode + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        return "AuthModel(accessToken=" + this.f501a + ", refreshToken=" + this.f502b + ", expired=" + this.c + ')';
    }
}
