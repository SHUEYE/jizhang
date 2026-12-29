package com.cxincx.jz.entity;

import android.text.TextUtils;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AccountBookEntity extends com.cxincx.jz.setting.base.h {
    transient BoxStore __boxStore;
    public List<Long> chartBooks;
    public int currency;
    public ConfigEntity.DataConfig dataConfig;
    public ToOne<ItemTypeEntity> defIncome;
    public ToOne<ItemTypeEntity> defSpeeding;
    public long detailCount;
    public boolean disable;
    public String icon;
    public long id;
    public boolean isDelete;
    public boolean isHide;
    public int monthStart;
    public String name;
    public long order;
    public int theme;
    public long useCount;

    public AccountBookEntity() {
        this.defIncome = new ToOne<>(this, AccountBookEntity_.defIncome);
        this.defSpeeding = new ToOne<>(this, AccountBookEntity_.defSpeeding);
        this.currency = 0;
        this.isHide = false;
        this.disable = false;
    }

    public AccountBookEntity(long j3, String str) {
        this.defIncome = new ToOne<>(this, AccountBookEntity_.defIncome);
        this.defSpeeding = new ToOne<>(this, AccountBookEntity_.defSpeeding);
        this.currency = 0;
        this.isHide = false;
        this.disable = false;
        this.id = j3;
        this.name = str;
        this.order = j3;
    }

    public AccountBookEntity(String str) {
        this.defIncome = new ToOne<>(this, AccountBookEntity_.defIncome);
        this.defSpeeding = new ToOne<>(this, AccountBookEntity_.defSpeeding);
        this.currency = 0;
        this.isHide = false;
        this.disable = false;
        this.name = str;
        this.order = System.currentTimeMillis();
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

    public final void f(String str) {
        if (!TextUtils.isEmpty(this.icon) && !this.icon.startsWith("http")) {
            kotlin.reflect.w.x("delete cover" + this.icon);
            com.cxincx.jz.core.state.l.e(h1.a.r(this.icon));
        }
        this.icon = str;
    }
}
