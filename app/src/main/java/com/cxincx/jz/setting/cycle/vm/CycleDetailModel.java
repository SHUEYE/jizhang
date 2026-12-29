package com.cxincx.jz.setting.cycle.vm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberAmountEntity$Data;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TypeEntity;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.Date;
import java.util.Locale;
import kotlin.reflect.w;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public class CycleDetailModel implements Parcelable {
    public static final Parcelable.Creator<CycleDetailModel> CREATOR = new com.cxincx.jz.detail.vm.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("a")
    @Keep
    public String f2197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("b")
    @Keep
    public int f2198b;

    @Keep
    public Long c;

    @Keep
    public Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("e")
    @Keep
    public Long f2199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("f")
    @Keep
    public Long f2200f;

    @Keep
    public double g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("i")
    @Keep
    public boolean f2202i;

    @Keep
    public String img;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("j")
    @Keep
    public int f2203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("k")
    @Keep
    public long[] f2204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("l")
    @Keep
    public String f2205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("m")
    @Keep
    public Long f2206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("n")
    @Keep
    public double f2207n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("p")
    @Keep
    public long[] f2209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("q")
    @Keep
    public double f2210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("r")
    @Keep
    public double f2211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("s")
    @Keep
    public boolean f2212s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("t")
    @Keep
    public boolean f2213t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("u")
    @Keep
    public Long f2214u;

    @Keep
    public double v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("w")
    @Keep
    public String f2215w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("x")
    @Keep
    public double f2216x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("y")
    @Keep
    public double f2217y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("h")
    @Keep
    public int f2201h = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("o")
    @Keep
    public boolean f2208o = true;
    public final int describeContents() {
        return 0;
    }

    public final void k(DetailEntity detailEntity, double d, boolean z4, double d7) {
        this.f2207n = d;
        this.f2208o = z4;
        this.f2211r = d7;
        Date date = detailEntity.time;
        this.f2197a = h.y(date == null ? System.currentTimeMillis() : date.getTime());
        this.f2198b = detailEntity.detailType;
        ToOne<TypeEntity> toOne = detailEntity.type;
        if (toOne != null) {
            this.c = Long.valueOf(toOne.getTargetId());
        }
        ToOne<ItemTypeEntity> toOne2 = detailEntity.itemType;
        if (toOne2 != null) {
            this.d = Long.valueOf(toOne2.getTargetId());
        }
        ToOne<AccountEntity> toOne3 = detailEntity.account;
        if (toOne3 != null) {
            this.f2199e = Long.valueOf(toOne3.getTargetId());
        }
        ToOne<AccountEntity> toOne4 = detailEntity.account2;
        if (toOne4 != null) {
            this.f2200f = Long.valueOf(toOne4.getTargetId());
        }
        ToOne<ShopEntity> toOne5 = detailEntity.shop;
        if (toOne5 != null) {
            this.f2214u = Long.valueOf(toOne5.getTargetId());
        }
        this.g = detailEntity.amount;
        this.f2210q = detailEntity.currencyAmount;
        this.f2201h = detailEntity.currency;
        this.f2202i = detailEntity.isReimbursement;
        this.f2213t = detailEntity.isNotInclude;
        this.f2203j = detailEntity.bx;
        this.img = detailEntity.img;
        this.f2212s = detailEntity.isPre;
        this.v = detailEntity.preferentialAmount;
        if (k0.a.C(detailEntity.members)) {
            this.f2204k = new long[detailEntity.members.size()];
            ToMany<MemberEntity> toMany = detailEntity.members;
            for (int i10 = 0; i10 < toMany.size(); i10++) {
                this.f2204k[i10] = toMany.get(i10).id;
            }
        }
        if (k0.a.C(detailEntity.tags)) {
            this.f2209p = new long[detailEntity.tags.size()];
            ToMany<TagEntity> toMany2 = detailEntity.tags;
            for (int i11 = 0; i11 < toMany2.size(); i11++) {
                this.f2209p[i11] = toMany2.get(i11).id;
            }
        }
        this.f2205l = detailEntity.remark;
        ToOne<AccountBookEntity> toOne6 = detailEntity.accountBook;
        if (toOne6 != null) {
            this.f2206m = Long.valueOf(toOne6.getTargetId());
        }
        this.f2215w = com.cxincx.jz.utils.a.f(detailEntity.memberAmount);
        this.f2216x = detailEntity.accountAmount;
        this.f2217y = detailEntity.accountAmount2;
    }

    public final DetailEntity l() {
        DetailEntity detailEntity = new DetailEntity();
        Date dateL = h.l(this.f2197a, "yyyy-MM-dd HH:mm:ss");
        if (dateL == null) {
            dateL = h.m(this.f2197a, "MMM dd, yyyy hh:mm:ss a", Locale.US);
        }
        if (dateL == null) {
            dateL = h.m(this.f2197a, "MMM dd, yyyy HH:mm:ss", Locale.US);
        }
        if (dateL == null) {
            dateL = new Date();
            w.K("parseTime default");
        }
        detailEntity.time = dateL;
        detailEntity.detailType = this.f2198b;
        Long l7 = this.d;
        if (l7 != null) {
            detailEntity.itemType.setTargetId(l7.longValue());
            ItemTypeEntity itemTypeEntity = this.d.longValue() > 0 ? (ItemTypeEntity) com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).d(this.d.longValue()) : null;
            if (itemTypeEntity != null) {
                detailEntity.type.setTargetId(itemTypeEntity.type.getTargetId());
            } else {
                Long l9 = this.c;
                if (l9 != null) {
                    detailEntity.type.setTargetId(l9.longValue());
                }
            }
        }
        Long l10 = this.f2199e;
        if (l10 != null) {
            detailEntity.account.setTargetId(l10.longValue());
        }
        Long l11 = this.f2200f;
        if (l11 != null) {
            detailEntity.account2.setTargetId(l11.longValue());
        }
        Long l12 = this.f2214u;
        if (l12 != null) {
            detailEntity.shop.setTargetId(l12.longValue());
        }
        detailEntity.img = this.img;
        double d = this.g;
        detailEntity.amount = d;
        double d7 = this.f2210q;
        detailEntity.currencyAmount = d7;
        if (d7 == 0.0d && d != 0.0d) {
            detailEntity.currencyAmount = d;
        }
        detailEntity.currency = this.f2201h;
        detailEntity.isReimbursement = this.f2202i;
        detailEntity.isNotInclude = this.f2213t;
        detailEntity.bx = this.f2203j;
        detailEntity.preferentialAmount = this.v;
        if (this.f2204k != null) {
            detailEntity.members.addAll(com.cxincx.jz.core.db.h.n(MemberEntity.class).e(this.f2204k));
        }
        if (this.f2209p != null) {
            detailEntity.tags.addAll(com.cxincx.jz.core.db.h.n(TagEntity.class).e(this.f2209p));
        }
        detailEntity.remark = this.f2205l;
        Long l13 = this.f2206m;
        if (l13 != null) {
            detailEntity.accountBook.setTargetId(l13.longValue());
        }
        detailEntity.isPre = this.f2212s;
        detailEntity.memberAmount = (MemberAmountEntity$Data) com.cxincx.jz.utils.a.b(MemberAmountEntity$Data.class, this.f2215w);
        detailEntity.accountAmount = this.f2216x;
        detailEntity.accountAmount2 = this.f2217y;
        com.cxincx.jz.core.db.h.n(DetailEntity.class).a(detailEntity);
        return detailEntity;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f2197a);
        parcel.writeInt(this.f2198b);
        parcel.writeValue(this.c);
        parcel.writeValue(this.d);
        parcel.writeValue(this.f2199e);
        parcel.writeValue(this.f2200f);
        parcel.writeDouble(this.g);
        parcel.writeInt(this.f2201h);
        parcel.writeByte(this.f2202i ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f2203j);
        parcel.writeLongArray(this.f2204k);
        parcel.writeString(this.f2205l);
        parcel.writeValue(this.f2206m);
        parcel.writeDouble(this.f2207n);
        parcel.writeByte(this.f2208o ? (byte) 1 : (byte) 0);
        parcel.writeLongArray(this.f2209p);
        parcel.writeString(this.img);
        parcel.writeDouble(this.f2210q);
        parcel.writeDouble(this.f2211r);
        parcel.writeByte(this.f2212s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f2213t ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.f2214u);
        parcel.writeDouble(this.v);
        parcel.writeString(this.f2215w);
        parcel.writeDouble(this.f2216x);
        parcel.writeDouble(this.f2217y);
    }
}
