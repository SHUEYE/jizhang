package com.cxincx.jz.core.db;

import android.text.TextUtils;
import com.cxincx.jz.detail.vm.DetailRefundModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.DetailLinkEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.MemberEntity_;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopEntity_;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagEntity_;
import com.cxincx.jz.entity.TagGroupEntity;
import com.cxincx.jz.entity.TagGroupEntity_;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.widget.appwidget.AppWidget;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static ItemTypeEntity a(String str, TypeEntity.ICON icon, String str2, int i10, long j3) {
        int i11;
        long j4;
        TypeEntity typeEntityN = q.N(com.cxincx.jz.core.state.d.s().a().id, i10, str, false);
        if (typeEntityN == null) {
            i11 = i10;
            j4 = j3;
            typeEntityN = new TypeEntity(j4, str, icon, i11);
        } else {
            i11 = i10;
            j4 = j3;
        }
        ItemTypeEntity itemTypeEntity = new ItemTypeEntity(j4, str2, i11);
        itemTypeEntity.type.setTarget(typeEntityN);
        typeEntityN.items.add(itemTypeEntity);
        h.n(ItemTypeEntity.class).j(itemTypeEntity);
        h.n(TypeEntity.class).j(typeEntityN);
        return itemTypeEntity;
    }

    public static MemberEntity b(String str, long j3, String str2) {
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.equal(MemberEntity_.isDelete, true);
        queryBuilderL.equal(MemberEntity_.bookId, j3);
        queryBuilderL.equal(MemberEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        MemberEntity memberEntity = (MemberEntity) queryD.findFirst();
        queryD.close();
        if (memberEntity == null) {
            memberEntity = new MemberEntity(str, j3, str2);
        } else {
            memberEntity.isDelete = false;
            memberEntity.order = System.currentTimeMillis();
            memberEntity.icon = str2;
        }
        h.n(MemberEntity.class).j(memberEntity);
        return memberEntity;
    }

    public static ShopEntity c(String str, long j3, String str2, long j4) {
        if (j4 <= 0) {
            j4 = q.q(j3).id;
        }
        long j9 = j4;
        QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.isDelete, true);
        queryBuilderL.equal(ShopEntity_.bookId, j3);
        queryBuilderL.equal(ShopEntity_.groupId, j9);
        queryBuilderL.equal(ShopEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        ShopEntity shopEntity = (ShopEntity) queryD.findFirst();
        queryD.close();
        if (shopEntity == null) {
            shopEntity = new ShopEntity(str, j3, j9);
        } else {
            shopEntity.isDelete = false;
            shopEntity.order = System.currentTimeMillis();
        }
        shopEntity.icon = str2;
        h.n(ShopEntity.class).j(shopEntity);
        return shopEntity;
    }

    public static TagEntity d(long j3, String str, int i10, long j4) {
        if (j4 <= 0) {
            j4 = q.r(j3).id;
        }
        long j9 = j4;
        QueryBuilder queryBuilderL = h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.isDelete, true);
        queryBuilderL.equal(TagEntity_.bookId, j3);
        queryBuilderL.equal(TagEntity_.groupId, j9);
        queryBuilderL.equal(TagEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        TagEntity tagEntity = (TagEntity) queryD.findFirst();
        queryD.close();
        if (tagEntity == null) {
            tagEntity = new TagEntity(str, j3, i10, j9);
        } else {
            tagEntity.isDelete = false;
            tagEntity.color = i10;
            tagEntity.order = System.currentTimeMillis();
        }
        h.n(TagEntity.class).j(tagEntity);
        return tagEntity;
    }

    public static TagGroupEntity e(long j3, String str) {
        QueryBuilder queryBuilderL = h.n(TagGroupEntity.class).l();
        queryBuilderL.equal(TagGroupEntity_.isDelete, true);
        queryBuilderL.equal(TagGroupEntity_.bookId, j3);
        queryBuilderL.equal(TagGroupEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        TagGroupEntity tagGroupEntity = (TagGroupEntity) queryD.findFirst();
        queryD.close();
        if (tagGroupEntity == null) {
            tagGroupEntity = new TagGroupEntity();
            tagGroupEntity.name = str;
            tagGroupEntity.bookId = j3;
        } else {
            tagGroupEntity.isDelete = false;
            tagGroupEntity.order = System.currentTimeMillis();
        }
        h.n(TagGroupEntity.class).j(tagGroupEntity);
        return tagGroupEntity;
    }

    public static void f(CycleEntity cycleEntity, boolean z4) {
        h.n(CycleEntity.class).p(cycleEntity);
        da.e.b().e(new o4.a());
        if (z4) {
            com.cxincx.jz.core.util.g.a(new k(cycleEntity, 0));
        } else if (cycleEntity.f()) {
            com.cxincx.jz.core.util.g.a(new k(cycleEntity, 1));
        }
    }

    public static void g(DetailEntity detailEntity, boolean z4) {
        if (detailEntity.detailType == 4 && detailEntity.from == 5) {
            DetailEntity detailEntity2 = (DetailEntity) h.n(DetailEntity.class).d(detailEntity.cycleId);
            if (detailEntity2 != null) {
                double dA = com.cxincx.jz.core.util.d.A(detailEntity2.refundAmount - Math.abs(detailEntity.amount));
                detailEntity2.refundAmount = dA;
                if (dA < 0.0d) {
                    detailEntity2.refundAmount = 0.0d;
                }
                h.n(DetailEntity.class).j(detailEntity2);
            }
            h.n(DetailEntity.class).p(detailEntity);
        } else {
            if (detailEntity.isPre) {
                h.n(DetailEntity.class).p(detailEntity);
            } else {
                detailEntity.isDelete = true;
                h.n(DetailEntity.class).j(detailEntity);
            }
            if (detailEntity.x() && detailEntity.refundAmount > 0.0d) {
                List listA = q.A(detailEntity.id, false);
                if (k0.a.C(listA)) {
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        ((DetailEntity) it.next()).isDelete = true;
                    }
                    h.n(DetailEntity.class).k(listA);
                }
            }
        }
        if (z4) {
            da.e eVarB = da.e.b();
            k3.g gVar = new k3.g();
            gVar.f7173a = 2;
            eVarB.e(gVar);
            AppWidget.b();
            com.cxincx.jz.account.vm.b.n(false, detailEntity.account.getTarget());
            com.cxincx.jz.account.vm.b.n(false, detailEntity.account2.getTarget());
        }
    }

    public static void h() {
        da.e.b().e(new k3.g());
        AppWidget.b();
    }

    public static void i(AccountEntity accountEntity, double d) {
        DetailEntity detailEntity = new DetailEntity();
        detailEntity.account.setTarget(accountEntity);
        detailEntity.C(d - accountEntity.balanceCurrency, accountEntity.currency);
        detailEntity.accountBook.setTarget(com.cxincx.jz.core.state.d.s().a());
        detailEntity.detailType = 4;
        detailEntity.itemType.setTarget(h.t(com.cxincx.jz.core.state.d.s().a().id, "余额变更"));
        detailEntity.type.setTarget(h.u(com.cxincx.jz.core.state.d.s().a().id));
        detailEntity.time = new Date();
        detailEntity.A();
    }

    public static void j(DetailEntity detailEntity, double d, boolean z4, double d7, boolean z7) {
        Date date;
        h.I(new i(detailEntity, d, z4, d7));
        double d10 = 0.0d;
        if (detailEntity.h() > 0.0d) {
            List listA = q.A(detailEntity.id, false);
            if (k0.a.C(listA)) {
                h.n(DetailEntity.class).q(listA);
            }
            if (detailEntity.refundAmount > 0.0d && k0.a.C(detailEntity.refundList)) {
                for (DetailRefundModel detailRefundModel : detailEntity.refundList) {
                    DetailEntity detailEntity2 = new DetailEntity();
                    detailEntity2.detailType = 4;
                    detailEntity2.from = 5;
                    detailEntity2.cycleId = detailEntity.id;
                    detailEntity2.account.setTargetId(detailRefundModel.d);
                    detailEntity2.accountBook.setTarget(detailEntity.accountBook.getTarget());
                    detailEntity2.C(detailEntity.detailType == 0 ? detailRefundModel.f1567b : -detailRefundModel.f1567b, detailRefundModel.f1569f);
                    double d11 = detailRefundModel.f1571i;
                    if (d11 > d10) {
                        if (detailEntity.detailType != 0) {
                            d11 = -d11;
                        }
                        detailEntity2.accountAmount = com.cxincx.jz.core.util.d.A(d11);
                        if (com.cxincx.jz.setting.currency.c.i(detailEntity2.d())) {
                            detailEntity2.amount = detailEntity2.accountAmount;
                        }
                        detailEntity2.accountAmount2 = detailEntity2.amount;
                    }
                    detailEntity2.itemType.setTarget(h.t(detailEntity.accountBook.getTarget().id, "退款"));
                    detailEntity2.type.setTarget(h.u(detailEntity.accountBook.getTarget().id));
                    detailEntity2.time = new Date(detailRefundModel.c);
                    if (TextUtils.isEmpty(detailRefundModel.f1568e) || detailRefundModel.f1568e.endsWith("-退款")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(o1.h.w(detailEntity.time.getTime()));
                        detailEntity2.remark = androidx.appcompat.app.f.q(sb, detailEntity.itemTypeName, "-退款");
                    } else {
                        detailEntity2.remark = detailRefundModel.f1568e;
                    }
                    detailEntity2.A();
                    if (detailRefundModel.f1570h > d10) {
                        DetailLinkEntity target = detailEntity.link.getTarget();
                        if (target == null) {
                            target = new DetailLinkEntity();
                            target.name = "退款关联";
                            h.n(DetailLinkEntity.class).j(target);
                            detailEntity.link.setTarget(target);
                            h.n(DetailEntity.class).j(detailEntity);
                        }
                        DetailEntity detailEntity3 = new DetailEntity();
                        detailEntity3.link.setTarget(target);
                        if (detailEntity.detailType == 1) {
                            detailEntity3.detailType = 0;
                        } else {
                            detailEntity3.detailType = 1;
                        }
                        int i10 = detailEntity3.detailType;
                        long j3 = detailEntity.accountBook.getTarget().id;
                        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
                        queryBuilderL.equal(DetailEntity_.detailType, i10);
                        queryBuilderL.equal(DetailEntity_.accountBookId, j3);
                        queryBuilderL.between(DetailEntity_.currencyRate, -4L, -4L);
                        queryBuilderL.order(DetailEntity_.time, 1);
                        queryBuilderL.order(DetailEntity_.id, 1);
                        Query queryD = queryBuilderL.build();
                        DetailEntity detailEntity4 = (DetailEntity) queryD.findFirst();
                        queryD.close();
                        ItemTypeEntity target2 = detailEntity4 != null ? detailEntity4.itemType.getTarget() : null;
                        if (target2 == null) {
                            target2 = i10 == 0 ? q.v("居家", TypeEntity.ICON.Home, "手续费", 0, j3) : q.v("收入", TypeEntity.ICON.Income, "退款返款", 1, j3);
                        }
                        detailEntity3.itemType.setTarget(target2);
                        detailEntity3.type.setTarget(target2.type.getTarget());
                        if (TextUtils.isEmpty(detailRefundModel.f1568e) || detailRefundModel.f1568e.endsWith("-退款")) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(o1.h.w(detailEntity.time.getTime()));
                            detailEntity3.remark = androidx.appcompat.app.f.q(sb2, detailEntity.itemTypeName, "的退款差额");
                        } else {
                            detailEntity3.remark = androidx.appcompat.app.f.q(new StringBuilder(), detailRefundModel.f1568e, "的退款差额");
                        }
                        detailEntity3.C(detailRefundModel.f1570h, detailRefundModel.f1569f);
                        detailEntity3.account.setTargetId(detailRefundModel.d);
                        detailEntity3.members.addAll(detailEntity.members);
                        detailEntity3.time = new Date(detailRefundModel.c);
                        detailEntity3.from = 5;
                        detailEntity3.cycleId = detailEntity.id;
                        detailEntity3.accountBook.setTarget(detailEntity.accountBook.getTarget());
                        detailEntity3.tags.addAll(detailEntity.tags);
                        detailEntity3.shop.setTarget(detailEntity.shop.getTarget());
                        detailEntity3.currencyRate = -4.0f;
                        detailEntity3.A();
                    }
                    d10 = 0.0d;
                }
                if (detailEntity.detailType == 1) {
                    ConfigEntity configEntityS = com.cxincx.jz.core.state.d.s();
                    int i11 = configEntityS.irc + 1;
                    configEntityS.irc = i11;
                    if (i11 <= s5.a.p()) {
                        h.n(ConfigEntity.class).j(configEntityS);
                    }
                }
            }
        }
        if (detailEntity.detailType == 3 && (date = detailEntity.borrowDate) != null) {
            q3.a.b(detailEntity.id, date);
        }
        if (z7) {
            h();
        }
        boolean z10 = !z7;
        com.cxincx.jz.account.vm.b.n(z10, detailEntity.account.getTarget());
        com.cxincx.jz.account.vm.b.n(z10, detailEntity.account2.getTarget());
    }

    public static void k(DetailEntity detailEntity, double d, boolean z4, double d7, boolean z7) {
        if (!k0.a.C(detailEntity.multiAccounts)) {
            j(detailEntity, d, z4, d7, true);
            return;
        }
        ArrayList<DetailEntity> arrayList = new ArrayList();
        DetailLinkEntity target = detailEntity.link.getTarget();
        if (target == null) {
            target = new DetailLinkEntity();
            int i10 = detailEntity.detailType;
            if (i10 == 0) {
                target.name = "组合支付";
            } else if (i10 == 1) {
                target.name = "组合收款";
            } else if (i10 == 3) {
                target.name = "组合" + detailEntity.itemType.getTarget().name;
            } else if (i10 == 2) {
                if ("信用还款".equals(detailEntity.itemType.getTarget().name)) {
                    target.name = "组合还款";
                } else {
                    target.name = "组合转出";
                }
            }
            h.n(DetailLinkEntity.class).j(target);
        }
        int size = detailEntity.multiAccounts.size();
        for (int i11 = 0; i11 < size; i11++) {
            com.cxincx.jz.detail.selector.e eVar = detailEntity.multiAccounts.get(i11);
            DetailEntity detailEntityClone = detailEntity.clone();
            detailEntityClone.link.setTarget(target);
            detailEntityClone.C(eVar.f1487b, detailEntity.currency);
            detailEntityClone.account.setTarget(eVar.f1486a);
            if (i11 > 0) {
                detailEntityClone.preferentialAmount = 0.0d;
            }
            arrayList.add(detailEntityClone);
        }
        boolean z10 = true;
        for (DetailEntity detailEntity2 : arrayList) {
            if (!z10 || detailEntity2.h() < Math.abs(d) || detailEntity2.h() < d7) {
                j(detailEntity2, 0.0d, false, 0.0d, false);
            } else {
                j(detailEntity2, d, z4, d7, false);
                z10 = false;
            }
        }
        if (z7) {
            g(detailEntity, true);
        }
        h();
    }
}
