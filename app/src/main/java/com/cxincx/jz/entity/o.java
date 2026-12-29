package com.cxincx.jz.entity;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    public abstract long a();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (a() == 0 && oVar.a() == 0) {
            return super.equals(obj);
        }
        return a() == oVar.a();
    }

    public final int hashCode() {
        return a() != 0 ? Objects.hash(Long.valueOf(a())) : super.hashCode();
    }
}
