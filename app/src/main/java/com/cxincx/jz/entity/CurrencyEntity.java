package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class CurrencyEntity extends com.cxincx.jz.setting.base.h {
    public static final CurrencyEntity RMB = new CurrencyEntity(0, "人民币", "CNY", 1.0f);
    public String code;
    public long id;
    public boolean isDelete;
    public String name;
    public long order;
    public float rate;
    public boolean use;
    public boolean auto = true;
    public boolean custom = false;

    public CurrencyEntity() {
    }

    public CurrencyEntity(long j3) {
        this.id = j3;
        this.order = j3;
        this.use = j3 <= 5;
    }

    public CurrencyEntity(long j3, String str, String str2, float f3) {
        this.id = j3;
        this.name = str;
        this.code = str2;
        this.rate = f3;
        this.order = j3;
        this.use = j3 <= 5;
    }
    public final long a() {
        return this.id;
    }
    public final String b() {
        return this.name;
    }
    public final long c() {
        if (this.order == 0) {
            this.order = this.id;
        }
        return this.order;
    }
    public final void d() {
        this.isDelete = true;
    }
    public final void e(long j3) {
        this.order = j3;
    }

    public final float f() {
        return com.cxincx.jz.core.state.d.s().a().currency == 0 ? this.rate : this.rate / com.cxincx.jz.setting.currency.c.d(com.cxincx.jz.core.state.d.s().a().currency).rate;
    }
}
