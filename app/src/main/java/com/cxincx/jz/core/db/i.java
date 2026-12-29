package com.cxincx.jz.core.db;

import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailLinkEntity;
import com.cxincx.jz.entity.ItemTypeAccountMapEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ItemTypeMemberMapEntity;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailEntity f312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f313b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ double d;

    public i(DetailEntity detailEntity, double d, boolean z4, double d7) {
        this.f312a = detailEntity;
        this.f313b = d;
        this.c = z4;
        this.d = d7;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0111  */
    /* JADX WARN: Code duplicated, block: B:25:0x0115  */
    /* JADX WARN: Code duplicated, block: B:31:0x014f  */
    /* JADX WARN: Code duplicated, block: B:32:0x017f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0191  */
    /* JADX WARN: Code duplicated, block: B:37:0x0201  */
    /* JADX WARN: Code duplicated, block: B:38:0x021c  */
    public final void run() {
        double d;
        DetailEntity detailEntity;
        int i10;
        DetailEntity detailEntity2 = this.f312a;
        if (detailEntity2.detailType == 2) {
            double d7 = this.f313b;
            if (!com.cxincx.jz.core.util.d.h(d7, 0.0d)) {
                double dH = detailEntity2.h();
                boolean z4 = this.c;
                if (d7 > 0.0d && !z4) {
                    dH -= d7;
                } else if (d7 < 0.0d && z4) {
                    dH += d7;
                }
                detailEntity2.C(dH, detailEntity2.currency);
                DetailEntity detailEntity3 = new DetailEntity();
                if (d7 > 0.0d) {
                    detailEntity3.detailType = 0;
                    detailEntity3.remark = null;
                    ItemTypeEntity itemTypeEntityL = q.L(0, detailEntity2.accountBook.getTarget().id);
                    detailEntity3.itemType.setTarget(itemTypeEntityL);
                    detailEntity3.type.setTarget(itemTypeEntityL.type.getTarget());
                    detailEntity3.account.setTarget(detailEntity2.account.getTarget());
                } else {
                    detailEntity3.detailType = 1;
                    detailEntity3.remark = null;
                    ItemTypeEntity itemTypeEntityL2 = q.L(1, detailEntity2.accountBook.getTarget().id);
                    detailEntity3.itemType.setTarget(itemTypeEntityL2);
                    detailEntity3.type.setTarget(itemTypeEntityL2.type.getTarget());
                    detailEntity3.account.setTarget(detailEntity2.account2.getTarget());
                }
                detailEntity3.C(Math.abs(d7), detailEntity2.currency);
                detailEntity3.members.addAll(detailEntity2.members);
                detailEntity3.time = new Date(detailEntity2.time.getTime());
                detailEntity3.from = detailEntity2.from;
                detailEntity3.cycleId = detailEntity2.cycleId;
                detailEntity3.installment = detailEntity2.installment;
                detailEntity3.accountBook.setTarget(detailEntity2.accountBook.getTarget());
                detailEntity3.tags.addAll(detailEntity2.tags);
                detailEntity3.currencyRate = -1.0f;
                if (detailEntity2.link.getTarget() == null) {
                    DetailLinkEntity detailLinkEntity = new DetailLinkEntity();
                    detailLinkEntity.name = "转账关联";
                    h.n(DetailLinkEntity.class).j(detailLinkEntity);
                    detailEntity2.link.setTarget(detailLinkEntity);
                    detailEntity3.link.setTarget(detailLinkEntity);
                } else {
                    detailEntity3.link.setTarget(detailEntity2.link.getTarget());
                }
                detailEntity3.A();
            } else if (detailEntity2.detailType == 3) {
                d = this.d;
                if (d >= 0.01d && detailEntity2.itemType.getTarget().g()) {
                    detailEntity = new DetailEntity();
                    detailEntity2.C(detailEntity2.h() - d, detailEntity2.currency);
                    if ("还款".equals(detailEntity2.itemType.getTarget().name)) {
                        detailEntity.detailType = 0;
                        ItemTypeEntity itemTypeEntityG = q.g(0, detailEntity2.accountBook.getTarget().id);
                        detailEntity.itemType.setTarget(itemTypeEntityG);
                        detailEntity.type.setTarget(itemTypeEntityG.type.getTarget());
                        detailEntity.account.setTarget(detailEntity2.account.getTarget());
                    } else if ("收款".equals(detailEntity2.itemType.getTarget().name)) {
                        detailEntity.detailType = 1;
                        ItemTypeEntity itemTypeEntityG2 = q.g(1, detailEntity2.accountBook.getTarget().id);
                        detailEntity.itemType.setTarget(itemTypeEntityG2);
                        detailEntity.type.setTarget(itemTypeEntityG2.type.getTarget());
                        detailEntity.account.setTarget(detailEntity2.account2.getTarget());
                    }
                    detailEntity.C(d, detailEntity2.currency);
                    detailEntity.members.addAll(detailEntity2.members);
                    detailEntity.tags.addAll(detailEntity2.tags);
                    detailEntity.time = new Date(detailEntity2.time.getTime());
                    detailEntity.from = detailEntity2.from;
                    detailEntity.cycleId = detailEntity2.cycleId;
                    detailEntity.accountBook.setTarget(detailEntity2.accountBook.getTarget());
                    detailEntity.currencyRate = -2.0f;
                    if (detailEntity2.link.getTarget() == null) {
                        DetailLinkEntity detailLinkEntity2 = new DetailLinkEntity();
                        detailLinkEntity2.name = "借贷关联";
                        h.n(DetailLinkEntity.class).j(detailLinkEntity2);
                        detailEntity2.link.setTarget(detailLinkEntity2);
                        detailEntity.link.setTarget(detailLinkEntity2);
                    } else {
                        detailEntity.link.setTarget(detailEntity2.link.getTarget());
                    }
                    detailEntity.A();
                }
            }
        } else if (detailEntity2.detailType == 3) {
            d = this.d;
            if (d >= 0.01d) {
                detailEntity = new DetailEntity();
                detailEntity2.C(detailEntity2.h() - d, detailEntity2.currency);
                if ("还款".equals(detailEntity2.itemType.getTarget().name)) {
                    detailEntity.detailType = 0;
                    ItemTypeEntity itemTypeEntityG3 = q.g(0, detailEntity2.accountBook.getTarget().id);
                    detailEntity.itemType.setTarget(itemTypeEntityG3);
                    detailEntity.type.setTarget(itemTypeEntityG3.type.getTarget());
                    detailEntity.account.setTarget(detailEntity2.account.getTarget());
                } else if ("收款".equals(detailEntity2.itemType.getTarget().name)) {
                    detailEntity.detailType = 1;
                    ItemTypeEntity itemTypeEntityG4 = q.g(1, detailEntity2.accountBook.getTarget().id);
                    detailEntity.itemType.setTarget(itemTypeEntityG4);
                    detailEntity.type.setTarget(itemTypeEntityG4.type.getTarget());
                    detailEntity.account.setTarget(detailEntity2.account2.getTarget());
                }
                detailEntity.C(d, detailEntity2.currency);
                detailEntity.members.addAll(detailEntity2.members);
                detailEntity.tags.addAll(detailEntity2.tags);
                detailEntity.time = new Date(detailEntity2.time.getTime());
                detailEntity.from = detailEntity2.from;
                detailEntity.cycleId = detailEntity2.cycleId;
                detailEntity.accountBook.setTarget(detailEntity2.accountBook.getTarget());
                detailEntity.currencyRate = -2.0f;
                if (detailEntity2.link.getTarget() == null) {
                    DetailLinkEntity detailLinkEntity3 = new DetailLinkEntity();
                    detailLinkEntity3.name = "借贷关联";
                    h.n(DetailLinkEntity.class).j(detailLinkEntity3);
                    detailEntity2.link.setTarget(detailLinkEntity3);
                    detailEntity.link.setTarget(detailLinkEntity3);
                } else {
                    detailEntity.link.setTarget(detailEntity2.link.getTarget());
                }
                detailEntity.A();
            }
        }
        if (detailEntity2.h() >= 0.0d) {
            detailEntity2.A();
            ItemTypeEntity target = detailEntity2.itemType.getTarget();
            if (target != null) {
                target.useCount = Math.min(9223372036854775707L, target.useCount + 1);
                h.n(ItemTypeEntity.class).j(target);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Date date = new Date(1 + jCurrentTimeMillis);
            Date date2 = new Date(jCurrentTimeMillis);
            AccountEntity target2 = detailEntity2.account.getTarget();
            if (target2 != null) {
                target2.recentUseData = date;
                h.n(AccountEntity.class).j(target2);
                if (target != null && detailEntity2.from != 3 && ((i10 = detailEntity2.detailType) == 0 || i10 == 1)) {
                    ItemTypeAccountMapEntity itemTypeAccountMapEntity = new ItemTypeAccountMapEntity();
                    itemTypeAccountMapEntity.account.setTarget(target2);
                    itemTypeAccountMapEntity.id = target.id;
                    h.n(ItemTypeAccountMapEntity.class).j(itemTypeAccountMapEntity);
                    ItemTypeMemberMapEntity itemTypeMemberMapEntity = (ItemTypeMemberMapEntity) h.n(ItemTypeMemberMapEntity.class).d(target.id);
                    if (itemTypeMemberMapEntity == null) {
                        itemTypeMemberMapEntity = new ItemTypeMemberMapEntity();
                        itemTypeMemberMapEntity.members.addAll(detailEntity2.members);
                        itemTypeMemberMapEntity.id = target.id;
                    } else {
                        itemTypeMemberMapEntity.members.clear();
                        itemTypeMemberMapEntity.members.addAll(detailEntity2.members);
                    }
                    h.n(ItemTypeMemberMapEntity.class).j(itemTypeMemberMapEntity);
                }
            }
            AccountEntity target3 = detailEntity2.account2.getTarget();
            if (target3 != null) {
                target3.recentUseData = date2;
                h.n(AccountEntity.class).j(target3);
            }
        }
    }
}
