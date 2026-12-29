// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.auto.billparser;

import android.app.Activity;
import com.cxincx.jz.core.db.m;

import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberAmountEntity$Data;
import com.cxincx.jz.entity.MemberAmountEntity$Item;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.MemberEntity_;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagEntity_;
import com.cxincx.jz.setting.auto.b0;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.base.BaseManageViewModel;
import com.cxincx.jz.setting.cycle.vm.CycleDetailModel;
import com.cxincx.jz.setting.cycle.vm.InstallmentDetailViewModel;
import com.cxincx.jz.setting.cycle.vm.InstallmentModel;
import com.cxincx.jz.setting.member.vm.MemberManageViewModel;
import com.cxincx.jz.setting.shop.vm.ShopManageViewModel;
import com.cxincx.jz.setting.tag.vm.TagManageViewModel;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f35b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36e;

    

    public d(ParserModel parserModel, boolean z4, String str, b0 b0Var) {
        this.f34a = 0;
        this.c = parserModel;
        this.f35b = z4;
        this.d = str;
        this.f36e = b0Var;
    }

    public /* synthetic */ d(BaseManageViewModel baseManageViewModel, com.cxincx.jz.setting.base.h hVar, com.cxincx.jz.setting.base.h hVar2, boolean z4, int i10) {
        this.f34a = i10;
        this.f36e = baseManageViewModel;
        this.c = hVar;
        this.d = hVar2;
        this.f35b = z4;
    }

    public d(boolean z4, CycleEntity cycleEntity, boolean[] zArr, boolean[] zArr2) {
        this.f34a = 1;
        this.f35b = z4;
        this.c = cycleEntity;
        this.d = zArr;
        this.f36e = zArr2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.tag.vm.TagManageViewModel.access$000(com.cxincx.jz.setting.tag.vm.TagManageViewModel):long */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.type.vm.TypeManageViewModel.access$000(com.cxincx.jz.setting.type.vm.TypeManageViewModel):long */
    public final void run() {
        boolean[] zArr;
        boolean z4;
        double d;
        String str;
        String str2;
        switch (this.f34a) {
            case 0:
                com.cxincx.jz.core.db.h.I(new c(this, 0));
                ParserModel parserModel = (ParserModel) this.c;
                m.k(parserModel.entity, parserModel.handlingFee, parserModel.outIncludeHandlingFee, parserModel.interest, false);
                if (((b0) this.f36e) != null) {
                    com.cxincx.jz.core.util.i.t(new c(this, 1));
                }
                break;
            case 1:
                CycleEntity cycleEntity = (CycleEntity) this.c;
                boolean z7 = this.f35b;
                long jCurrentTimeMillis = z7 ? cycleEntity.nextCreateTime : System.currentTimeMillis();
                while (true) {
                    boolean zG = cycleEntity.g(jCurrentTimeMillis);
                    zArr = (boolean[]) this.d;
                    if (!zG) {
                        break;
                    }
                    if (zG) {
                        w.E("cycle need execute " + cycleEntity.data);
                        cycleEntity.j();
                        if (cycleEntity.m()) {
                            d3.b.e("cycle data invalid: " + cycleEntity.errorMsg);
                            zArr[0] = true;
                        } else {
                            if (cycleEntity.isPause) {
                                z4 = true;
                                w.K("pause");
                            } else {
                                if (z7) {
                                    cycleEntity.detailEntity.time = new Date();
                                } else {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTime(cycleEntity.detailEntity.time);
                                    Calendar calendar2 = Calendar.getInstance();
                                    calendar2.setTimeInMillis(cycleEntity.nextCreateTime);
                                    if (!cycleEntity.f()) {
                                        calendar2.set(11, calendar.get(11));
                                        calendar2.set(12, calendar.get(12));
                                        calendar2.set(13, 0);
                                        calendar2.set(14, 0);
                                    } else if (cycleEntity.addCount > 0) {
                                        calendar2.set(11, 0);
                                        calendar2.set(12, 0);
                                        calendar2.set(13, 0);
                                        calendar2.set(14, 0);
                                    } else {
                                        calendar2.set(11, calendar.get(11));
                                        calendar2.set(12, calendar.get(12));
                                        calendar2.set(13, calendar.get(13));
                                        calendar2.set(14, calendar.get(14));
                                    }
                                    cycleEntity.detailEntity.time = calendar2.getTime();
                                }
                                DetailEntity detailEntity = cycleEntity.detailEntity;
                                detailEntity.from = 3;
                                detailEntity.cycleId = cycleEntity.id;
                                int i10 = cycleEntity.cycleType;
                                boolean[] zArr2 = (boolean[]) this.f36e;
                                z4 = true;
                                if (i10 == 2) {
                                    detailEntity.installment = cycleEntity.addCount + 1;
                                    ArrayList<InstallmentModel> arrayListGenInstallmentDetail = InstallmentDetailViewModel.genInstallmentDetail(cycleEntity);
                                    if (arrayListGenInstallmentDetail != null && cycleEntity.addCount < arrayListGenInstallmentDetail.size()) {
                                        InstallmentModel installmentModel = arrayListGenInstallmentDetail.get(cycleEntity.addCount);
                                        if (com.cxincx.jz.core.util.d.A(installmentModel.k()) > 0.0d) {
                                            cycleEntity.detailEntity.C(-installmentModel.k(), cycleEntity.detailEntity.currency);
                                            DetailEntity detailEntity2 = cycleEntity.detailEntity;
                                            detailEntity2.accountAmount2 = 0.0d;
                                            detailEntity2.accountAmount = 0.0d;
                                            StringBuilder sb = new StringBuilder("[分期");
                                            sb.append(cycleEntity.detailEntity.installment);
                                            sb.append("/");
                                            detailEntity2.remark = androidx.appcompat.app.f.p(sb, "] 账单分期本金入账", cycleEntity.executeCount);
                                            cycleEntity.detailEntity.A();
                                            zArr2[0] = true;
                                        }
                                        double dA = com.cxincx.jz.core.util.d.A(installmentModel.l());
                                        if (dA > 0.0d) {
                                            StringBuilder sb2 = new StringBuilder("[分期");
                                            sb2.append(cycleEntity.detailEntity.installment);
                                            sb2.append("/");
                                            com.cxincx.jz.setting.cycle.m.x(dA, androidx.appcompat.app.f.p(sb2, "] 账单分期手续费入账", cycleEntity.executeCount), cycleEntity.detailEntity, false);
                                            zArr2[0] = true;
                                        }
                                    }
                                } else {
                                    if (i10 == 1) {
                                        detailEntity.installment = cycleEntity.addCount + 1;
                                        ArrayList<InstallmentModel> arrayListGenInstallmentDetail2 = InstallmentDetailViewModel.genInstallmentDetail(cycleEntity);
                                        if (arrayListGenInstallmentDetail2 != null && cycleEntity.addCount < arrayListGenInstallmentDetail2.size()) {
                                            InstallmentModel installmentModel2 = arrayListGenInstallmentDetail2.get(cycleEntity.addCount);
                                            double dA2 = com.cxincx.jz.core.util.d.A(installmentModel2.k());
                                            if (dA2 > 0.0d) {
                                                DetailEntity detailEntity3 = cycleEntity.detailEntity;
                                                detailEntity3.C(dA2, detailEntity3.currency);
                                                DetailEntity detailEntity4 = cycleEntity.detailEntity;
                                                detailEntity4.accountAmount2 = 0.0d;
                                                detailEntity4.accountAmount = 0.0d;
                                                StringBuilder sb3 = new StringBuilder("[分期");
                                                sb3.append(cycleEntity.detailEntity.installment);
                                                sb3.append("/");
                                                String strP = androidx.appcompat.app.f.p(sb3, "] 消费分期本金入账", cycleEntity.executeCount);
                                                DetailEntity detailEntity5 = cycleEntity.detailEntity;
                                                if (detailEntity5.remark == null) {
                                                    detailEntity5.remark = strP;
                                                } else {
                                                    StringBuilder sbW = androidx.appcompat.app.f.w(strP, " ");
                                                    sbW.append(cycleEntity.detailEntity.remark);
                                                    detailEntity5.remark = sbW.toString();
                                                }
                                                DetailEntity detailEntity6 = cycleEntity.detailEntity;
                                                if (detailEntity6.installment > 1) {
                                                    detailEntity6.preferentialAmount = 0.0d;
                                                }
                                                str2 = "[分期";
                                                str = "/";
                                                d = 0.0d;
                                                m.j(detailEntity6, 0.0d, false, 0.0d, false);
                                                zArr2[0] = true;
                                            } else {
                                                d = 0.0d;
                                                str = "/";
                                                str2 = "[分期";
                                            }
                                            double dA3 = com.cxincx.jz.core.util.d.A(installmentModel2.l());
                                            if (dA3 > d) {
                                                StringBuilder sb4 = new StringBuilder(str2);
                                                sb4.append(cycleEntity.detailEntity.installment);
                                                sb4.append(str);
                                                com.cxincx.jz.setting.cycle.m.x(dA3, androidx.appcompat.app.f.p(sb4, "] 消费分期手续费入账", cycleEntity.executeCount), cycleEntity.detailEntity, true);
                                                zArr2[0] = true;
                                            }
                                        }
                                    } else if (i10 == 3) {
                                        Date date = new Date(cycleEntity.nextCreateTime);
                                        AccountEntity target = cycleEntity.detailEntity.account.getTarget();
                                        target.f(com.cxincx.jz.core.db.h.n(DetailEntity.class), null, date, false);
                                        double dA4 = com.cxincx.jz.core.util.d.A(cycleEntity.detailEntity.h() - target.balanceCurrency);
                                        if (dA4 != 0.0d) {
                                            DetailEntity detailEntity7 = cycleEntity.detailEntity;
                                            detailEntity7.time = date;
                                            detailEntity7.remark = "余额自动重置";
                                            detailEntity7.C(dA4, target.currency);
                                            cycleEntity.detailEntity.A();
                                            zArr2[0] = true;
                                        }
                                    } else {
                                        detailEntity.installment = 0;
                                        detailEntity.C(detailEntity.currencyAmount, detailEntity.currency);
                                        DetailEntity detailEntity8 = cycleEntity.detailEntity;
                                        detailEntity8.accountAmount2 = 0.0d;
                                        detailEntity8.accountAmount = 0.0d;
                                        CycleDetailModel cycleDetailModel = cycleEntity.cycleDetailModel;
                                        m.j(detailEntity8, cycleDetailModel.f2207n, cycleDetailModel.f2208o, cycleDetailModel.f2211r, false);
                                        z4 = true;
                                        zArr2[0] = true;
                                    }
                                    z4 = true;
                                }
                                w.E("add new detail finish");
                                cycleEntity.addCount++;
                            }
                            cycleEntity.l();
                            zArr[0] = z4;
                        }
                    }
                }
                if (zArr[0]) {
                    com.cxincx.jz.core.db.h.n(CycleEntity.class).j(cycleEntity);
                }
                break;
            case 2:
                QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
                Property<DetailEntity> property = DetailEntity_.accountBookId;
                ShopManageViewModel shopManageViewModel = (ShopManageViewModel) this.f36e;
                queryBuilderL.equal(property, ((BaseManageViewModel) shopManageViewModel).mBookId);
                Property<DetailEntity> property2 = DetailEntity_.shopId;
                ShopEntity shopEntity = (ShopEntity) this.c;
                queryBuilderL.equal(property2, shopEntity.id);
                Query queryD = queryBuilderL.build();
                List<DetailEntity> listR = queryD.find();
                queryD.close();
                if (k0.a.C(listR)) {
                    for (DetailEntity detailEntity9 : listR) {
                        ToOne<ShopEntity> toOne = detailEntity9.shop;
                        ShopEntity shopEntity2 = (ShopEntity) this.d;
                        toOne.setTarget(shopEntity2);
                        detailEntity9.shopName = shopEntity2.name;
                    }
                    com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR);
                }
                if (this.f35b) {
                    shopManageViewModel.deleteTag(shopEntity);
                }
                break;
            case 3:
                QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
                Property<DetailEntity> property3 = DetailEntity_.accountBookId;
                TagManageViewModel tagManageViewModel = (TagManageViewModel) this.f36e;
                queryBuilderL2.equal(property3, ((BaseManageViewModel) tagManageViewModel).mBookId);
                QueryBuilder queryBuilderB = queryBuilderL2.link(DetailEntity_.tags);
                Property<TagEntity> property4 = TagEntity_.id;
                TagEntity tagEntity = (TagEntity) this.c;
                queryBuilderB.equal(property4, tagEntity.id);
                Query queryD2 = queryBuilderL2.build();
                List<DetailEntity> listR2 = queryD2.find();
                queryD2.close();
                if (k0.a.C(listR2)) {
                    for (DetailEntity detailEntity10 : listR2) {
                        ToMany<TagEntity> toMany = detailEntity10.tags;
                        for (int i11 = 0; i11 < toMany.size(); i11++) {
                            if (toMany.get(i11).id == tagEntity.id) {
                                detailEntity10.tags.set(i11, (TagEntity) this.d);
                                detailEntity10.tagName = TagEntity.i(toMany);
                                break;
                            }
                        }
                    }
                    com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR2);
                }
                if (this.f35b) {
                    tagManageViewModel.deleteTag(tagEntity);
                }
                break;
            case 4:
                QueryBuilder queryBuilderL3 = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
                Property<DetailEntity> property5 = DetailEntity_.accountBookId;
                TypeManageViewModel typeManageViewModel = (TypeManageViewModel) this.f36e;
                queryBuilderL3.equal(property5, ((BaseManageViewModel) typeManageViewModel).mBookId);
                Property<DetailEntity> property6 = DetailEntity_.itemTypeId;
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) this.c;
                queryBuilderL3.equal(property6, itemTypeEntity.id);
                Query queryD3 = queryBuilderL3.build();
                List<DetailEntity> listR3 = queryD3.find();
                queryD3.close();
                if (k0.a.C(listR3)) {
                    StringBuilder sb5 = new StringBuilder("move detail ");
                    sb5.append(itemTypeEntity.name);
                    sb5.append(" ");
                    sb5.append(itemTypeEntity.id);
                    sb5.append(" to ");
                    ItemTypeEntity itemTypeEntity2 = (ItemTypeEntity) this.d;
                    sb5.append(itemTypeEntity2.id);
                    j7.c.a(sb5.toString());
                    for (DetailEntity detailEntity11 : listR3) {
                        detailEntity11.itemType.setTarget(itemTypeEntity2);
                        detailEntity11.type.setTarget(itemTypeEntity2.type.getTarget());
                        detailEntity11.typeName = detailEntity11.type.getTarget().name;
                        detailEntity11.itemTypeName = detailEntity11.itemType.getTarget().name;
                    }
                    com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR3);
                }
                if (this.f35b) {
                    typeManageViewModel.deleteItemType(itemTypeEntity);
                }
                break;
            case 5:
                break;
            default:
                QueryBuilder queryBuilderL4 = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
                Property<DetailEntity> property7 = DetailEntity_.accountBookId;
                MemberManageViewModel memberManageViewModel = (MemberManageViewModel) this.f36e;
                queryBuilderL4.equal(property7, ((BaseManageViewModel) memberManageViewModel).mBookId);
                QueryBuilder queryBuilderB2 = queryBuilderL4.link(DetailEntity_.members);
                Property<MemberEntity> property8 = MemberEntity_.id;
                MemberEntity memberEntity = (MemberEntity) this.c;
                queryBuilderB2.equal(property8, memberEntity.id);
                Query queryD4 = queryBuilderL4.build();
                List<DetailEntity> listR4 = queryD4.find();
                queryD4.close();
                if (k0.a.C(listR4)) {
                    for (DetailEntity detailEntity12 : listR4) {
                        ToMany<MemberEntity> toMany2 = detailEntity12.members;
                        for (int i12 = 0; i12 < toMany2.size(); i12++) {
                            if (toMany2.get(i12).id == memberEntity.id) {
                                ToMany<MemberEntity> toMany3 = detailEntity12.members;
                                MemberEntity memberEntity2 = (MemberEntity) this.d;
                                toMany3.set(i12, memberEntity2);
                                MemberAmountEntity$Data memberAmountEntity$Data = detailEntity12.memberAmount;
                                if (memberAmountEntity$Data != null && k0.a.C(memberAmountEntity$Data.data)) {
                                    ArrayList<MemberAmountEntity$Item> arrayList = detailEntity12.memberAmount.data;
                                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                                        MemberAmountEntity$Item memberAmountEntity$Item = arrayList.get(i13);
                                        if (memberAmountEntity$Item.memberId == memberEntity.id) {
                                            Iterator<MemberAmountEntity$Item> it = arrayList.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (it.next().memberId == memberEntity2.id) {
                                                        detailEntity12.memberAmount = null;
                                                        break;
                                                    }
                                                } else {
                                                    memberAmountEntity$Item.memberId = memberEntity2.id;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                    com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR4);
                }
                if (this.f35b) {
                    memberManageViewModel.deleteType(memberEntity);
                }
                break;
        }
    }
}
