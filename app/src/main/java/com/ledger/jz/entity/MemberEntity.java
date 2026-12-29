package com.ledger.jz.entity;

import io.objectbox.annotation.Entity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class MemberEntity extends com.ledger.jz.setting.base.h implements Cloneable {
    public double amount;
    public long bookId;
    public String icon;
    public long id;
    public boolean isCustomAmount;
    public String name;
    public long order;
    public boolean isDelete = false;
    public boolean isDefault = false;

    public MemberEntity() {
    }

    public MemberEntity(String str, long j3) {
        this.name = str;
        this.bookId = j3;
        this.icon = com.ledger.jz.core.db.h.s(str);
    }

    public MemberEntity(String str, long j3, String str2) {
        this.name = str;
        this.bookId = j3;
        this.icon = str2;
    }

    public static String g(List list) {
        if (k0.a.B(list)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(((MemberEntity) list.get(0)).name);
        for (int i10 = 1; i10 < list.size(); i10++) {
            sb.append("，");
            sb.append(((MemberEntity) list.get(i10)).name);
        }
        return sb.toString();
    }

    public static String h(DetailEntity detailEntity) {
        f1.b.t(detailEntity, false);
        StringBuilder sb = new StringBuilder(detailEntity.members.get(0).name);
        sb.append("：");
        sb.append(com.ledger.jz.utils.b.a(detailEntity.members.get(0).amount));
        for (int i10 = 1; i10 < detailEntity.members.size(); i10++) {
            sb.append("，");
            sb.append(detailEntity.members.get(i10).name);
            sb.append("：");
            sb.append(com.ledger.jz.utils.b.a(detailEntity.members.get(i10).amount));
        }
        return sb.toString();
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
        if (this.isDefault) {
            return;
        }
        this.isDelete = true;
    }
    public final void e(long j3) {
        this.order = j3;
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final MemberEntity clone() {
        MemberEntity memberEntity = new MemberEntity();
        memberEntity.name = this.name;
        memberEntity.isDelete = this.isDelete;
        memberEntity.isDefault = this.isDefault;
        memberEntity.order = this.order;
        memberEntity.icon = this.icon;
        memberEntity.bookId = this.bookId;
        memberEntity.amount = this.amount;
        memberEntity.isCustomAmount = this.isCustomAmount;
        return memberEntity;
    }
}
