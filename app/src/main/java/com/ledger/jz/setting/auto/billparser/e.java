package com.ledger.jz.setting.auto.billparser;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.q;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.AutoAccountMapEntity;
import com.ledger.jz.entity.AutoAccountMapEntity_;
import com.ledger.jz.entity.AutoMemberMapEntity;
import com.ledger.jz.entity.AutoMemberMapEntity_;
import com.ledger.jz.entity.AutoShopMapEntity;
import com.ledger.jz.entity.AutoShopMapEntity_;
import com.ledger.jz.entity.AutoTagMapEntity;
import com.ledger.jz.entity.AutoTagMapEntity_;
import com.ledger.jz.entity.AutoTypeMapEntity;
import com.ledger.jz.entity.AutoTypeMapEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.setting.auto.parser.AutoParserConfig;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.ledger.jz.setting.cycle.m;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static AutoParserConfig f37b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38a = false;

    public static void a(DetailEntity detailEntity, String str) {
        if (TextUtils.isEmpty(detailEntity.remark)) {
            detailEntity.remark = str;
            return;
        }
        StringBuilder sbW = androidx.appcompat.app.f.w(str, "-");
        sbW.append(detailEntity.remark);
        detailEntity.remark = sbW.toString();
    }

    public static String c(DetailEntity detailEntity, ParserModel parserModel, boolean z4) {
        String str;
        int i10 = detailEntity.detailType;
        if (i10 == 3 && (parserModel.account == null || parserModel.account2 == null)) {
            if (detailEntity.t()) {
                return null;
            }
            String str2 = parserModel.account;
            return str2 != null ? str2 : parserModel.account2;
        }
        if (i10 == 2 && ((str = parserModel.account) == null || parserModel.account2 == null)) {
            if (z4) {
                return null;
            }
            return str != null ? str : parserModel.account2;
        }
        if (i10 == 0) {
            return (!TextUtils.isEmpty(parserModel.account) || TextUtils.isEmpty(parserModel.account2)) ? parserModel.account : parserModel.account2;
        }
        if (i10 == 1 && !TextUtils.isEmpty(parserModel.account2)) {
            return parserModel.account2;
        }
        return parserModel.account;
    }

    public static String d(DetailEntity detailEntity, ParserModel parserModel, boolean z4) {
        String str;
        int i10 = detailEntity.detailType;
        if (i10 == 3 && (parserModel.account == null || parserModel.account2 == null)) {
            if (!detailEntity.t()) {
                return null;
            }
            String str2 = parserModel.account;
            return str2 != null ? str2 : parserModel.account2;
        }
        if (i10 != 2 || ((str = parserModel.account) != null && parserModel.account2 != null)) {
            return parserModel.account2;
        }
        if (z4) {
            return str != null ? str : parserModel.account2;
        }
        return null;
    }

    public static AccountEntity e(long j3, String str, boolean z4) {
        ToOne<AccountEntity> toOne;
        AccountEntity target;
        List<Long> list;
        AccountEntity accountEntity = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoAccountMapEntity.class).l();
        Property<AutoAccountMapEntity> property = AutoAccountMapEntity_.text;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        queryBuilderL.equal(property, str, stringOrder);
        Query queryD = queryBuilderL.build();
        AutoAccountMapEntity autoAccountMapEntity = (AutoAccountMapEntity) queryD.findFirst();
        queryD.close();
        if (autoAccountMapEntity != null && (toOne = autoAccountMapEntity.account) != null && toOne.getTarget() != null && !autoAccountMapEntity.account.getTarget().isDelete && (((z4 && autoAccountMapEntity.account.getTarget().type == 7) || (!z4 && autoAccountMapEntity.account.getTarget().type != 7)) && ((list = (target = autoAccountMapEntity.account.getTarget()).books) == null || list.contains(Long.valueOf(j3))))) {
            accountEntity = target;
        }
        if (accountEntity != null) {
            return accountEntity;
        }
        QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
        Property<AccountEntity> property2 = AccountEntity_.isDelete;
        queryBuilderL2.equal(property2, false);
        Property<AccountEntity> property3 = AccountEntity_.name;
        queryBuilderL2.equal(property3, str, stringOrder);
        q.a(queryBuilderL2, j3);
        if (z4) {
            queryBuilderL2.equal(AccountEntity_.type, 7L);
        } else {
            queryBuilderL2.notEqual(AccountEntity_.type, 7L);
        }
        Query queryD2 = queryBuilderL2.build();
        AccountEntity accountEntity2 = (AccountEntity) queryD2.findFirst();
        if (accountEntity2 == null) {
            String strB = com.ledger.jz.utils.e.b(str);
            if (!str.equals(strB)) {
                queryD2.setParameter(property3, strB);
                accountEntity2 = (AccountEntity) queryD2.findFirst();
            }
        }
        queryD2.close();
        if (accountEntity2 == null) {
            QueryBuilder queryBuilderL3 = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
            queryBuilderL3.equal(property2, false);
            q.a(queryBuilderL3, j3);
            if (z4) {
                queryBuilderL3.equal(AccountEntity_.type, 7L);
            } else {
                queryBuilderL3.notEqual(AccountEntity_.type, 7L);
            }
            Query queryD3 = queryBuilderL3.build();
            List<AccountEntity> listR = queryD3.find();
            queryD3.close();
            if (k0.a.C(listR)) {
                for (AccountEntity accountEntity3 : listR) {
                    if (str.contains(accountEntity3.name)) {
                        return accountEntity3;
                    }
                }
            }
        }
        return accountEntity2;
    }

    public static Date f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Date dateL = TextUtils.isEmpty(str2) ? null : o1.h.l(str, str2);
        return dateL == null ? new Date(m.l(0L, str)) : dateL;
    }

    public static boolean g(ArrayList arrayList) {
        if (arrayList != null && arrayList.size() >= 4) {
            boolean z4 = "支出".equals(arrayList.get(1)) && "收入".equals(arrayList.get(2)) && "保存".equals(arrayList.get(arrayList.size() - 1));
            boolean z7 = "记账".equals(arrayList.get(0)) && "该账单已添加".equals(arrayList.get(1));
            if (z4 || z7) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(String str, String str2, ArrayList arrayList) {
        return "com.unionpay.activity.UPActivityMain".equals(str2) || ("com.unionpay".equals(str) && arrayList != null && arrayList.size() > 2 && "账单".equals(arrayList.get(0)) && "全部".equals(arrayList.get(1))) || "com.alipay.mobile.bill.list.ui.BillMainListActivity".equals(str2) || "com.tencent.mm.ui.LauncherUI".equals(str2) || "com.eg.android.AlipayGphone.AlipayLogin".equals(str2) || "com.jd.jrapp.bm.mainbox.main.MainActivity".equals(str2) || "com.sankuai.waimai.business.page.homepage.MainActivity".equals(str2) || "com.meituan.android.pt.homepage.activity.MainActivity".equals(str2) || "com.xunmeng.pinduoduo.ui.activity.HomeActivity".equals(str2) || "com.ss.android.ugc.aweme.wallet.ui.WalletActivity".equals(str2) || "com.ss.android.ugc.aweme.main.MainActivity".equals(str2) || "com.ss.android.ugc.live.main.MainActivity".equals(str2) || "com.ss.android.ugc.live.wallet.ui.WalletAndDiamondActivity".equals(str2) || "com.taobao.tao.TBMainActivity".equals(str2) || "cn.gov.pbc.dcep.main.activity.MainActivity".equals(str2) || "com.alipay.mobile.quinox.LauncherActivity".equals(str2) || "com.ss.android.ugc.aweme.splash.SplashActivity".equals(str2) || (("com.tencent.mm".equals(str) && k0.a.q("浮窗", arrayList) && k0.a.q("搜索", arrayList)) || (("com.tmall.wireless.maintab.module.TMMainTabActivity".equals(str2) && k0.a.C(arrayList) && !((String) arrayList.get(0)).equals("购物车")) || (("com.eg.android.AlipayGphone".equals(str) && k0.a.w("扫一扫", arrayList) && k0.a.w("收付款", arrayList)) || ("com.eg.android.AlipayGphone".equals(str) && k0.a.w("发红包", arrayList) && k0.a.w("向TA转账", arrayList)))));
    }

    public static boolean j(double d) {
        if (d == 0.0d) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(12, -1);
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.from, 2L);
        queryBuilderL.between(DetailEntity_.amount, d - 2.0d, 0.001d + d);
        queryBuilderL.greater(DetailEntity_.time, calendar.getTime());
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD > 0;
    }

    public static void k(String str, AccountEntity accountEntity) {
        if (TextUtils.isEmpty(str) || accountEntity == null) {
            return;
        }
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoAccountMapEntity.class).l();
        queryBuilderL.equal(AutoAccountMapEntity_.text, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        AutoAccountMapEntity autoAccountMapEntity = (AutoAccountMapEntity) queryD.findFirst();
        queryD.close();
        if (autoAccountMapEntity == null) {
            autoAccountMapEntity = new AutoAccountMapEntity(str, accountEntity);
        } else if (accountEntity.equals(autoAccountMapEntity.account.getTarget())) {
            return;
        } else {
            autoAccountMapEntity.account.setTarget(accountEntity);
        }
        StringBuilder sbX = androidx.appcompat.app.f.x("[auto] saveAccountMap ", str, " - ");
        sbX.append(accountEntity.name);
        j7.c.a(sbX.toString());
        com.ledger.jz.core.db.h.n(AutoAccountMapEntity.class).j(autoAccountMapEntity);
    }

    public static void l(ParserModel parserModel, DetailEntity detailEntity, boolean z4, MutableLiveData mutableLiveData) {
        List<g> list = parserModel.multiAccount;
        if (list == null || list.size() <= 1) {
            String strC = c(detailEntity, parserModel, z4);
            ToOne<AccountEntity> toOne = detailEntity.account;
            AccountEntity accountEntityE = e(detailEntity.accountBook.getTarget().id, strC, detailEntity.t());
            if (accountEntityE != null) {
                toOne.setTarget(accountEntityE);
            }
        } else {
            ArrayList arrayList = new ArrayList(parserModel.multiAccount.size());
            for (g gVar : parserModel.multiAccount) {
                AccountEntity accountEntityE2 = e(detailEntity.accountBook.getTarget().id, gVar.f39a, detailEntity.t());
                if (accountEntityE2 != null) {
                    arrayList.add(new com.ledger.jz.detail.selector.e(accountEntityE2, gVar.f40b));
                }
                mutableLiveData.setValue(arrayList);
            }
        }
        String strD = d(detailEntity, parserModel, z4);
        ToOne<AccountEntity> toOne2 = detailEntity.account2;
        AccountEntity accountEntityE3 = e(detailEntity.accountBook.getTarget().id, strD, detailEntity.u());
        if (accountEntityE3 != null) {
            toOne2.setTarget(accountEntityE3);
        }
    }

    public static void n(DetailEntity detailEntity) {
        if (detailEntity.detailType == 0) {
            ItemTypeEntity target = detailEntity.itemType.getTarget();
            if (com.ledger.jz.utils.e.d(target.name)) {
                String strA = com.ledger.jz.utils.e.a(detailEntity.time);
                if (target.name.equals(strA)) {
                    return;
                }
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(ItemTypeEntity.class).l();
                queryBuilderL.equal(ItemTypeEntity_.detailType, 0L);
                queryBuilderL.equal(ItemTypeEntity_.name, strA, QueryBuilder.StringOrder.CASE_SENSITIVE);
                queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
                long j3 = detailEntity.accountBook.getTarget() == null ? com.ledger.jz.core.state.d.s().a().id : detailEntity.accountBook.getTarget().id;
                if (j3 > 1) {
                    queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
                } else {
                    Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
                    androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
                }
                Query queryD = queryBuilderL.build();
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) queryD.findFirst();
                queryD.close();
                if (itemTypeEntity != null) {
                    w.E("[auto] update eat type");
                    detailEntity.itemType.setTarget(itemTypeEntity);
                    detailEntity.type.setTarget(itemTypeEntity.type.getTarget());
                }
            }
        }
    }

    public static void o(String str, DetailEntity detailEntity, boolean z4) {
        ToOne<ItemTypeEntity> toOne;
        ItemTypeEntity target;
        if (TextUtils.isEmpty(str)) {
            s(detailEntity);
            return;
        }
        long j3 = detailEntity.accountBook.getTarget() == null ? com.ledger.jz.core.state.d.s().a().id : detailEntity.accountBook.getTarget().id;
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoTypeMapEntity.class).l();
        Property<AutoTypeMapEntity> property = AutoTypeMapEntity_.text;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        queryBuilderL.equal(property, str, stringOrder);
        Query queryD = queryBuilderL.build();
        AutoTypeMapEntity autoTypeMapEntity = (AutoTypeMapEntity) queryD.findFirst();
        queryD.close();
        if (autoTypeMapEntity != null && (toOne = autoTypeMapEntity.itemType) != null && (target = toOne.getTarget()) != null && !target.isDelete && target.detailType == detailEntity.detailType && target.bookId == j3) {
            detailEntity.itemType.setTarget(target);
            detailEntity.type.setTarget(target.type.getTarget());
            return;
        }
        String strC = com.ledger.jz.utils.e.c(str, detailEntity.detailType, z4, detailEntity.time);
        if (strC != null) {
            QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(ItemTypeEntity.class).l();
            queryBuilderL2.contains(ItemTypeEntity_.name, strC, stringOrder);
            queryBuilderL2.equal(ItemTypeEntity_.detailType, detailEntity.detailType);
            queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
            if (j3 > 1) {
                queryBuilderL2.equal(ItemTypeEntity_.bookId, j3);
            } else {
                Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL2, property2, j3, property2);
            }
            Query queryD2 = queryBuilderL2.build();
            ItemTypeEntity itemTypeEntity = (ItemTypeEntity) queryD2.findFirst();
            queryD2.close();
            if (itemTypeEntity != null) {
                detailEntity.itemType.setTarget(itemTypeEntity);
                detailEntity.type.setTarget(itemTypeEntity.type.getTarget());
                return;
            }
        }
        QueryBuilder queryBuilderL3 = com.ledger.jz.core.db.h.n(ItemTypeEntity.class).l();
        queryBuilderL3.equal(ItemTypeEntity_.detailType, detailEntity.detailType);
        queryBuilderL3.equal(ItemTypeEntity_.isDelete, false);
        if (j3 > 1) {
            queryBuilderL3.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property3 = ItemTypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL3, property3, j3, property3);
        }
        Query queryD3 = queryBuilderL3.build();
        List<ItemTypeEntity> listR = queryD3.find();
        queryD3.close();
        if (k0.a.C(listR)) {
            for (ItemTypeEntity itemTypeEntity2 : listR) {
                if (str.contains(itemTypeEntity2.name)) {
                    detailEntity.itemType.setTarget(itemTypeEntity2);
                    detailEntity.type.setTarget(itemTypeEntity2.type.getTarget());
                    return;
                }
            }
        }
        s(detailEntity);
    }

    public static void p(DetailEntity detailEntity, String str) {
        ToMany<MemberEntity> toMany;
        if (com.ledger.jz.core.state.d.K || com.ledger.jz.core.state.d.s().g(2).hide || com.ledger.jz.core.state.d.V != 0 || TextUtils.isEmpty(str)) {
            return;
        }
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoMemberMapEntity.class).l();
        queryBuilderL.equal(AutoMemberMapEntity_.text, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        AutoMemberMapEntity autoMemberMapEntity = (AutoMemberMapEntity) queryD.findFirst();
        queryD.close();
        if (autoMemberMapEntity == null || (toMany = autoMemberMapEntity.members) == null || toMany.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (MemberEntity memberEntity : autoMemberMapEntity.members) {
            if (memberEntity != null && !memberEntity.isDelete && memberEntity.bookId == detailEntity.accountBook.getTarget().id) {
                arrayList.add(memberEntity);
            }
        }
        if (arrayList.size() > 0) {
            detailEntity.members.clear();
            detailEntity.members.addAll(arrayList);
        }
    }

    public static void q(DetailEntity detailEntity, String str) {
        if (com.ledger.jz.core.state.d.L || com.ledger.jz.core.state.d.s().g(4).hide || com.ledger.jz.core.state.d.U != 0 || TextUtils.isEmpty(str)) {
            return;
        }
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoShopMapEntity.class).l();
        queryBuilderL.equal(AutoShopMapEntity_.text, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        AutoShopMapEntity autoShopMapEntity = (AutoShopMapEntity) queryD.findFirst();
        queryD.close();
        if (autoShopMapEntity == null || autoShopMapEntity.shop.getTarget() == null || autoShopMapEntity.shop.getTarget().bookId != detailEntity.accountBook.getTarget().id || autoShopMapEntity.shop.getTarget().isDelete) {
            return;
        }
        detailEntity.shop.setTarget(autoShopMapEntity.shop.getTarget());
    }

    public static void r(DetailEntity detailEntity, String str, String str2) {
        ToMany<TagEntity> toMany;
        if (com.ledger.jz.core.state.d.M || com.ledger.jz.core.state.d.s().g(3).hide) {
            return;
        }
        long j3 = detailEntity.accountBook.getTarget().id;
        if (com.ledger.jz.core.state.d.N && !TextUtils.isEmpty(str)) {
            TagGroupEntity tagGroupEntityI = q.I(j3, "交易渠道", false);
            if (tagGroupEntityI == null) {
                tagGroupEntityI = com.ledger.jz.core.db.m.e(j3, "交易渠道");
            } else if (tagGroupEntityI.isDelete) {
                tagGroupEntityI.isDelete = false;
                com.ledger.jz.core.db.h.n(TagGroupEntity.class).j(tagGroupEntityI);
            }
            detailEntity.tags.add(q.J(j3, tagGroupEntityI.id, str));
        }
        if (com.ledger.jz.core.state.d.T != 0 || TextUtils.isEmpty(str2)) {
            return;
        }
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoTagMapEntity.class).l();
        queryBuilderL.equal(AutoTagMapEntity_.text, str2, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        AutoTagMapEntity autoTagMapEntity = (AutoTagMapEntity) queryD.findFirst();
        queryD.close();
        if (autoTagMapEntity == null || (toMany = autoTagMapEntity.tags) == null) {
            return;
        }
        for (TagEntity tagEntity : toMany) {
            if (tagEntity != null && tagEntity.bookId == j3 && !tagEntity.isDelete && !detailEntity.tags.contains(tagEntity)) {
                detailEntity.tags.add(tagEntity);
            }
        }
    }

    public static void s(DetailEntity detailEntity) {
        if (!DetailEntity.y(detailEntity.detailType) || detailEntity.accountBook.getTarget() == null) {
            return;
        }
        ItemTypeEntity target = detailEntity.detailType == 0 ? detailEntity.accountBook.getTarget().defSpeeding.getTarget() : detailEntity.accountBook.getTarget().defIncome.getTarget();
        if (target != null) {
            if (target.bookId != detailEntity.accountBook.getTarget().id || target.isDelete) {
                return;
            }
            detailEntity.itemType.setTarget(target);
            detailEntity.type.setTarget(target.type.getTarget());
        }
    }

    public static boolean t(String str) {
        if (str == null) {
            return false;
        }
        return (str.matches("^-?([1-9]\\d*\\.\\d*|0\\.\\d*[1-9]\\d*|0?\\.0+|0)$") || str.matches("^(-?[1-9]\\d*)|0$")) && Math.abs(com.ledger.jz.core.util.d.C(str)) <= 9999999.0d;
    }

    public final DetailEntity b() {
        this.f38a = false;
        DetailEntity detailEntity = new DetailEntity();
        detailEntity.accountBook.setTarget(com.ledger.jz.core.state.d.s().a());
        detailEntity.detailType = 0;
        detailEntity.members.add(com.ledger.jz.core.db.h.p());
        detailEntity.from = 2;
        return detailEntity;
    }

    public boolean i(String str) {
        if (TextUtils.isEmpty(str) || "¥".equals(str) || "￥".equals(str)) {
            return true;
        }
        if (str.contains(" ") || str.isEmpty()) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9+/=\\-_.*~!@#$%^&()\\[\\]{}|;:,<>?\\/\\\\\\\"']*$");
    }

    public final void m(DetailEntity detailEntity, String str) {
        try {
            detailEntity.C(com.ledger.jz.core.util.d.A(Math.abs(com.ledger.jz.core.util.d.C(str))), 0);
            this.f38a = true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
