package s4;

import android.text.TextUtils;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.m;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.AutoAccountMapEntity;
import com.cxincx.jz.entity.AutoAccountMapEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ImportTypeMapEntity;
import com.cxincx.jz.entity.ImportTypeMapEntity_;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberAmountEntity$Data;
import com.cxincx.jz.entity.MemberAmountEntity$Item;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopEntity_;
import com.cxincx.jz.entity.TypeEntity;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.UMConfigure;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static long c;
    public static int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f8964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ArrayList f8965f;
    public static boolean g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f8966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f8967b;

    public static void a(DetailEntity detailEntity, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(str2);
        if (strArrSplit.length <= 1) {
            int iIndexOf = strArrSplit[0].indexOf("：");
            if (iIndexOf != -1) {
                detailEntity.members.add(q.y(f8964e, strArrSplit[0].substring(0, iIndexOf)));
                return;
            } else {
                detailEntity.members.add(q.y(f8964e, strArrSplit[0]));
                return;
            }
        }
        MemberAmountEntity$Data memberAmountEntity$Data = new MemberAmountEntity$Data();
        memberAmountEntity$Data.data = new ArrayList<>(strArrSplit.length);
        for (String str3 : strArrSplit) {
            int iIndexOf2 = str3.indexOf("：");
            if (iIndexOf2 != -1) {
                String strSubstring = str3.substring(0, iIndexOf2);
                String strSubstring2 = str3.substring(iIndexOf2 + 1);
                MemberEntity memberEntityY = q.y(f8964e, strSubstring);
                detailEntity.members.add(memberEntityY);
                MemberAmountEntity$Item memberAmountEntity$Item = new MemberAmountEntity$Item();
                memberAmountEntity$Item.memberId = memberEntityY.id;
                memberAmountEntity$Item.amount = com.cxincx.jz.core.util.d.B(strSubstring2);
                memberAmountEntity$Item.custom = true;
                memberAmountEntity$Data.data.add(memberAmountEntity$Item);
            } else {
                detailEntity.members.add(q.y(f8964e, str3));
            }
        }
        detailEntity.memberAmount = memberAmountEntity$Data;
    }

    public static void b(DetailEntity detailEntity, String str) {
        ToOne<ShopEntity> toOne = detailEntity.shop;
        long j3 = f8964e;
        QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.isDelete, false);
        queryBuilderL.equal(ShopEntity_.bookId, j3);
        queryBuilderL.equal(ShopEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        ShopEntity shopEntityC = (ShopEntity) queryD.findFirst();
        queryD.close();
        if (shopEntityC == null) {
            shopEntityC = m.c(str, j3, null, -1L);
        }
        toOne.setTarget(shopEntityC);
    }

    public static void c(String[] strArr, DetailEntity detailEntity) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str : strArr) {
            detailEntity.tags.add(q.J(f8964e, -1L, str));
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x00f3 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.Iterator] */

    public static int f(String str, int i10, String[] strArr) {
        int length = strArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(strArr[i11])) {
                return i11;
            }
        }
        return i10;
    }

    public static boolean h(String str, String[] strArr) {
        return 1 < strArr.length && str.equals(strArr[1]);
    }

    public static Date o(String str) {
        Date dateL = o1.h.l(str, "yyyy-MM-dd HH:mm:ss");
        if (dateL == null) {
            dateL = o1.h.l(str, "yyyy/MM/dd HH:mm:ss");
        }
        if (dateL == null) {
            dateL = o1.h.l(str, "yyyy/MM/dd HH:mm");
        }
        if (dateL == null) {
            dateL = o1.h.l(str, "yyyy/MM/dd");
        }
        if (dateL == null) {
            dateL = o1.h.l(str, "yyyy-MM-dd HH:mm");
        }
        if (dateL == null) {
            dateL = o1.h.l(str, "yyyy-MM-dd");
        }
        return dateL == null ? new Date() : dateL;
    }

    public static void q(String str) {
        int i10 = d;
        if (i10 == 1) {
            d3.b.b("import_err_wx", bv.aC + com.bumptech.glide.c.d(BaseApplication.f1092a) + "_" + UMConfigure.getUMIDString(BaseApplication.f1092a), str);
            return;
        }
        if (i10 == 2) {
            d3.b.b("import_err_ali", bv.aC + com.bumptech.glide.c.d(BaseApplication.f1092a) + "_" + UMConfigure.getUMIDString(BaseApplication.f1092a), str);
        }
    }

    public static void r(DetailEntity detailEntity, String str) {
        detailEntity.C(Math.abs(com.cxincx.jz.core.util.d.B(com.cxincx.jz.core.util.d.i(str))), 0);
    }

    public AccountEntity d(String str, boolean z4) {
        return z(str, z4);
    }

    public static AccountEntity z(String str, boolean z4) {
        QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        queryBuilderL.equal(AccountEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        if (z4) {
            queryBuilderL.equal(AccountEntity_.type, 7L);
        } else {
            queryBuilderL.notEqual(AccountEntity_.type, 7L);
        }
        Query queryD = queryBuilderL.build();
        AccountEntity accountEntity = (AccountEntity) queryD.findFirst();
        if (accountEntity == null) {
            String strB = com.cxincx.jz.utils.e.b(str);
            if (!str.equals(strB)) {
                queryD.setParameter(AccountEntity_.name, strB);
                accountEntity = (AccountEntity) queryD.findFirst();
            }
        }
        queryD.close();
        if (accountEntity == null) {
            return null;
        }
        List<Long> list = accountEntity.books;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        accountEntity.books = arrayList;
        long j3 = f8964e;
        if (j3 <= 0) {
            j3 = com.cxincx.jz.core.state.d.s().a().id;
        }
        Long lValueOf = Long.valueOf(j3);
        if (!arrayList.contains(lValueOf)) {
            arrayList.add(lValueOf);
            h.n(AccountEntity.class).j(accountEntity);
        }
        return accountEntity;
    }

    public final ItemTypeEntity e(int i10, String str, String str2) {
        TypeEntity.ICON icon;
        int i11;
        ToOne<ItemTypeEntity> toOne;
        String str3 = null;
        if (d != 0 && i10 == 1 && str2.contains("退款")) {
            str2 = "退款返款";
        }
        if (i10 != 0 && i10 != 1) {
            if (d == 0 || i10 != 2) {
                if (i10 == 2 && !"账户互转".equals(str2) && !"信用还款".equals(str2) && !"理财买入".equals(str2) && !"理财赎回".equals(str2)) {
                    str3 = "账户互转";
                }
                return q.u(str3, i10, true, f8964e, null);
            }
            str2 = (str2.contains("还款") || "信用借还".equals(str2)) ? "信用还款" : "账户互转";
            str3 = str2;
            return q.u(str3, i10, true, f8964e, null);
        }
        String strReplace = str2.replace("其他", "其它");
        String strReplace2 = str.replace("其他", "其它");
        long j3 = f8964e;
        QueryBuilder queryBuilderL = h.n(ImportTypeMapEntity.class).l();
        queryBuilderL.equal(ImportTypeMapEntity_.text, strReplace, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(ImportTypeMapEntity_.bookId, j3);
        queryBuilderL.equal(ImportTypeMapEntity_.detailType, i10);
        Query queryD = queryBuilderL.build();
        ImportTypeMapEntity importTypeMapEntity = (ImportTypeMapEntity) queryD.findFirst();
        queryD.close();
        ItemTypeEntity target = (importTypeMapEntity == null || (toOne = importTypeMapEntity.itemType) == null || toOne.getTarget() == null || importTypeMapEntity.itemType.getTarget().isDelete) ? null : importTypeMapEntity.itemType.getTarget();
        if (target != null) {
            return target;
        }
        String str4 = strReplace2 + "-" + strReplace + "-" + i10;
        if (this.f8966a.containsKey(str4)) {
            return (ItemTypeEntity) this.f8966a.get(str4);
        }
        ItemTypeEntity itemTypeEntityU = q.u(strReplace, i10, true, f8964e, null);
        if (itemTypeEntityU == null) {
            itemTypeEntityU = new ItemTypeEntity(f8964e, strReplace, i10);
            if (i10 == 1 && (i11 = d) != 0 && i11 != 83) {
                strReplace2 = "收入";
            }
            TypeEntity typeEntityN = q.N(f8964e, i10, strReplace2, true);
            if (typeEntityN == null) {
                String str5 = strReplace2 + "-" + i10;
                if (this.f8967b.containsKey(str5)) {
                    typeEntityN = (TypeEntity) this.f8967b.get(str5);
                } else {
                    long j4 = f8964e;
                    if (i10 == 0) {
                        icon = TypeEntity.ICON.Speeding;
                    } else if (i10 == 1) {
                        icon = TypeEntity.ICON.Income;
                    } else {
                        icon = i10 == 2 ? TypeEntity.ICON.Transfer : TypeEntity.ICON.Borrow;
                    }
                    TypeEntity typeEntity = new TypeEntity(j4, strReplace2, icon, i10);
                    this.f8967b.put(str5, typeEntity);
                    typeEntityN = typeEntity;
                }
            }
            itemTypeEntityU.type.setTarget(typeEntityN);
            typeEntityN.items.add(itemTypeEntityU);
            this.f8966a.put(str4, itemTypeEntityU);
        }
        return itemTypeEntityU;
    }

    public abstract int g();

    public abstract boolean i(String[] strArr);

    public abstract t4.b j(int i10, String[] strArr);

    public abstract DetailEntity k(int i10, String[] strArr, DetailEntity detailEntity);

    public final ArrayList l() {
        ItemTypeEntity itemTypeEntity;
        if (f8965f != null) {
            ArrayList arrayList = new ArrayList();
            this.f8966a = new HashMap();
            this.f8967b = new HashMap();
            try {
                AccountBookEntity accountBookEntity = (AccountBookEntity) h.n(AccountBookEntity.class).d(f8964e);
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zI = false;
                for (String[] strArr : (List<String[]>) f8965f) {
                    if (!zI) {
                        zI = i(strArr);
                        if (zI) {
                            p(strArr);
                        }
                    } else if (strArr.length >= g() && !p(strArr)) {
                        try {
                            int iM = m(strArr);
                            if (iM != -1 && (!g || DetailEntity.w(iM))) {
                                t4.b bVarJ = j(iM, strArr);
                                if (TextUtils.isEmpty(bVarJ.c)) {
                                    w.K("no account, continue");
                                } else if (DetailEntity.w(iM) || !TextUtils.isEmpty(bVarJ.d)) {
                                    DetailEntity detailEntity = new DetailEntity();
                                    long j3 = 1 + jCurrentTimeMillis;
                                    detailEntity.id = jCurrentTimeMillis;
                                    detailEntity.detailType = iM;
                                    h.n(DetailEntity.class).a(detailEntity);
                                    try {
                                        k(iM, strArr, detailEntity);
                                        double d7 = detailEntity.amount;
                                        if (d7 < 0.0d) {
                                            detailEntity.amount = Math.abs(d7);
                                        }
                                        double d10 = detailEntity.currencyAmount;
                                        if (d10 < 0.0d) {
                                            detailEntity.currencyAmount = Math.abs(d10);
                                        }
                                        if (detailEntity.time != null && detailEntity.h() != 0.0d) {
                                            detailEntity.accountBook.setTarget(accountBookEntity);
                                            detailEntity.from = 4;
                                            detailEntity.account.setTarget(d(bVarJ.c, bVarJ.f9034a));
                                            if (!TextUtils.isEmpty(bVarJ.d)) {
                                                detailEntity.account2.setTarget(d(bVarJ.d, bVarJ.f9035b));
                                            }
                                            o0.a aVarN = n(iM, strArr);
                                            if (aVarN != null && (itemTypeEntity = (ItemTypeEntity) aVarN.c) != null) {
                                                detailEntity.itemType.setTarget(itemTypeEntity);
                                                detailEntity.type.setTarget(((ItemTypeEntity) aVarN.c).type.getTarget());
                                                detailEntity.sameImport = q.P(detailEntity, null, false) > 0;
                                                detailEntity.itemTypeName = (String) aVarN.f7869b;
                                                detailEntity.accountParseModel = bVarJ;
                                                arrayList.add(detailEntity);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    jCurrentTimeMillis = j3;
                                } else {
                                    w.K("no account2, continue");
                                    String string = Arrays.toString(strArr);
                                    w.x(string);
                                    q(string);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                return arrayList;
            } catch (Exception e2) {
                w.H(e2);
            } finally {
                this.f8967b = null;
                this.f8966a = null;
            }
        }
        return null;
    }

    public abstract int m(String[] strArr);

    public abstract o0.a n(int i10, String[] strArr);

    public abstract boolean p(String[] strArr);
}
