package com.cxincx.jz.entity;

import android.content.Context;
import androidx.work.WorkRequest;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.detail.vm.DetailPhotoModel;
import com.cxincx.jz.detail.vm.DetailRefundModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class DetailEntity extends o implements Cloneable {
    public static final int BX_FINISH = 2;
    public static final int BX_NONE = 0;
    public static final int BX_WAIT = 1;
    public static final int FROM_ACCOUNT_CHANGE = 7;
    public static final int FROM_AUTO = 2;
    public static final int FROM_CYCLE = 3;
    public static final int FROM_IMPORT = 4;
    public static final int FROM_NORMAL = 0;
    public static final int FROM_REFUND = 5;
    public static final int FROM_SCHEME = 8;
    public static final int FROM_TEMPLATE = 6;
    public static final int FROM_VOICE = 1;
    public static final int MASK_BORROW_AMOUNT = -2;
    public static final int MASK_BX_AMOUNT = -3;
    public static final int MASK_REFUND_AMOUNT = -4;
    public static final int MASK_TRANSFER_AMOUNT = -1;
    public static final int TYPE_BORROW = 3;
    public static final int TYPE_INCOME = 1;
    public static final int TYPE_SPEEDING = 0;
    public static final int TYPE_SYSTEM = 4;
    public static final int TYPE_TRANSFER = 2;
    transient BoxStore __boxStore;
    public double accountAmount;
    public double accountAmount2;
    public t4.b accountParseModel;
    public double amount;
    public String amountDisplay;
    public String amountRawDisplay;
    public double balanceAmount;
    public int baseCurrency;
    public double baseCurrencyAmount;
    public Date borrowDate;
    public double bxAmount;
    public double bxCurrencyAmount;
    public double currencyAmount;
    public float currencyRate;
    public long cycleId;
    public int detailType;
    public int from;
    public long id;
    public String img;
    public int installment;
    public boolean isDelete;
    public boolean isReimbursement;
    public String itemTypeName;
    public long lastUpdateTime;
    public MemberAmountEntity$Data memberAmount;
    public List<com.cxincx.jz.detail.selector.e> multiAccounts;
    public DetailPhotoModel photo;
    public double preferentialAmount;
    public long refundAccountId;
    public double refundAmount;
    public double refundCurrencyAmount;
    public List<DetailRefundModel> refundList;
    public String remark;
    public boolean sameImport;
    public String shopName;
    public String tagName;
    public Date time;
    public String typeName;
    public ToOne<LocationEntity> location = new ToOne<>(this, DetailEntity_.location);
    public ToOne<DetailLinkEntity> link = new ToOne<>(this, DetailEntity_.link);
    public ToOne<ShopEntity> shop = new ToOne<>(this, DetailEntity_.shop);
    public ToOne<AccountBookEntity> accountBook = new ToOne<>(this, DetailEntity_.accountBook);
    public ToMany<TagEntity> tags = new ToMany<>(this, DetailEntity_.tags);
    public ToMany<MemberEntity> members = new ToMany<>(this, DetailEntity_.members);
    public ToOne<AccountEntity> account2 = new ToOne<>(this, DetailEntity_.account2);
    public ToOne<AccountEntity> account = new ToOne<>(this, DetailEntity_.account);
    public ToOne<ItemTypeEntity> itemType = new ToOne<>(this, DetailEntity_.itemType);
    public ToOne<TypeEntity> type = new ToOne<>(this, DetailEntity_.type);
    public int currency = 0;
    public int bx = 0;
    public boolean isPre = false;
    public boolean isNotInclude = false;
    public double memberSumAmount = -1.0d;

    public DetailEntity() {
        this.tags.setComparator(new com.airbnb.lottie.parser.moshi.c(6));
    }

    public static String g(int i10) {
        if (i10 == 1) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.bx_wait);
        }
        return i10 == 2 ? BaseApplication.f1092a.getString(com.cxincx.jz.R.string.bx_finish) : BaseApplication.f1092a.getString(com.cxincx.jz.R.string.bx_none);
    }

    public static String i(int i10) {
        if (i10 == 0) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.speeding);
        }
        if (i10 == 1) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.income);
        }
        if (i10 != 2) {
            return i10 != 3 ? BaseApplication.f1092a.getString(com.cxincx.jz.R.string.system) : BaseApplication.f1092a.getString(com.cxincx.jz.R.string.borrow);
        }
        return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.transfer);
    }

    public static String j(int i10) {
        if (i10 == 0) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.detail_filter_from_normal);
        }
        if (i10 == 1) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.vip_text_3);
        }
        if (i10 == 2) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.notify_channel_auto_create);
        }
        if (i10 == 3) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.cycle_title);
        }
        if (i10 == 4) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.setting_export_import);
        }
        if (i10 == 5) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.detail_refund);
        }
        if (i10 == 6) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.template_label_from);
        }
        if (i10 == 7) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.detail_filter_from_account_change);
        }
        return i10 == 8 ? BaseApplication.f1092a.getString(com.cxincx.jz.R.string.scheme) : "";
    }

    public static long o(String str) {
        String[] strArrSplit = str.split("-");
        if (strArrSplit.length != 2) {
            return 0L;
        }
        Date date = new Date();
        date.setYear(Integer.parseInt(strArrSplit[0]));
        date.setMonth(Integer.parseInt(strArrSplit[1]));
        date.setDate(1);
        return date.getTime();
    }

    public static String p(double d, int i10) {
        if (i10 != 4 && d < 0.0d) {
            d = 0.0d;
        }
        String strG = com.cxincx.jz.core.state.d.v ? com.cxincx.jz.utils.b.g(d) : com.cxincx.jz.utils.b.d(d);
        if (i10 == 0) {
            return androidx.appcompat.app.f.C("-", strG);
        }
        if (i10 == 1) {
            return androidx.appcompat.app.f.C("+", strG);
        }
        return (i10 != 4 || d <= 0.0d) ? strG : androidx.appcompat.app.f.C("+", strG);
    }

    public static int q(Context context, int i10, int i11, boolean z4) {
        if (i11 == 0 && !z4) {
            if (i10 == 0) {
                return com.cxincx.jz.core.state.d.f9447e ? context.getColor(com.cxincx.jz.R.color.amount_red) : context.getColor(com.cxincx.jz.R.color.amount_green);
            }
            if (i10 == 1) {
                return com.cxincx.jz.core.state.d.f9447e ? context.getColor(com.cxincx.jz.R.color.amount_green) : context.getColor(com.cxincx.jz.R.color.amount_red);
            }
        }
        return com.cxincx.jz.core.util.c.i(context);
    }

    public static String r(Date date) {
        return date.getYear() + "-" + date.getMonth() + "-" + date.getDate();
    }

    public static String s(Date date) {
        int iD = com.cxincx.jz.core.state.d.s().d();
        if (iD != 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(5, iD);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            if (date.getTime() < calendar.getTimeInMillis()) {
                calendar.add(2, -1);
                Date time = calendar.getTime();
                return time.getYear() + "-" + time.getMonth();
            }
        }
        return date.getYear() + "-" + date.getMonth();
    }

    public static boolean w(int i10) {
        return i10 == 0 || i10 == 1 || i10 == 4;
    }

    public static boolean y(int i10) {
        return i10 == 0 || i10 == 1;
    }

    public final void A() {
        if (this.id > 0) {
            B();
            return;
        }
        if (this.from == 4 || this.detailType == 4) {
            B();
            return;
        }
        if (!com.cxincx.jz.core.state.d.b("location", false)) {
            B();
            return;
        }
        this.location.setTarget(new LocationEntity());
        B();
        m3.e eVar = new m3.e(this.location.getTarget());
        if (eVar.f7653b == null) {
            kotlin.reflect.w.x("location entity is null");
            return;
        }
        if (m3.e.f7650h == null || Math.abs(System.currentTimeMillis() - m3.e.f7651i) > WorkRequest.MIN_BACKOFF_MILLIS) {
            if (XXPermissions.isGranted(BaseApplication.f1092a, Permission.ACCESS_COARSE_LOCATION)) {
                com.cxincx.jz.core.util.i.t(new com.cxincx.jz.setting.recycle.j(27, eVar));
                return;
            } else {
                Toaster.show(com.cxincx.jz.R.string.setting_location_fail);
                return;
            }
        }
        j7.c.a("使用缓存定位:" + m3.e.f7650h.c + " " + m3.e.f7650h.d);
        d3.b.b("location", "type", "cache");
        eVar.b(m3.e.f7650h);
    }

    public final void B() {
        ToOne<ItemTypeEntity> toOne;
        int iD;
        int iC;
        ToOne<TypeEntity> toOne2 = this.type;
        if (toOne2 == null || toOne2.isNull() || (toOne = this.itemType) == null || toOne.isNull()) {
            kotlin.reflect.w.x("type is null, can not put");
            return;
        }
        double dH = h();
        this.amountDisplay = com.cxincx.jz.utils.b.a(dH - m());
        this.amountRawDisplay = com.cxincx.jz.utils.b.a(dH);
        try {
            ToOne<AccountBookEntity> toOne3 = this.accountBook;
            if (toOne3 == null || toOne3.getTarget() == null) {
                this.baseCurrencyAmount = this.amount;
                this.baseCurrency = com.cxincx.jz.core.state.d.s().a().currency;
            } else {
                this.baseCurrency = this.accountBook.getTarget().currency;
                this.baseCurrencyAmount = this.amount;
            }
        } catch (Exception unused) {
            this.baseCurrencyAmount = this.amount;
            this.baseCurrency = com.cxincx.jz.core.state.d.s().a().currency;
        }
        if (this.accountAmount == 0.0d || this.accountAmount2 == 0.0d || (((iD = d()) == this.currency && this.accountAmount != this.currencyAmount) || ((iD == this.baseCurrency && this.accountAmount != this.baseCurrencyAmount) || ((com.cxincx.jz.setting.currency.c.i(iD) && this.accountAmount != this.amount) || (((iC = c()) == this.currency && this.accountAmount2 != this.currencyAmount) || ((iC == this.baseCurrency && this.accountAmount2 != this.baseCurrencyAmount) || (com.cxincx.jz.setting.currency.c.i(iC) && this.accountAmount2 != this.amount))))))) {
            kotlin.reflect.w.x("reset account amount");
            this.accountAmount = com.cxincx.jz.setting.currency.c.g(d(), this);
            this.accountAmount2 = com.cxincx.jz.setting.currency.c.g(c(), this);
        }
        try {
            ToOne<ItemTypeEntity> toOne4 = this.itemType;
            if (toOne4 != null && toOne4.getTarget() != null) {
                this.itemTypeName = this.itemType.getTarget().name;
            }
        } catch (Exception e2) {
            kotlin.reflect.w.x(e2.toString());
        }
        try {
            ToOne<TypeEntity> toOne5 = this.type;
            if (toOne5 != null && toOne5.getTarget() != null) {
                this.typeName = this.type.getTarget().name;
            }
        } catch (Exception e5) {
            kotlin.reflect.w.x(e5.toString());
        }
        try {
            ToOne<ShopEntity> toOne6 = this.shop;
            if (toOne6 == null || toOne6.getTarget() == null) {
                this.shopName = null;
            } else {
                this.shopName = this.shop.getTarget().name;
            }
        } catch (Exception e10) {
            kotlin.reflect.w.x(e10.toString());
            this.shopName = null;
        }
        if (k0.a.C(this.tags)) {
            this.tagName = TagEntity.i(this.tags);
        } else {
            this.tagName = null;
        }
        this.lastUpdateTime = System.currentTimeMillis();
        com.cxincx.jz.core.db.h.n(DetailEntity.class).j(this);
        j7.c.a("put detail entity " + this);
    }

    public final void C(double d, int i10) {
        double dA = com.cxincx.jz.core.util.d.A(d);
        this.currencyAmount = dA;
        this.currency = i10;
        this.amount = com.cxincx.jz.setting.currency.c.a(dA, i10);
        this.accountAmount2 = 0.0d;
        this.accountAmount = 0.0d;
    }

    public final void D(double d, int i10) {
        double dA = com.cxincx.jz.core.util.d.A(d);
        this.refundCurrencyAmount = dA;
        this.refundAmount = com.cxincx.jz.setting.currency.c.a(dA, i10);
    }

    public final void E() {
        ArrayList<MemberAmountEntity$Item> arrayList;
        ToMany<MemberEntity> toMany = this.members;
        if (toMany != null && toMany.size() > 1) {
            Iterator<MemberEntity> it = this.members.iterator();
            while (it.hasNext()) {
                if (it.next().isCustomAmount) {
                    MemberAmountEntity$Data memberAmountEntity$Data = new MemberAmountEntity$Data();
                    this.memberAmount = memberAmountEntity$Data;
                    ToMany<MemberEntity> toMany2 = this.members;
                    if (toMany2 == null) {
                        arrayList = new ArrayList<>();
                    } else {
                        ArrayList<MemberAmountEntity$Item> arrayList2 = new ArrayList<>(toMany2.size());
                        for (MemberEntity memberEntity : toMany2) {
                            MemberAmountEntity$Item memberAmountEntity$Item = new MemberAmountEntity$Item();
                            memberAmountEntity$Item.custom = memberEntity.isCustomAmount;
                            memberAmountEntity$Item.amount = memberEntity.amount;
                            memberAmountEntity$Item.memberId = memberEntity.id;
                            arrayList2.add(memberAmountEntity$Item);
                        }
                        arrayList = arrayList2;
                    }
                    memberAmountEntity$Data.data = arrayList;
                    return;
                }
            }
        }
        this.memberAmount = null;
    }
    public final long a() {
        return this.id;
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DetailEntity clone() {
        DetailEntity detailEntity = new DetailEntity();
        detailEntity.id = 0L;
        detailEntity.time = this.time == null ? new Date() : new Date(this.time.getTime());
        detailEntity.detailType = this.detailType;
        ToOne<TypeEntity> toOne = this.type;
        if (toOne != null) {
            detailEntity.type.setTarget(toOne.getTarget());
        }
        ToOne<ItemTypeEntity> toOne2 = this.itemType;
        if (toOne2 != null) {
            detailEntity.itemType.setTarget(toOne2.getTarget());
        }
        ToOne<AccountEntity> toOne3 = this.account;
        if (toOne3 != null) {
            detailEntity.account.setTarget(toOne3.getTarget());
        }
        ToOne<AccountEntity> toOne4 = this.account2;
        if (toOne4 != null) {
            detailEntity.account2.setTarget(toOne4.getTarget());
        }
        detailEntity.amount = this.amount;
        detailEntity.currency = this.currency;
        detailEntity.baseCurrency = this.baseCurrency;
        detailEntity.currencyRate = this.currencyRate;
        detailEntity.baseCurrencyAmount = this.baseCurrencyAmount;
        detailEntity.currencyAmount = this.currencyAmount;
        detailEntity.accountAmount = this.accountAmount;
        detailEntity.accountAmount2 = this.accountAmount2;
        detailEntity.isReimbursement = this.isReimbursement;
        detailEntity.bx = this.bx;
        ToMany<MemberEntity> toMany = this.members;
        if (toMany != null) {
            detailEntity.members.addAll(toMany);
        }
        ToMany<TagEntity> toMany2 = this.tags;
        if (toMany2 != null) {
            detailEntity.tags.addAll(toMany2);
        }
        detailEntity.remark = this.remark;
        ToOne<AccountBookEntity> toOne5 = this.accountBook;
        if (toOne5 != null) {
            detailEntity.accountBook.setTarget(toOne5.getTarget());
        }
        detailEntity.isDelete = this.isDelete;
        detailEntity.amountDisplay = this.amountDisplay;
        detailEntity.amountRawDisplay = this.amountRawDisplay;
        detailEntity.itemTypeName = this.itemTypeName;
        detailEntity.typeName = this.typeName;
        detailEntity.tagName = this.tagName;
        detailEntity.shopName = this.shopName;
        detailEntity.from = this.from;
        detailEntity.cycleId = this.cycleId;
        detailEntity.img = this.img;
        detailEntity.installment = this.installment;
        detailEntity.isPre = this.isPre;
        detailEntity.isNotInclude = this.isNotInclude;
        detailEntity.preferentialAmount = this.preferentialAmount;
        ToOne<ShopEntity> toOne6 = this.shop;
        if (toOne6 != null) {
            detailEntity.shop.setTarget(toOne6.getTarget());
        }
        detailEntity.bxAmount = this.bxAmount;
        detailEntity.bxCurrencyAmount = this.bxCurrencyAmount;
        detailEntity.sameImport = this.sameImport;
        detailEntity.accountParseModel = this.accountParseModel;
        detailEntity.photo = this.photo;
        detailEntity.balanceAmount = this.balanceAmount;
        if (this.borrowDate != null) {
            detailEntity.borrowDate = new Date(this.borrowDate.getTime());
        }
        detailEntity.memberSumAmount = this.memberSumAmount;
        return detailEntity;
    }

    public final int c() {
        com.cxincx.jz.core.db.h.n(DetailEntity.class).a(this);
        ToOne<AccountEntity> toOne = this.account2;
        return (toOne == null || toOne.getTarget() == null) ? com.cxincx.jz.core.state.d.s().a().currency : this.account2.getTarget().currency;
    }

    public final int d() {
        com.cxincx.jz.core.db.h.n(DetailEntity.class).a(this);
        ToOne<AccountEntity> toOne = this.account;
        return (toOne == null || toOne.getTarget() == null) ? com.cxincx.jz.core.state.d.s().a().currency : this.account.getTarget().currency;
    }

    public final String e() {
        ToOne<AccountEntity> toOne;
        if (w(this.detailType)) {
            ToOne<AccountEntity> toOne2 = this.account;
            if (toOne2 == null || toOne2.getTarget() == null) {
                return null;
            }
            return this.account.getTarget().name;
        }
        ToOne<AccountEntity> toOne3 = this.account;
        if (toOne3 == null || toOne3.getTarget() == null || (toOne = this.account2) == null || toOne.getTarget() == null) {
            return null;
        }
        return androidx.appcompat.app.f.n(this.account.getTarget().name, "→", this.account2.getTarget().name);
    }

    public final AccountBookEntity f() {
        if (this.accountBook.getTarget() == null) {
            this.accountBook.setTarget((AccountBookEntity) com.cxincx.jz.core.db.h.n(AccountBookEntity.class).d(1L));
            com.cxincx.jz.core.db.h.n(DetailEntity.class).j(this);
            j7.c.a("getBook create");
        }
        return this.accountBook.getTarget();
    }

    public final double h() {
        return com.cxincx.jz.setting.currency.c.i(this.currency) ? this.amount : this.currencyAmount;
    }

    public final String k() {
        ToOne<DetailLinkEntity> toOne = this.link;
        if (toOne == null || toOne.getTarget() == null || !this.link.getTarget().c()) {
            return "";
        }
        return this.link.getTarget().id + "_" + this.link.getTarget().name;
    }

    public final double l() {
        MemberAmountEntity$Data memberAmountEntity$Data = this.memberAmount;
        if (memberAmountEntity$Data == null || !k0.a.C(memberAmountEntity$Data.data)) {
            return h();
        }
        Iterator<MemberAmountEntity$Item> it = this.memberAmount.data.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += it.next().amount;
        }
        return com.cxincx.jz.core.util.d.A(d);
    }

    public final double m() {
        return com.cxincx.jz.setting.currency.c.i(this.currency) ? this.refundAmount : this.refundCurrencyAmount;
    }

    public final String n() {
        ToOne<ShopEntity> toOne = this.shop;
        if (toOne == null || toOne.getTarget() == null) {
            return null;
        }
        int i10 = this.detailType;
        if (i10 == 0 || i10 == 1) {
            return this.shop.getTarget().name;
        }
        return null;
    }

    public final boolean t() {
        ToOne<ItemTypeEntity> toOne;
        if (this.detailType != 3 || (toOne = this.itemType) == null || toOne.getTarget() == null) {
            return false;
        }
        return "借入".equals(this.itemType.getTarget().name) || "收款".equals(this.itemType.getTarget().name);
    }

    public final String toString() {
        if (this.itemTypeName == null) {
            return com.cxincx.jz.utils.b.b(this.currencyAmount, this.currency);
        }
        return "【" + this.itemTypeName + "】" + com.cxincx.jz.utils.b.b(this.currencyAmount, this.currency);
    }

    public final boolean u() {
        ToOne<ItemTypeEntity> toOne;
        if (this.detailType != 3 || (toOne = this.itemType) == null || toOne.getTarget() == null) {
            return false;
        }
        return "借出".equals(this.itemType.getTarget().name) || "还款".equals(this.itemType.getTarget().name);
    }

    public final boolean v() {
        return this.refundAccountId == -100;
    }

    public final boolean x() {
        int i10 = this.detailType;
        return i10 == 0 || i10 == 1;
    }

    public final void z() {
        this.photo = (DetailPhotoModel) com.cxincx.jz.utils.a.b(DetailPhotoModel.class, this.img);
    }
}
