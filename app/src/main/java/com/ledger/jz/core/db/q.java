package com.ledger.jz.core.db;

import android.text.TextUtils;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.BudgetGroupEntity;
import com.ledger.jz.entity.BudgetGroupEntity_;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.entity.BudgetItemEntity_;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.CurrencyEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.entity.DetailLinkEntity_;
import com.ledger.jz.entity.IdListConvert;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.LocationEntity;
import com.ledger.jz.entity.LocationEntity_;
import com.ledger.jz.entity.MemberAmountEntity$Item;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.MemberEntity_;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopEntity_;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.entity.ShopGroupEntity_;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagEntity_;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.entity.TagGroupEntity_;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.entity.TypeEntity_;
import com.ledger.jz.setting.auto.parser.ParserModel;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {
    public static List A(long j3, boolean z4) {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.detailType, 4L);
        queryBuilderL.equal(DetailEntity_.cycleId, j3);
        queryBuilderL.equal(DetailEntity_.from, 5L);
        queryBuilderL.equal(DetailEntity_.isDelete, z4);
        Property<DetailEntity> property = DetailEntity_.isPre;
        com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        return listR;
    }

    public static ArrayList B(DetailEntity detailEntity) {
        if (!DetailEntity.y(detailEntity.detailType) || detailEntity.refundAmount <= 0.0d) {
            return null;
        }
        List<DetailEntity> listA = A(detailEntity.id, false);
        if (!k0.a.C(listA)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DetailEntity detailEntity2 : listA) {
            DetailRefundModel detailRefundModel = new DetailRefundModel();
            detailRefundModel.f1567b = Math.abs(detailEntity2.h());
            detailRefundModel.f1571i = Math.abs(detailEntity2.accountAmount);
            detailRefundModel.f1572j = Math.abs(detailEntity2.amount);
            detailRefundModel.c = detailEntity2.time.getTime();
            detailRefundModel.f1568e = detailEntity2.remark;
            detailRefundModel.d = detailEntity2.account.getTargetId();
            detailRefundModel.f1566a = (detailEntity.h() - detailEntity.m()) + detailRefundModel.f1567b;
            detailRefundModel.f1569f = detailEntity2.currency;
            arrayList.add(detailRefundModel);
        }
        return arrayList;
    }

    public static double C(long j3) {
        QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
        queryBuilderL.equal(BudgetItemEntity_.isDefault, true);
        if (j3 > 1) {
            queryBuilderL.equal(BudgetItemEntity_.bookId, j3);
        } else {
            Property<BudgetItemEntity> property = BudgetItemEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        BudgetItemEntity budgetItemEntityC = (BudgetItemEntity) queryD.findFirst();
        queryD.close();
        if (budgetItemEntityC == null) {
            budgetItemEntityC = BudgetItemEntity.c(j3, true);
        }
        return budgetItemEntityC.d() - i(com.ledger.jz.core.util.d.n(), com.ledger.jz.core.util.d.k(), k0.a.H(budgetItemEntityC.itemTypes), k0.a.H(budgetItemEntityC.accounts), k0.a.H(budgetItemEntityC.members), k0.a.H(budgetItemEntityC.shops), k0.a.H(budgetItemEntityC.tags), budgetItemEntityC.detailType, j3);
    }



    public static double F(Date date, Date date2, int i10, long j3) {
        Query queryD = G(date, date2, i10, j3, false).build();
        double dB = (queryD).property(DetailEntity_.amount).sumDouble();
        double dB2 = DetailEntity.y(i10) ? (queryD).property(DetailEntity_.refundAmount).sumDouble() : 0.0d;
        queryD.close();
        return dB - dB2;
    }

    public static QueryBuilder G(Date date, Date date2, int i10, long j3, boolean z4) {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.equal(DetailEntity_.detailType, i10);
        queryBuilderL.equal(DetailEntity_.accountBookId, j3);
        Property<DetailEntity> property2 = DetailEntity_.bx;
        queryBuilderL.isNull(property2);
        queryBuilderL.or();
        queryBuilderL.equal(property2, 0L);
        if (date != null && date2 != null) {
            queryBuilderL.between(DetailEntity_.time, date, date2);
        }
        if (!z4) {
            Property<DetailEntity> property3 = DetailEntity_.isNotInclude;
            queryBuilderL.isNull(property3);
            queryBuilderL.or();
            queryBuilderL.equal(property3, false);
        }
        return queryBuilderL;
    }



    public static TagEntity J(long j3, long j4, String str) {
        QueryBuilder queryBuilderL = h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.isDelete, false);
        queryBuilderL.equal(TagEntity_.bookId, j3);
        queryBuilderL.equal(TagEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        if (j4 > 0) {
            queryBuilderL.equal(TagEntity_.groupId, j4);
        }
        Query queryD = queryBuilderL.build();
        TagEntity tagEntity = (TagEntity) queryD.findFirst();
        queryD.close();
        return tagEntity == null ? m.d(j3, str, 0, j4) : tagEntity;
    }

    public static AccountEntity K(long j3) {
        QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.type, 2L);
        queryBuilderL.equal(AccountEntity_.isNotRanking, false);
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        a(queryBuilderL, j3);
        queryBuilderL.order(AccountEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (!k0.a.C(listR)) {
            return null;
        }
        AccountEntity accountEntity = (AccountEntity) listR.get(0);
        long jQ = accountEntity.q();
        for (int i10 = 1; i10 < listR.size(); i10++) {
            AccountEntity accountEntity2 = (AccountEntity) listR.get(i10);
            long jQ2 = accountEntity2.q();
            if (jQ2 > jQ) {
                accountEntity = accountEntity2;
                jQ = jQ2;
            }
        }
        return accountEntity;
    }

    public static ItemTypeEntity L(int i10, long j3) {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.detailType, i10);
        queryBuilderL.equal(DetailEntity_.accountBookId, j3);
        queryBuilderL.between(DetailEntity_.currencyRate, -1L, -1L);
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        DetailEntity detailEntity = (DetailEntity) queryD.findFirst();
        queryD.close();
        ItemTypeEntity target = detailEntity != null ? detailEntity.itemType.getTarget() : null;
        if (target == null) {
            return i10 == 0 ? v("居家", TypeEntity.ICON.Home, "手续费", 0, j3) : v("收入", TypeEntity.ICON.Income, "福利补贴", 1, j3);
        }
        return target;
    }

    public static long M(int i10) {
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        queryBuilderL.equal(ItemTypeEntity_.bookId, com.ledger.jz.core.state.d.s().a().id);
        queryBuilderL.equal(ItemTypeEntity_.detailType, i10);
        queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD;
    }

    public static TypeEntity N(long j3, int i10, String str, boolean z4) {
        QueryBuilder queryBuilderL = h.n(TypeEntity.class).l();
        queryBuilderL.equal(TypeEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(TypeEntity_.detailType, i10);
        if (j3 > 1) {
            queryBuilderL.equal(TypeEntity_.bookId, j3);
        } else {
            Property<TypeEntity> property = TypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
        }
        Property<TypeEntity> property2 = TypeEntity_.isDelete;
        queryBuilderL.equal(property2, false);
        Query queryD = queryBuilderL.build();
        TypeEntity typeEntity = (TypeEntity) queryD.findFirst();
        if (typeEntity == null && !z4) {
            queryD.setParameter(property2, true);
            typeEntity = (TypeEntity) queryD.findFirst();
        }
        queryD.close();
        return typeEntity;
    }

    public static double O(Date date, int i10, long j3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return F(com.ledger.jz.core.util.d.w(calendar, false), com.ledger.jz.core.util.d.u(calendar, false), i10, j3);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.util.Calendar */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.util.Calendar */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: io.objectbox.query.QueryBuilder */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static long P(DetailEntity detailEntity, ParserModel parserModel, boolean z4) {
        double d;
        Property<DetailEntity> property;
        int r10;
        QueryBuilder queryBuilder;
        Query queryD;
        Query queryD2;
        double d7 = 0.0d;
        double d10 = detailEntity.amount;
        if (detailEntity.detailType != 2 || parserModel == null || com.ledger.jz.core.util.d.h(parserModel.handlingFee, 0.0d)) {
            d = 0.0d;
        } else {
            double d11 = parserModel.handlingFee;
            if (d11 > 0.0d && !parserModel.outIncludeHandlingFee) {
                d7 = d10 - d11;
            } else if (d11 >= 0.0d || !parserModel.outIncludeHandlingFee) {
                d = 0.0d;
            } else {
                d7 = d10 + d11;
            }
            d = d7;
        }
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        Property<DetailEntity> property2 = DetailEntity_.id;
        queryBuilderL.order(property2, 1);
        Property<DetailEntity> property3 = DetailEntity_.isDelete;
        queryBuilderL.equal(property3, false);
        Property<DetailEntity> property4 = DetailEntity_.amount;
        queryBuilderL.equal(property4, d10, 0.001d);
        queryBuilderL.or();
        queryBuilderL.equal(property4, -d10, 0.001d);
        if (d != 0.0d) {
            queryBuilderL.or();
            property = property3;
            r10 = 0;
            queryBuilder = queryBuilderL;
            queryBuilder.equal(property4, d, 0.001d);
        } else {
            property = property3;
            r10 = 0;
            queryBuilder = queryBuilderL;
        }
        queryBuilder.or();
        queryBuilder.contains(DetailEntity_.remark, "实际报销" + com.ledger.jz.utils.b.a(d10), QueryBuilder.StringOrder.CASE_SENSITIVE);
        if (z4) {
            queryBuilder.equal(DetailEntity_.time, detailEntity.time);
            queryD = queryBuilder.build();
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(detailEntity.time);
            int i10 = calendar.get(13);
            calendar.set(13, r10);
            Date time = calendar.getTime();
            calendar.set(13, i10);
            calendar.add(13, 60);
            queryBuilder.between(DetailEntity_.time, time, calendar.getTime());
            queryD = queryBuilder.build();
        }
        DetailEntity detailEntity2 = (DetailEntity) queryD.findFirst();
        queryD.close();
        if (detailEntity2 != null) {
            return detailEntity2.id;
        }
        QueryBuilder queryBuilderL2 = h.n(DetailEntity.class).l();
        queryBuilderL2.order(property2, 1);
        queryBuilderL2.equal(property, r10 != 0);
        queryBuilderL2.greater(DetailEntity_.linkId, 0L);
        if (z4) {
            queryBuilderL2.equal(DetailEntity_.time, detailEntity.time);
            queryD2 = queryBuilderL2.build();
        } else {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(detailEntity.time);
            int i11 = calendar2.get(13);
            calendar2.set(13, r10);
            Date time2 = calendar2.getTime();
            calendar2.set(13, i11);
            calendar2.add(13, 60);
            queryBuilderL2.between(DetailEntity_.time, time2, calendar2.getTime());
            queryD2 = queryBuilderL2.build();
        }
        List<DetailEntity> listR = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity3 : listR) {
                DetailLinkEntity target = detailEntity3.link.getTarget();
                if (target != null && target.c() && !"报销关联".equals(target.name) && com.ledger.jz.core.util.d.h(d10, target.a())) {
                    return detailEntity3.id;
                }
            }
        }
        return 0L;
    }

    public static long Q(DetailEntity detailEntity, ParserModel parserModel) {
        double d = detailEntity.amount;
        double d7 = 0.0d;
        if (detailEntity.detailType == 2 && !com.ledger.jz.core.util.d.h(parserModel.handlingFee, 0.0d)) {
            double d10 = parserModel.handlingFee;
            if (d10 > 0.0d && !parserModel.outIncludeHandlingFee) {
                d7 = d - d10;
            } else if (d10 < 0.0d && parserModel.outIncludeHandlingFee) {
                d7 = d + d10;
            }
        }
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.from, 2L);
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        DetailEntity detailEntity2 = (DetailEntity) queryD.findFirst();
        queryD.close();
        if (detailEntity2 == null) {
            return 0L;
        }
        double d11 = detailEntity2.amount;
        if ((d11 == d || d11 == d7) && Math.abs(detailEntity.time.getTime() - detailEntity2.time.getTime()) <= 60000) {
            return detailEntity2.id;
        }
        return 0L;
    }

    public static void R(QueryBuilder queryBuilder, String str) {
        if (com.ledger.jz.utils.a.f2408b) {
            queryBuilder.equal(DetailEntity_.accountBookId, -1L);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(" ")) {
            if (!TextUtils.isEmpty(str2)) {
                Property<DetailEntity> property = DetailEntity_.itemTypeName;
                QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_INSENSITIVE;
                queryBuilder.contains(property, str2, stringOrder);
                queryBuilder.or();
                queryBuilder.contains(DetailEntity_.typeName, str2, stringOrder);
                queryBuilder.or();
                queryBuilder.contains(DetailEntity_.tagName, str2, stringOrder);
                queryBuilder.or();
                queryBuilder.contains(DetailEntity_.remark, str2, stringOrder);
                queryBuilder.or();
                queryBuilder.contains(DetailEntity_.shopName, str2, stringOrder);
                queryBuilder.or();
                Property<DetailEntity> property2 = DetailEntity_.amountDisplay;
                QueryBuilder.StringOrder stringOrder2 = QueryBuilder.StringOrder.CASE_SENSITIVE;
                queryBuilder.contains(property2, str2, stringOrder2);
                queryBuilder.or();
                queryBuilder.contains(DetailEntity_.amountRawDisplay, str2, stringOrder2);
            }
        }
    }

    public static void S(QueryBuilder queryBuilder) {
        if (com.ledger.jz.core.state.d.H) {
            queryBuilder.notEqual(DetailEntity_.detailType, 4L);
            return;
        }
        queryBuilder.notEqual(DetailEntity_.detailType, 4L);
        queryBuilder.or();
        queryBuilder.notEqual(DetailEntity_.itemTypeName, "余额变更", QueryBuilder.StringOrder.CASE_SENSITIVE);
    }

    public static void a(QueryBuilder queryBuilder, long j3) {
        if (j3 <= 0) {
            j3 = com.ledger.jz.core.state.d.s().a().id;
        }
        Property<AccountEntity> property = AccountEntity_.books;
        queryBuilder.isNull(property);
        queryBuilder.or();
        queryBuilder.contains(property, IdListConvert.getIdString(j3), QueryBuilder.StringOrder.CASE_SENSITIVE);
    }

    public static com.ledger.jz.account.vm.k b(Date date, Date date2, long j3) {
        com.ledger.jz.account.vm.k kVar = new com.ledger.jz.account.vm.k();
        h.H(new n(j3, date, date2, kVar));
        return kVar;
    }

    public static long c() {
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.equal(AccountBookEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD;
    }

    public static long d(long j3) {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.equal(DetailEntity_.accountBookId, j3);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD;
    }

    public static List e() {
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.equal(AccountBookEntity_.isDelete, false);
        queryBuilderL.order(AccountBookEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        return listR;
    }

    public static String f(long j3) {
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.equal(AccountBookEntity_.id, j3);
        Query queryD = queryBuilderL.build();
        String str = queryD.property(AccountBookEntity_.name).findString();
        queryD.close();
        return str;
    }

    public static ItemTypeEntity g(int i10, long j3) {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.detailType, i10);
        queryBuilderL.equal(DetailEntity_.accountBookId, j3);
        queryBuilderL.between(DetailEntity_.currencyRate, -2L, -2L);
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        DetailEntity detailEntity = (DetailEntity) queryD.findFirst();
        queryD.close();
        ItemTypeEntity target = detailEntity != null ? detailEntity.itemType.getTarget() : null;
        if (target == null) {
            return i10 == 0 ? v("投资", TypeEntity.ICON.Investment, "利息支出", 0, j3) : v("收入", TypeEntity.ICON.Income, "利息", 1, j3);
        }
        return target;
    }


    public static double h(Date date, Date date2, long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long[] jArr5, int i10, long j3) {
        QueryBuilder queryBuilderG = G(date, date2, i10, j3, false);
        if (jArr != null && jArr.length > 0) {
            queryBuilderG.in(DetailEntity_.accountId, jArr);
        }
        if (jArr2 != null && jArr2.length > 0) {
            queryBuilderG.in(DetailEntity_.typeId, jArr2);
        }
        if (jArr3 != null && jArr3.length > 0) {
            queryBuilderG.in(DetailEntity_.itemTypeId, jArr3);
        }
        if (jArr4 != null && jArr4.length > 0) {
            queryBuilderG.in(DetailEntity_.shopId, jArr4);
        }
        Query queryD = queryBuilderG.build();
        double dB = queryD.property(DetailEntity_.amount).sumDouble();
        double dB2 = DetailEntity.y(i10) ? queryD.property(DetailEntity_.refundAmount).sumDouble() : 0.0d;
        queryD.close();
        return com.ledger.jz.core.util.d.A(dB - dB2);
    }

    public static double i(Date date, Date date2, long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long[] jArr5, int i10, long j3) {
        return i10 == 2 ? com.ledger.jz.core.util.d.A(h(date, date2, jArr, jArr2, jArr3, jArr4, jArr5, 1, j3) - h(date, date2, jArr, jArr2, jArr3, jArr4, jArr5, 0, j3)) : h(date, date2, jArr, jArr2, jArr3, jArr4, jArr5, i10, j3);
    }

    public static List j(int i10, DetailFilterModel detailFilterModel, long j3) {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.equal(DetailEntity_.detailType, 0L);
        queryBuilderL.equal(DetailEntity_.bx, i10);
        queryBuilderL.equal(DetailEntity_.accountBookId, j3);
        if (detailFilterModel != null && !detailFilterModel.l()) {
            double d = detailFilterModel.c;
            if (d != -1.0d || detailFilterModel.d != -1.0d) {
                double d7 = detailFilterModel.d;
                if (d7 == -1.0d) {
                    d7 = Double.MAX_VALUE;
                }
                queryBuilderL.between(DetailEntity_.amount, d, d7);
            }
            Date date = detailFilterModel.f1455a;
            if (date != null || detailFilterModel.f1456b != null) {
                if (date == null) {
                    queryBuilderL.lessOrEqual(DetailEntity_.time, detailFilterModel.f1456b);
                } else {
                    Date date2 = detailFilterModel.f1456b;
                    if (date2 == null) {
                        queryBuilderL.greaterOrEqual(DetailEntity_.time, date);
                    } else {
                        queryBuilderL.between(DetailEntity_.time, date, date2);
                    }
                }
            }
            int[] iArr = detailFilterModel.g;
            if (iArr != null) {
                queryBuilderL.in(DetailEntity_.from, iArr);
            }
            long[] jArr = detailFilterModel.f1459h;
            if (jArr != null) {
                queryBuilderL.in(DetailEntity_.itemTypeId, jArr);
            }
            long[] jArr2 = detailFilterModel.f1460i;
            if (jArr2 != null) {
                queryBuilderL.in(DetailEntity_.accountId, jArr2);
                queryBuilderL.or();
                queryBuilderL.in(DetailEntity_.account2Id, detailFilterModel.f1460i);
            }
            long[] jArr3 = detailFilterModel.f1463l;
            if (jArr3 != null) {
                queryBuilderL.in(DetailEntity_.shopId, jArr3);
            }
            int[] iArr2 = detailFilterModel.f1465n;
            if (iArr2 != null) {
                queryBuilderL.in(DetailEntity_.currency, iArr2);
            }
            if (detailFilterModel.f1468q != null) {
                queryBuilderL.equal(DetailEntity_.isReimbursement, detailFilterModel.k());
            }
            if (detailFilterModel.f1466o) {
                queryBuilderL.greater(DetailEntity_.refundAmount, 0L);
            }
            if (detailFilterModel.f1467p) {
                queryBuilderL.greater(DetailEntity_.preferentialAmount, 0L);
            }
            if (detailFilterModel.f1474x) {
                Property<DetailEntity> property2 = DetailEntity_.img;
                queryBuilderL.notNull(property2);
                queryBuilderL.notEqual(property2, "{\"s\":[]}", QueryBuilder.StringOrder.CASE_SENSITIVE);
            }
            if (!TextUtils.isEmpty(detailFilterModel.f1457e)) {
                for (String str : detailFilterModel.f1457e.split(" ")) {
                    if (!TextUtils.isEmpty(str)) {
                        queryBuilderL.contains(DetailEntity_.remark, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
                    }
                }
            }
            if (!TextUtils.isEmpty(detailFilterModel.v)) {
                QueryBuilder queryBuilderB = queryBuilderL.link(DetailEntity_.location);
                Property<LocationEntity> property3 = LocationEntity_.address;
                String str2 = detailFilterModel.v;
                QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_INSENSITIVE;
                queryBuilderB.contains(property3, str2, stringOrder);
                queryBuilderB.or();
                queryBuilderB.contains(LocationEntity_.addressDetail, detailFilterModel.v, stringOrder);
            }
            if (!TextUtils.isEmpty(detailFilterModel.f1473w)) {
                queryBuilderL.link(DetailEntity_.link).contains(DetailLinkEntity_.name, detailFilterModel.f1473w, QueryBuilder.StringOrder.CASE_INSENSITIVE);
            }
            if (detailFilterModel.f1462k != null || detailFilterModel.f1461j != null) {
                queryBuilderL.filter(new o(detailFilterModel, 0));
            }
        }
        queryBuilderL.order(DetailEntity_.time, 1);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        return listR;
    }

    public static p k(long[] jArr, Date date, Date date2) {
        if (jArr == null || jArr.length == 0) {
            return new p();
        }
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.equal(DetailEntity_.detailType, 0L);
        queryBuilderL.equal(DetailEntity_.bx, 1L);
        queryBuilderL.in(DetailEntity_.accountId, jArr);
        if (date != null && date2 != null) {
            queryBuilderL.between(DetailEntity_.time, date, date2);
        } else if (date != null) {
            queryBuilderL.greaterOrEqual(DetailEntity_.time, date);
        } else if (date2 != null) {
            queryBuilderL.lessOrEqual(DetailEntity_.time, date2);
        }
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        p pVar = new p();
        long size = listR.size();
        pVar.f326a = size;
        pVar.f327b = 0.0d;
        if (size > 0) {
            for (DetailEntity detailEntity : listR) {
                pVar.f327b = com.ledger.jz.setting.currency.c.a((detailEntity.h() - detailEntity.m()) - (com.ledger.jz.setting.currency.c.i(detailEntity.currency) ? detailEntity.bxAmount : detailEntity.bxCurrencyAmount), detailEntity.currency) + pVar.f327b;
            }
        }
        return pVar;
    }

    public static ArrayList l(int i10, long j3) {
        ArrayList arrayList = new ArrayList();
        int i11 = i10 != 3 ? com.ledger.jz.core.state.d.f9441a : 4;
        if (i10 != 3) {
            QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
            queryBuilderL.equal(ItemTypeEntity_.detailType, i10);
            Property<ItemTypeEntity> property = ItemTypeEntity_.commonlyOrder;
            queryBuilderL.greater(property, 0L);
            queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
            if (j3 > 1) {
                queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
            } else {
                Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL, property2, j3, property2);
            }
            queryBuilderL.order(property, 0);
            Query queryD = queryBuilderL.build();
            arrayList.addAll(queryD.find(0L, i11));
            queryD.close();
        }
        int size = i11 - arrayList.size();
        if (size > 0) {
            QueryBuilder queryBuilderL2 = h.n(ItemTypeEntity.class).l();
            queryBuilderL2.equal(ItemTypeEntity_.detailType, i10);
            Property<ItemTypeEntity> property3 = ItemTypeEntity_.commonlyOrder;
            androidx.appcompat.app.f.z(queryBuilderL2, property3, 0L, property3);
            queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
            if (j3 > 1) {
                queryBuilderL2.equal(ItemTypeEntity_.bookId, j3);
            } else {
                Property<ItemTypeEntity> property4 = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL2, property4, j3, property4);
            }
            queryBuilderL2.order(ItemTypeEntity_.useCount, 1);
            Query queryD2 = queryBuilderL2.build();
            arrayList.addAll(queryD2.find(0L, size));
            queryD2.close();
        }
        return arrayList;
    }

    public static List m() {
        QueryBuilder queryBuilderL = h.n(CurrencyEntity.class).l();
        Property<CurrencyEntity> property = CurrencyEntity_.isDelete;
        com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.order(CurrencyEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        return k0.a.B(listR) ? com.ledger.jz.setting.currency.c.m(true) : listR;
    }

    public static double n(int i10) {
        return o(i10, com.ledger.jz.core.state.d.c());
    }

    public static double o(int i10, long j3) {
        if (!com.ledger.jz.utils.a.f2408b) {
            if (j3 <= 0) {
                j3 = com.ledger.jz.core.state.d.c();
            }
            long j4 = j3;
            if (i10 == 0) {
                Date date = new Date();
                return F(com.ledger.jz.setting.cycle.m.o(date), com.ledger.jz.setting.cycle.m.n(date), 0, j4);
            }
            if (i10 == 1) {
                Date date2 = new Date();
                return F(com.ledger.jz.setting.cycle.m.o(date2), com.ledger.jz.setting.cycle.m.n(date2), 1, j4);
            }
            if (i10 == 2) {
                Date date3 = new Date();
                return F(com.ledger.jz.setting.cycle.m.o(date3), com.ledger.jz.setting.cycle.m.n(date3), 1, j4) - F(com.ledger.jz.setting.cycle.m.o(date3), com.ledger.jz.setting.cycle.m.n(date3), 0, j4);
            }
            if (i10 == 3) {
                return z(new Date(), 0, j4);
            }
            if (i10 == 4) {
                return z(new Date(), 1, j4);
            }
            if (i10 == 5) {
                Date date4 = new Date();
                return z(date4, 1, j4) - z(date4, 0, j4);
            }
            if (i10 == 6) {
                return O(new Date(), 0, j4);
            }
            if (i10 == 7) {
                return O(new Date(), 1, j4);
            }
            if (i10 == 8) {
                Date date5 = new Date();
                return O(date5, 1, j4) - O(date5, 0, j4);
            }
            if (i10 == 9) {
                return C(j4);
            }
            if (i10 == 10) {
                return Math.max(0.0d, C(j4)) / ((double) com.ledger.jz.core.util.d.q());
            }
            if (i10 == 23) {
                QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
                queryBuilderL.equal(BudgetItemEntity_.isDefault, true);
                if (j4 > 1) {
                    queryBuilderL.equal(BudgetItemEntity_.bookId, j4);
                } else {
                    Property<BudgetItemEntity> property = BudgetItemEntity_.bookId;
                    androidx.appcompat.app.f.z(queryBuilderL, property, j4, property);
                }
                Query queryD = queryBuilderL.build();
                BudgetItemEntity budgetItemEntityC = (BudgetItemEntity) queryD.findFirst();
                queryD.close();
                if (budgetItemEntityC == null) {
                    budgetItemEntityC = BudgetItemEntity.c(j4, true);
                }
                Date date6 = new Date();
                double dI = i(com.ledger.jz.setting.cycle.m.o(date6), com.ledger.jz.setting.cycle.m.n(date6), k0.a.H(budgetItemEntityC.itemTypes), k0.a.H(budgetItemEntityC.accounts), k0.a.H(budgetItemEntityC.members), k0.a.H(budgetItemEntityC.shops), k0.a.H(budgetItemEntityC.tags), budgetItemEntityC.detailType, j4);
                return Math.max(0.0d, Math.max(0.0d, (C(j4) + dI) / ((double) com.ledger.jz.core.util.d.q())) - dI);
            }
            if (i10 == 11) {
                return z(new Date(), 0, j4) / ((double) com.ledger.jz.core.util.d.j());
            }
            if (i10 == 12) {
                return z(new Date(), 1, j4) / ((double) com.ledger.jz.core.util.d.j());
            }
            if (i10 == 14) {
                return b(null, null, j4).f1229a;
            }
            if (i10 == 15) {
                return b(null, null, j4).f1230b;
            }
            if (i10 == 13) {
                return b(null, null, j4).c;
            }
            if (i10 == 16) {
                Date date7 = new Date();
                return F(com.ledger.jz.core.util.d.s(date7), com.ledger.jz.core.util.d.r(date7), 0, j4);
            }
            if (i10 == 17) {
                Date date8 = new Date();
                return F(com.ledger.jz.core.util.d.s(date8), com.ledger.jz.core.util.d.r(date8), 1, j4);
            }
            if (i10 == 18) {
                Date date9 = new Date();
                return F(com.ledger.jz.core.util.d.s(date9), com.ledger.jz.core.util.d.r(date9), 1, j4) - F(com.ledger.jz.core.util.d.s(date9), com.ledger.jz.core.util.d.r(date9), 0, j4);
            }
            if (i10 == 19) {
                Date date10 = new Date();
                return (z(date10, 1, j4) - z(date10, 0, j4)) / ((double) com.ledger.jz.core.util.d.j());
            }
            if (i10 == 20) {
                return F(null, null, 0, j4);
            }
            if (i10 == 21) {
                return F(null, null, 1, j4);
            }
            if (i10 == 22) {
                return F(null, null, 1, j4) - F(null, null, 0, j4);
            }
        }
        return 0.0d;
    }

    public static BudgetGroupEntity p(long j3) {
        QueryBuilder queryBuilderL = h.n(BudgetGroupEntity.class).l();
        Property<BudgetGroupEntity> property = BudgetGroupEntity_.bookId;
        queryBuilderL.equal(property, j3);
        queryBuilderL.equal(BudgetGroupEntity_.name, "默认", QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        BudgetGroupEntity budgetGroupEntity = (BudgetGroupEntity) queryD.findFirst();
        queryD.close();
        if (budgetGroupEntity == null) {
            QueryBuilder queryBuilderL2 = h.n(BudgetGroupEntity.class).l();
            queryBuilderL2.equal(property, j3);
            queryBuilderL2.order(BudgetGroupEntity_.order, 0);
            Query queryD2 = queryBuilderL2.build();
            budgetGroupEntity = (BudgetGroupEntity) queryD2.findFirst();
            queryD2.close();
        }
        if (budgetGroupEntity != null) {
            return budgetGroupEntity;
        }
        j7.c.a("create default budget group, bookId = " + j3);
        BudgetGroupEntity budgetGroupEntity2 = new BudgetGroupEntity();
        budgetGroupEntity2.bookId = j3;
        budgetGroupEntity2.name = "默认";
        h.n(BudgetGroupEntity.class).j(budgetGroupEntity2);
        return budgetGroupEntity2;
    }

    public static ShopGroupEntity q(long j3) {
        QueryBuilder queryBuilderL = h.n(ShopGroupEntity.class).l();
        queryBuilderL.equal(ShopGroupEntity_.bookId, j3);
        queryBuilderL.equal(ShopGroupEntity_.name, "默认分组", QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        ShopGroupEntity shopGroupEntity = (ShopGroupEntity) queryD.findFirst();
        queryD.close();
        if (shopGroupEntity != null) {
            if (shopGroupEntity.isDelete) {
                shopGroupEntity.isDelete = false;
                h.n(ShopGroupEntity.class).j(shopGroupEntity);
            }
            return shopGroupEntity;
        }
        ShopGroupEntity shopGroupEntity2 = new ShopGroupEntity();
        shopGroupEntity2.bookId = j3;
        shopGroupEntity2.name = "默认分组";
        h.n(ShopGroupEntity.class).j(shopGroupEntity2);
        return shopGroupEntity2;
    }

    public static TagGroupEntity r(long j3) {
        QueryBuilder queryBuilderL = h.n(TagGroupEntity.class).l();
        queryBuilderL.equal(TagGroupEntity_.bookId, j3);
        queryBuilderL.equal(TagGroupEntity_.name, "默认分组", QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        TagGroupEntity tagGroupEntity = (TagGroupEntity) queryD.findFirst();
        queryD.close();
        if (tagGroupEntity != null) {
            if (tagGroupEntity.isDelete) {
                tagGroupEntity.isDelete = false;
                h.n(TagGroupEntity.class).j(tagGroupEntity);
            }
            return tagGroupEntity;
        }
        TagGroupEntity tagGroupEntity2 = new TagGroupEntity();
        tagGroupEntity2.bookId = j3;
        tagGroupEntity2.name = "默认分组";
        h.n(TagGroupEntity.class).j(tagGroupEntity2);
        return tagGroupEntity2;
    }

    public static ItemTypeEntity s(long j3, AccountEntity accountEntity, double d) {
        DetailEntity detailEntity;
        if (accountEntity != null) {
            QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
            queryBuilderL.equal(DetailEntity_.from, 7L);
            queryBuilderL.equal(DetailEntity_.detailType, d < 0.0d ? 0L : 1L);
            queryBuilderL.equal(DetailEntity_.accountId, accountEntity.id);
            queryBuilderL.equal(DetailEntity_.accountBookId, j3);
            queryBuilderL.order(DetailEntity_.id, 1);
            Query queryD = queryBuilderL.build();
            detailEntity = (DetailEntity) queryD.findFirst();
            queryD.close();
        } else {
            detailEntity = null;
        }
        if (detailEntity != null && detailEntity.itemType.getTarget() != null && detailEntity.itemType.getTarget().bookId == j3) {
            return detailEntity.itemType.getTarget();
        }
        if (d < 0.0d) {
            ItemTypeEntity itemTypeEntityU = u("漏记款", 0, false, j3, null);
            return itemTypeEntityU == null ? m.a("居家", TypeEntity.ICON.Money, "漏记款", 0, j3) : itemTypeEntityU;
        }
        ItemTypeEntity itemTypeEntityU2 = u("漏记款", 1, false, j3, null);
        return itemTypeEntityU2 == null ? m.a("收入", TypeEntity.ICON.Income, "漏记款", 1, j3) : itemTypeEntityU2;
    }

    public static ItemTypeEntity t(String str, int i10, long j3, Date date) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        long j4 = i10;
        queryBuilderL.equal(DetailEntity_.detailType, j4);
        Property<DetailEntity> property = DetailEntity_.remark;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        queryBuilderL.equal(property, str, stringOrder);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        DetailEntity detailEntity = (DetailEntity) queryD.findFirst();
        queryD.close();
        if (detailEntity != null && detailEntity.itemType.getTarget() != null) {
            if (!detailEntity.itemType.getTarget().isDelete && detailEntity.itemType.getTarget().bookId == j3 && detailEntity.itemType.getTarget().detailType == i10) {
                if (str.contains("早餐") || str.contains("午餐") || str.contains("晚餐") || str.contains("夜宵")) {
                    return detailEntity.itemType.getTarget();
                }
                ItemTypeEntity target = detailEntity.itemType.getTarget();
                if (target == null) {
                    return null;
                }
                if (target.detailType == 0 && com.ledger.jz.utils.e.d(target.name)) {
                    String strA = com.ledger.jz.utils.e.a(date);
                    if (!target.name.equals(strA)) {
                        QueryBuilder queryBuilderL2 = h.n(ItemTypeEntity.class).l();
                        queryBuilderL2.equal(ItemTypeEntity_.detailType, 0L);
                        queryBuilderL2.equal(ItemTypeEntity_.name, strA, stringOrder);
                        queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
                        queryBuilderL2.equal(ItemTypeEntity_.bookId, target.bookId);
                        Query queryD2 = queryBuilderL2.build();
                        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) queryD2.findFirst();
                        queryD2.close();
                        if (itemTypeEntity != null) {
                            return itemTypeEntity;
                        }
                    }
                }
                return target;
            }
            str = detailEntity.itemType.getTarget().name;
        }
        QueryBuilder queryBuilderL3 = h.n(ItemTypeEntity.class).l();
        Property<ItemTypeEntity> property2 = ItemTypeEntity_.isDelete;
        queryBuilderL3.equal(property2, false);
        queryBuilderL3.contains(ItemTypeEntity_.name, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
        Property<ItemTypeEntity> property3 = ItemTypeEntity_.detailType;
        queryBuilderL3.equal(property3, j4);
        if (j3 > 1) {
            queryBuilderL3.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property4 = ItemTypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL3, property4, j3, property4);
        }
        Query queryD3 = queryBuilderL3.build();
        ItemTypeEntity itemTypeEntity2 = (ItemTypeEntity) queryD3.findFirst();
        queryD3.close();
        if (itemTypeEntity2 != null) {
            return itemTypeEntity2;
        }
        QueryBuilder queryBuilderL4 = h.n(ItemTypeEntity.class).l();
        queryBuilderL4.equal(property2, false);
        queryBuilderL4.equal(property3, j4);
        if (j3 > 1) {
            queryBuilderL4.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property5 = ItemTypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL4, property5, j3, property5);
        }
        Query queryD4 = queryBuilderL4.build();
        List<ItemTypeEntity> listR = queryD4.find();
        queryD4.close();
        for (ItemTypeEntity itemTypeEntity3 : listR) {
            if (str.contains(itemTypeEntity3.name)) {
                return itemTypeEntity3;
            }
        }
        return null;
    }

    public static ItemTypeEntity u(String str, int i10, boolean z4, long j3, String str2) {
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        Property<ItemTypeEntity> property = ItemTypeEntity_.name;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        queryBuilderL.equal(property, str, stringOrder);
        queryBuilderL.equal(ItemTypeEntity_.detailType, i10);
        if (j3 > 1) {
            queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property2, j3, property2);
        }
        Property<ItemTypeEntity> property3 = ItemTypeEntity_.isDelete;
        queryBuilderL.equal(property3, false);
        if (!TextUtils.isEmpty(str2)) {
            queryBuilderL.link(ItemTypeEntity_.type).equal(TypeEntity_.name, str2, stringOrder);
        }
        Query queryD = queryBuilderL.build();
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) queryD.findFirst();
        if (itemTypeEntity == null && !z4) {
            queryD.setParameter(property3, true);
            itemTypeEntity = (ItemTypeEntity) queryD.findFirst();
        }
        queryD.close();
        return itemTypeEntity;
    }

    public static ItemTypeEntity v(String str, TypeEntity.ICON icon, String str2, int i10, long j3) {
        ItemTypeEntity itemTypeEntityU = u(str2, i10, false, j3, null);
        return itemTypeEntityU == null ? m.a(str, icon, str2, i10, j3) : itemTypeEntityU;
    }


    public static ArrayList x(List list) {
        if (k0.a.B(list)) {
            return new ArrayList();
        }
        long[] jArr = new long[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            jArr[i10] = ((MemberAmountEntity$Item) list.get(i10)).memberId;
        }
        ArrayList<MemberEntity> arrayListE = h.n(MemberEntity.class).e(jArr);
        for (MemberEntity memberEntity : arrayListE) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MemberAmountEntity$Item memberAmountEntity$Item = (MemberAmountEntity$Item) it.next();
                if (memberEntity.id == memberAmountEntity$Item.memberId) {
                    memberEntity.isCustomAmount = memberAmountEntity$Item.custom;
                    memberEntity.amount = memberAmountEntity$Item.amount;
                    break;
                }
            }
        }
        return arrayListE;
    }

    public static MemberEntity w(long j3, String str) {
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.equal(MemberEntity_.isDelete, false);
        queryBuilderL.equal(MemberEntity_.bookId, j3);
        queryBuilderL.equal(MemberEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        MemberEntity memberEntity = (MemberEntity) queryD.findFirst();
        queryD.close();
        return memberEntity;
    }

    public static ShopEntity D(long j3, String str) {
        QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.isDelete, false);
        queryBuilderL.equal(ShopEntity_.bookId, j3);
        queryBuilderL.equal(ShopEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        ShopEntity shopEntity = (ShopEntity) queryD.findFirst();
        queryD.close();
        return shopEntity;
    }

    public static TagGroupEntity I(long j3, String str, boolean z4) {
        QueryBuilder queryBuilderL = h.n(TagGroupEntity.class).l();
        queryBuilderL.equal(TagGroupEntity_.bookId, j3);
        queryBuilderL.equal(TagGroupEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        if (z4) {
            queryBuilderL.equal(TagGroupEntity_.isDelete, false);
        }
        Query queryD = queryBuilderL.build();
        TagGroupEntity tagGroupEntity = (TagGroupEntity) queryD.findFirst();
        queryD.close();
        return tagGroupEntity;
    }

    public static MemberEntity y(long j3, String str) {
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.equal(MemberEntity_.isDelete, false);
        queryBuilderL.equal(MemberEntity_.bookId, j3);
        queryBuilderL.equal(MemberEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        MemberEntity memberEntity = (MemberEntity) queryD.findFirst();
        queryD.close();
        return memberEntity == null ? m.b(str, j3, h.s(str)) : memberEntity;
    }

    public static double z(Date date, int i10, long j3) {
        Query queryD = G(com.ledger.jz.core.util.d.p(date), com.ledger.jz.core.util.d.m(date), i10, j3, false).build();
        double dB = (queryD).property(DetailEntity_.amount).sumDouble();
        double dB2 = DetailEntity.y(i10) ? (queryD).property(DetailEntity_.refundAmount).sumDouble() : 0.0d;
        queryD.close();
        return dB - dB2;
    }
}
