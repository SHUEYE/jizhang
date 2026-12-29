package com.cxincx.jz.setting.base;

import com.cxincx.jz.entity.o;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h extends o implements Comparable {
    public abstract String b();

    public abstract long c();
    public final int compareTo(Object obj) {
        return Long.compare(c(), ((h) obj).c());
    }

    public abstract void d();

    public abstract void e(long j3);
}
