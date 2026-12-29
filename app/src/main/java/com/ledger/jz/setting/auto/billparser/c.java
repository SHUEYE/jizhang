package com.ledger.jz.setting.auto.billparser;

import android.text.TextUtils;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AutoBookMapEntity;
import com.ledger.jz.entity.AutoBookMapEntity_;
import com.ledger.jz.entity.AutoMemberMapEntity;
import com.ledger.jz.entity.AutoMemberMapEntity_;
import com.ledger.jz.entity.AutoRemarkMapEntity;
import com.ledger.jz.entity.AutoRemarkMapEntity_;
import com.ledger.jz.entity.AutoShopMapEntity;
import com.ledger.jz.entity.AutoShopMapEntity_;
import com.ledger.jz.entity.AutoTagMapEntity;
import com.ledger.jz.entity.AutoTagMapEntity_;
import com.ledger.jz.entity.AutoTypeMapEntity;
import com.ledger.jz.entity.AutoTypeMapEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.setting.auto.b0;
import com.ledger.jz.setting.auto.parser.ParserModel;
import io.objectbox.Cursor;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f33b;

    public /* synthetic */ c(d dVar, int i10) {
        this.f32a = i10;
        this.f33b = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x018d  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bb  */
    public final void run() {
        ToOne<ItemTypeEntity> toOne;
        AutoTypeMapEntity autoTypeMapEntity;
        switch (this.f32a) {
            case 0:
                d dVar = this.f33b;
                ParserModel parserModel = (ParserModel) dVar.c;
                DetailEntity detailEntity = parserModel.entity;
                List<com.ledger.jz.detail.selector.e> list = detailEntity.multiAccounts;
                boolean z4 = dVar.f35b;
                if (list == null) {
                    e.k(e.c(detailEntity, parserModel, z4), parserModel.entity.account.getTarget());
                } else {
                    List<g> list2 = parserModel.multiAccount;
                    if (list2 != null && list2.size() == 2 && com.ledger.jz.core.util.d.z(parserModel.multiAccount.get(0).f40b, parserModel.multiAccount.get(1).f40b)) {
                        for (g gVar : parserModel.multiAccount) {
                            if (!TextUtils.isEmpty(gVar.f39a)) {
                                for (com.ledger.jz.detail.selector.e eVar : parserModel.entity.multiAccounts) {
                                    if (eVar.f1486a != null && com.ledger.jz.core.util.d.h(eVar.f1487b, gVar.f40b)) {
                                        e.k(gVar.f39a, eVar.f1486a);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!DetailEntity.w(parserModel.entity.detailType)) {
                    e.k(e.d(parserModel.entity, parserModel, z4), parserModel.entity.account2.getTarget());
                }
                String str = parserModel.shop;
                DetailEntity detailEntity2 = parserModel.entity;
                if (!TextUtils.isEmpty(str)) {
                    int i10 = detailEntity2.detailType;
                    if (i10 == 0) {
                        if (detailEntity2.accountBook.getTarget().defSpeeding.getTarget() == null || detailEntity2.accountBook.getTarget().defSpeeding.getTarget().id != detailEntity2.itemType.getTarget().id) {
                            DetailEntity detailEntity3 = new DetailEntity();
                            detailEntity3.detailType = detailEntity2.detailType;
                            detailEntity3.time = detailEntity2.time;
                            e.o(str, detailEntity3, z4);
                            toOne = detailEntity3.itemType;
                            if (toOne != null && toOne.getTarget() != null && (detailEntity3.itemType.getTarget().id == detailEntity2.itemType.getTarget().id || (com.ledger.jz.utils.e.d(detailEntity3.itemType.getTarget().name) && com.ledger.jz.utils.e.d(detailEntity2.itemType.getTarget().name)))) {
                                w.E("[auto] no need saveTypeMap");
                            } else {
                                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoTypeMapEntity.class).l();
                                queryBuilderL.equal(AutoTypeMapEntity_.text, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
                                Query queryD = queryBuilderL.build();
                                autoTypeMapEntity = (AutoTypeMapEntity) queryD.findFirst();
                                queryD.close();
                                if (autoTypeMapEntity == null) {
                                    autoTypeMapEntity = new AutoTypeMapEntity(str, detailEntity2.itemType.getTarget());
                                } else {
                                    autoTypeMapEntity.itemType.setTarget(detailEntity2.itemType.getTarget());
                                }
                                j7.c.a("[auto] saveTypeMap");
                                com.ledger.jz.core.db.h.n(AutoTypeMapEntity.class).j(autoTypeMapEntity);
                            }
                        } else {
                            w.E("[auto] use def speeding, no need saveTypeMap");
                        }
                    } else if (i10 == 1 && detailEntity2.accountBook.getTarget().defIncome.getTarget() != null && detailEntity2.accountBook.getTarget().defIncome.getTarget().id == detailEntity2.itemType.getTarget().id) {
                        w.E("[auto] use def income, no need saveTypeMap");
                    } else {
                        DetailEntity detailEntity4 = new DetailEntity();
                        detailEntity4.detailType = detailEntity2.detailType;
                        detailEntity4.time = detailEntity2.time;
                        e.o(str, detailEntity4, z4);
                        toOne = detailEntity4.itemType;
                        if (toOne == null) {
                            QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(AutoTypeMapEntity.class).l();
                            queryBuilderL2.equal(AutoTypeMapEntity_.text, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
                            Query queryD2 = queryBuilderL2.build();
                            autoTypeMapEntity = (AutoTypeMapEntity) queryD2.findFirst();
                            queryD2.close();
                            if (autoTypeMapEntity == null) {
                                autoTypeMapEntity = new AutoTypeMapEntity(str, detailEntity2.itemType.getTarget());
                            } else {
                                autoTypeMapEntity.itemType.setTarget(detailEntity2.itemType.getTarget());
                            }
                            j7.c.a("[auto] saveTypeMap");
                            com.ledger.jz.core.db.h.n(AutoTypeMapEntity.class).j(autoTypeMapEntity);
                        } else {
                            QueryBuilder queryBuilderL3 = com.ledger.jz.core.db.h.n(AutoTypeMapEntity.class).l();
                            queryBuilderL3.equal(AutoTypeMapEntity_.text, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
                            Query queryD3 = queryBuilderL3.build();
                            autoTypeMapEntity = (AutoTypeMapEntity) queryD3.findFirst();
                            queryD3.close();
                            if (autoTypeMapEntity == null) {
                                autoTypeMapEntity = new AutoTypeMapEntity(str, detailEntity2.itemType.getTarget());
                            } else {
                                autoTypeMapEntity.itemType.setTarget(detailEntity2.itemType.getTarget());
                            }
                            j7.c.a("[auto] saveTypeMap");
                            com.ledger.jz.core.db.h.n(AutoTypeMapEntity.class).j(autoTypeMapEntity);
                        }
                    }
                }
                String str2 = parserModel.shop;
                DetailEntity detailEntity5 = parserModel.entity;
                if (!TextUtils.isEmpty(str2)) {
                    if (!TextUtils.equals((String) dVar.d, detailEntity5.remark) && !TextUtils.equals(str2, detailEntity5.remark)) {
                        QueryBuilder queryBuilderL4 = com.ledger.jz.core.db.h.n(AutoRemarkMapEntity.class).l();
                        Property<AutoRemarkMapEntity> property = AutoRemarkMapEntity_.text;
                        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
                        queryBuilderL4.equal(property, str2, stringOrder);
                        queryBuilderL4.equal(AutoRemarkMapEntity_.remark, detailEntity5.remark, stringOrder);
                        Query queryD4 = queryBuilderL4.build();
                        AutoRemarkMapEntity autoRemarkMapEntity = (AutoRemarkMapEntity) queryD4.findFirst();
                        queryD4.close();
                        if (autoRemarkMapEntity == null) {
                            autoRemarkMapEntity = new AutoRemarkMapEntity();
                            autoRemarkMapEntity.text = str2;
                            autoRemarkMapEntity.remark = detailEntity5.remark;
                            j7.c.a("[auto] saveRemarkMap");
                        }
                        autoRemarkMapEntity.useTime = System.currentTimeMillis();
                        com.ledger.jz.core.db.h.n(AutoRemarkMapEntity.class).j(autoRemarkMapEntity);
                        QueryBuilder queryBuilderL5 = com.ledger.jz.core.db.h.n(AutoRemarkMapEntity.class).l();
                        queryBuilderL5.equal(property, str2, stringOrder);
                        queryBuilderL5.order(AutoRemarkMapEntity_.useTime, 0);
                        Query queryD5 = queryBuilderL5.build();
                        long jD = queryD5.count();
                        if (jD > 5) {
                            long[] jArrU = queryD5.findIds(0L, jD - 5);
                            j8.a aVarN = com.ledger.jz.core.db.h.n(AutoRemarkMapEntity.class);
                            if (jArrU != null && jArrU.length != 0) {
                                for (long j3 : jArrU) {
                                    aVarN.o(j3);
                                }
                            }
                        }
                        queryD5.close();
                    }
                }
                String str3 = parserModel.shop;
                AccountBookEntity target = parserModel.entity.accountBook.getTarget();
                if (!com.ledger.jz.core.state.d.I && !TextUtils.isEmpty(str3) && target != null) {
                    QueryBuilder queryBuilderL6 = com.ledger.jz.core.db.h.n(AutoBookMapEntity.class).l();
                    queryBuilderL6.equal(AutoBookMapEntity_.text, str3, QueryBuilder.StringOrder.CASE_SENSITIVE);
                    Query queryD6 = queryBuilderL6.build();
                    AutoBookMapEntity autoBookMapEntity = (AutoBookMapEntity) queryD6.findFirst();
                    queryD6.close();
                    if (autoBookMapEntity == null) {
                        autoBookMapEntity = new AutoBookMapEntity(str3, target);
                    } else if (!target.equals(autoBookMapEntity.book.getTarget())) {
                        autoBookMapEntity.book.setTarget(target);
                    }
                    j7.c.a("[auto] saveBookMap");
                    com.ledger.jz.core.db.h.n(AutoBookMapEntity.class).j(autoBookMapEntity);
                }
                String str4 = parserModel.shop;
                ToMany<TagEntity> toMany = parserModel.entity.tags;
                if (!com.ledger.jz.core.state.d.M && !TextUtils.isEmpty(str4)) {
                    ArrayList arrayList = new ArrayList();
                    if (k0.a.C(toMany)) {
                        for (TagEntity tagEntity : toMany) {
                            if (!"交易渠道".equals(tagEntity.group.getTarget().name)) {
                                arrayList.add(tagEntity);
                            }
                        }
                    }
                    QueryBuilder queryBuilderL7 = com.ledger.jz.core.db.h.n(AutoTagMapEntity.class).l();
                    queryBuilderL7.equal(AutoTagMapEntity_.text, str4, QueryBuilder.StringOrder.CASE_SENSITIVE);
                    Query queryD7 = queryBuilderL7.build();
                    if (k0.a.B(arrayList)) {
                        queryD7.remove();
                        queryD7.close();
                    } else {
                        AutoTagMapEntity autoTagMapEntity = (AutoTagMapEntity) queryD7.findFirst();
                        queryD7.close();
                        if (autoTagMapEntity == null) {
                            autoTagMapEntity = new AutoTagMapEntity();
                            autoTagMapEntity.text = str4;
                        }
                        autoTagMapEntity.tags.clear();
                        autoTagMapEntity.tags.addAll(arrayList);
                        com.ledger.jz.core.db.h.n(AutoTagMapEntity.class).j(autoTagMapEntity);
                    }
                }
                String str5 = parserModel.shop;
                ShopEntity target2 = parserModel.entity.shop.getTarget();
                if (!com.ledger.jz.core.state.d.L && !TextUtils.isEmpty(str5)) {
                    QueryBuilder queryBuilderL8 = com.ledger.jz.core.db.h.n(AutoShopMapEntity.class).l();
                    queryBuilderL8.equal(AutoShopMapEntity_.text, str5, QueryBuilder.StringOrder.CASE_SENSITIVE);
                    Query queryD8 = queryBuilderL8.build();
                    if (target2 == null) {
                        queryD8.remove();
                        queryD8.close();
                    } else {
                        AutoShopMapEntity autoShopMapEntity = (AutoShopMapEntity) queryD8.findFirst();
                        queryD8.close();
                        if (autoShopMapEntity == null) {
                            autoShopMapEntity = new AutoShopMapEntity();
                            autoShopMapEntity.text = str5;
                        }
                        autoShopMapEntity.shop.setTarget(target2);
                        com.ledger.jz.core.db.h.n(AutoShopMapEntity.class).j(autoShopMapEntity);
                    }
                }
                String str6 = parserModel.shop;
                ToMany<MemberEntity> toMany2 = parserModel.entity.members;
                if (com.ledger.jz.core.state.d.K || TextUtils.isEmpty(str6) || !k0.a.C(toMany2)) {
                    return;
                }
                QueryBuilder queryBuilderL9 = com.ledger.jz.core.db.h.n(AutoMemberMapEntity.class).l();
                queryBuilderL9.equal(AutoMemberMapEntity_.text, str6, QueryBuilder.StringOrder.CASE_SENSITIVE);
                Query queryD9 = queryBuilderL9.build();
                if (toMany2.size() == 1 && toMany2.get(0).isDefault) {
                    queryD9.remove();
                    queryD9.close();
                    return;
                }
                AutoMemberMapEntity autoMemberMapEntity = (AutoMemberMapEntity) queryD9.findFirst();
                queryD9.close();
                if (autoMemberMapEntity == null) {
                    autoMemberMapEntity = new AutoMemberMapEntity();
                    autoMemberMapEntity.text = str6;
                }
                autoMemberMapEntity.members.clear();
                autoMemberMapEntity.members.addAll(toMany2);
                com.ledger.jz.core.db.h.n(AutoMemberMapEntity.class).j(autoMemberMapEntity);
                return;
            default:
                ((b0) this.f33b.f36e).run();
                return;
        }
    }
}
