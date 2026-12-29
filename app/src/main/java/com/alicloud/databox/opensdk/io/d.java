package com.alicloud.databox.opensdk.io;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f525b;
    public final e c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f527f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Long f532l;

    public d(e eVar, String str, String fileId, String str2, int i10, String str3, String str4, long j3) {
        kotlin.jvm.internal.k.e(fileId, "fileId");
        this.f524a = new AtomicBoolean(false);
        this.f525b = new CopyOnWriteArrayList();
        this.c = eVar;
        this.d = str;
        this.f526e = fileId;
        this.f527f = str2;
        this.g = i10;
        this.f528h = str3;
        this.f529i = str4;
        this.f530j = j3;
    }

    public final String a() {
        String str = this.f531k;
        if (str == null || str.length() == 0) {
            return null;
        }
        Long l7 = this.f532l;
        if (l7 != null) {
            if (System.currentTimeMillis() / ((long) 1000) > l7.longValue()) {
                return null;
            }
        }
        return this.f531k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.k.a(this.c, dVar.c) && kotlin.jvm.internal.k.a(this.d, dVar.d) && kotlin.jvm.internal.k.a(this.f526e, dVar.f526e) && kotlin.jvm.internal.k.a(this.f527f, dVar.f527f) && this.g == dVar.g && kotlin.jvm.internal.k.a(this.f528h, dVar.f528h) && kotlin.jvm.internal.k.a(this.f529i, dVar.f529i) && this.f530j == dVar.f530j;
    }

    public final int hashCode() {
        int iHashCode = (this.f529i.hashCode() + ((this.f528h.hashCode() + ((((this.f527f.hashCode() + ((this.f526e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31)) * 31) + this.g) * 31)) * 31)) * 31;
        long j3 = this.f530j;
        return iHashCode + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        return "DownloadTask(downloader=" + this.c + ", driveId=" + this.d + ", fileId=" + this.f526e + ", fileParentFileId=" + this.f527f + ", expireSec=" + this.g + ", fileHashPath=" + this.f528h + ", fileName=" + this.f529i + ", fileSize=" + this.f530j + ')';
    }
}
