package com.ledger.jz.entity;

import io.objectbox.annotation.Entity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class CommonRemarkEntity extends com.ledger.jz.setting.base.h {
    public List<Long> books;
    public long id;
    public long order;
    public String remark;
    public final long a() {
        return this.id;
    }
    public final String b() {
        return this.remark;
    }
    public final long c() {
        return this.order;
    }
    public final void d() {
    }
    public final void e(long j3) {
        this.order = j3;
    }
}
