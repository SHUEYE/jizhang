package com.ledger.jz.detail.search.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.account.vm.j;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.IdListConvert;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.MemberEntity_;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.entity.ShopGroupEntity_;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.entity.TagGroupEntity_;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.entity.TypeEntity_;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o3.a;
import o3.b;

/* JADX INFO: loaded from: classes3.dex */
public class SearchFilterSelectViewModel extends BaseViewModel {
    public int mDetailTypeMode;
    public String mInit;
    public int mType;
    public List<a> mList = new ArrayList();
    public boolean mHasItem = false;

    public void initSelect(long[] jArr) {
        if (jArr == null) {
            return;
        }
        for (a aVar : this.mList) {
            boolean zC = k0.a.C(aVar.f1093a);
            boolean z4 = false;
            for (Object obj : aVar.f1093a) {
                b bVar = (b) obj;
                boolean zA = k0.a.A(jArr, bVar.f7893b);
                bVar.f7892a = zA;
                if (zA) {
                    z4 = true;
                } else {
                    zC = false;
                }
            }
            aVar.d = zC;
            if (!zC) {
                aVar.f7890e = z4;
            }
        }
    }

    public void initSelect2(long[] jArr) {
        if (jArr == null) {
            return;
        }
        for (a aVar : this.mList) {
            aVar.d = k0.a.A(jArr, aVar.f7891f);
        }
    }

    public static boolean isNeedAppendBookName(long[] jArr) {
        if (jArr == null) {
            return q.c() > 1;
        }
        return jArr.length > 1;
    }

    public void loadAccount(long[] jArr) {
        QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        if (jArr != null && jArr.length != 0) {
            queryBuilderL.isNull(AccountEntity_.books);
            for (long j3 : jArr) {
                queryBuilderL.or();
                queryBuilderL.contains(AccountEntity_.books, IdListConvert.getIdString(j3), QueryBuilder.StringOrder.CASE_SENSITIVE);
            }
        }
        queryBuilderL.order(AccountEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List<AccountEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            HashMap map = new HashMap();
            for (AccountEntity accountEntity : listR) {
                if (map.containsKey(Integer.valueOf(accountEntity.type))) {
                    ((j) map.get(Integer.valueOf(accountEntity.type))).f1093a.add(accountEntity);
                } else {
                    j jVar = new j(accountEntity.type);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(accountEntity);
                    jVar.f1093a = arrayList;
                    map.put(Integer.valueOf(accountEntity.type), jVar);
                }
            }
            ArrayList arrayList2 = new ArrayList(map.values());
            Collections.sort(arrayList2);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                for (Object obj : ((j) it.next()).f1093a) {
                    AccountEntity accountEntity2 = (AccountEntity) obj;
                    a aVar = new a();
                    aVar.c = accountEntity2.name;
                    aVar.f7891f = accountEntity2.id;
                    this.mList.add(aVar);
                }
            }
        }
    }

    public void loadBook() {
        for (Object obj : q.e()) {
            AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
            a aVar = new a();
            aVar.c = accountBookEntity.name;
            aVar.f7891f = accountBookEntity.id;
            this.mList.add(aVar);
        }
    }

    public void loadBudget() {
        a aVar = new a();
        aVar.c = "计入预算";
        aVar.f7891f = 1L;
        this.mList.add(aVar);
        a aVar2 = new a();
        aVar2.c = "不计入预算";
        aVar2.f7891f = 2L;
        this.mList.add(aVar2);
    }

    public void loadBx() {
        for (int i10 = 0; i10 <= 2; i10++) {
            a aVar = new a();
            aVar.c = DetailEntity.g(i10);
            aVar.f7891f = i10;
            this.mList.add(aVar);
        }
    }

    public void loadCheck() {
        a aVar = new a();
        aVar.c = "已核对";
        aVar.f7891f = 1L;
        this.mList.add(aVar);
        a aVar2 = new a();
        aVar2.c = "未核对";
        aVar2.f7891f = 2L;
        this.mList.add(aVar2);
    }

    public void loadCurrency() {
        List<CurrencyEntity> listM = q.m();
        listM.add(0, CurrencyEntity.RMB);
        for (CurrencyEntity currencyEntity : listM) {
            a aVar = new a();
            aVar.c = currencyEntity.name;
            aVar.f7891f = currencyEntity.id;
            this.mList.add(aVar);
        }
    }

    public void loadFrom() {
        for (int i10 = 0; i10 <= 4; i10++) {
            a aVar = new a();
            aVar.c = DetailEntity.j(i10);
            aVar.f7891f = i10;
            this.mList.add(aVar);
        }
        a aVar2 = new a();
        aVar2.c = DetailEntity.j(6);
        aVar2.f7891f = 6L;
        List<a> list = this.mList;
        list.add(list.size() - 1, aVar2);
        a aVar3 = new a();
        aVar3.c = DetailEntity.j(8);
        aVar3.f7891f = 8L;
        List<a> list2 = this.mList;
        list2.add(list2.size() - 1, aVar3);
        a aVar4 = new a();
        aVar4.c = DetailEntity.j(7);
        aVar4.f7891f = 7L;
        List<a> list3 = this.mList;
        list3.add(list3.size() - 1, aVar4);
    }

    public void loadMember(long[] jArr) {
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.equal(MemberEntity_.isDelete, false);
        if (jArr != null) {
            queryBuilderL.in(MemberEntity_.bookId, jArr);
        }
        queryBuilderL.order(MemberEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List<MemberEntity> listR = queryD.find();
        queryD.close();
        boolean zIsNeedAppendBookName = isNeedAppendBookName(jArr);
        for (MemberEntity memberEntity : listR) {
            a aVar = new a();
            String string = memberEntity.name;
            if (zIsNeedAppendBookName) {
                StringBuilder sbW = f.w(string, " [");
                sbW.append(q.f(memberEntity.bookId));
                sbW.append("]");
                string = sbW.toString();
            }
            aVar.c = string;
            aVar.f7891f = memberEntity.id;
            this.mList.add(aVar);
        }
    }

    public void loadPre() {
        a aVar = new a();
        aVar.c = "正常（非应收应付）";
        aVar.f7891f = 1L;
        this.mList.add(aVar);
        a aVar2 = new a();
        aVar2.c = "应收应付";
        aVar2.f7891f = 2L;
        this.mList.add(aVar2);
    }

    public void loadShop(long[] jArr) {
        QueryBuilder queryBuilderL = h.n(ShopGroupEntity.class).l();
        queryBuilderL.equal(ShopGroupEntity_.isDelete, false);
        if (jArr != null) {
            queryBuilderL.in(ShopGroupEntity_.bookId, jArr);
        }
        Query queryD = queryBuilderL.build();
        List<ShopGroupEntity> listR = queryD.find();
        queryD.close();
        Collections.sort(listR);
        boolean zIsNeedAppendBookName = isNeedAppendBookName(jArr);
        for (ShopGroupEntity shopGroupEntity : listR) {
            a aVar = new a();
            String string = shopGroupEntity.name;
            if (zIsNeedAppendBookName) {
                StringBuilder sbW = f.w(string, " [");
                sbW.append(q.f(shopGroupEntity.bookId));
                sbW.append("]");
                string = sbW.toString();
            }
            aVar.c = string;
            aVar.f7891f = shopGroupEntity.id;
            aVar.f1093a = new ArrayList();
            List<ShopEntity> listF = shopGroupEntity.f();
            if (k0.a.C(listF)) {
                Collections.sort(listF);
                for (ShopEntity shopEntity : listF) {
                    b bVar = new b();
                    bVar.f7893b = shopEntity.id;
                    bVar.c = shopEntity.name;
                    aVar.f1093a.add(bVar);
                }
                this.mList.add(aVar);
            }
        }
        a aVar2 = new a();
        aVar2.c = "无商家";
        aVar2.f7891f = 0L;
        ArrayList arrayList = new ArrayList(1);
        b bVar2 = new b();
        bVar2.f7893b = 0L;
        bVar2.c = "无商家";
        arrayList.add(bVar2);
        aVar2.f1093a = arrayList;
        this.mList.add(aVar2);
    }

    public void loadTag(long[] jArr) {
        QueryBuilder queryBuilderL = h.n(TagGroupEntity.class).l();
        queryBuilderL.equal(TagGroupEntity_.isDelete, false);
        if (jArr != null) {
            queryBuilderL.in(TagGroupEntity_.bookId, jArr);
        }
        Query queryD = queryBuilderL.build();
        List<TagGroupEntity> listR = queryD.find();
        queryD.close();
        Collections.sort(listR);
        boolean zIsNeedAppendBookName = isNeedAppendBookName(jArr);
        for (TagGroupEntity tagGroupEntity : listR) {
            a aVar = new a();
            String string = tagGroupEntity.name;
            if (zIsNeedAppendBookName) {
                StringBuilder sbW = f.w(string, " [");
                sbW.append(q.f(tagGroupEntity.bookId));
                sbW.append("]");
                string = sbW.toString();
            }
            aVar.c = string;
            aVar.f7891f = tagGroupEntity.id;
            aVar.f1093a = new ArrayList();
            List<TagEntity> listF = tagGroupEntity.f();
            if (k0.a.C(listF)) {
                Collections.sort(listF);
                for (TagEntity tagEntity : listF) {
                    b bVar = new b();
                    bVar.f7893b = tagEntity.id;
                    bVar.c = tagEntity.name;
                    aVar.f1093a.add(bVar);
                }
                this.mList.add(aVar);
            }
        }
        a aVar2 = new a();
        aVar2.c = "无标签";
        aVar2.f7891f = 0L;
        ArrayList arrayList = new ArrayList(1);
        b bVar2 = new b();
        bVar2.f7893b = 0L;
        bVar2.c = "无标签";
        arrayList.add(bVar2);
        aVar2.f1093a = arrayList;
        this.mList.add(aVar2);
    }

    public void loadType(long[] jArr) {
        for (int i10 = 0; i10 <= 3; i10++) {
            int i11 = this.mDetailTypeMode;
            if ((i11 != 1 || i10 == 0) && ((i11 != 2 || i10 == 1) && (i11 != 3 || i10 == 0 || i10 == 1))) {
                QueryBuilder queryBuilderL = h.n(TypeEntity.class).l();
                queryBuilderL.equal(TypeEntity_.detailType, i10);
                queryBuilderL.equal(TypeEntity_.isDelete, false);
                if (jArr != null) {
                    queryBuilderL.in(TypeEntity_.bookId, jArr);
                }
                queryBuilderL.order(TypeEntity_.order, 0);
                Query queryD = queryBuilderL.build();
                List<TypeEntity> listR = queryD.find();
                queryD.close();
                boolean zIsNeedAppendBookName = isNeedAppendBookName(jArr);
                for (TypeEntity typeEntity : listR) {
                    a aVar = new a();
                    aVar.g = i10;
                    String string = typeEntity.name;
                    if (zIsNeedAppendBookName) {
                        StringBuilder sbW = f.w(string, " [");
                        sbW.append(q.f(typeEntity.bookId));
                        sbW.append("]");
                        string = sbW.toString();
                    }
                    aVar.c = string;
                    aVar.f7891f = typeEntity.id;
                    aVar.f1093a = new ArrayList();
                    QueryBuilder queryBuilderL2 = h.n(ItemTypeEntity.class).l();
                    queryBuilderL2.equal(ItemTypeEntity_.typeId, typeEntity.id);
                    queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
                    if (jArr != null) {
                        queryBuilderL2.in(ItemTypeEntity_.bookId, jArr);
                    }
                    queryBuilderL2.order(ItemTypeEntity_.order, 0);
                    Query queryD2 = queryBuilderL2.build();
                    List<ItemTypeEntity> listR2 = queryD2.find();
                    queryD2.close();
                    if (k0.a.C(listR2)) {
                        for (ItemTypeEntity itemTypeEntity : listR2) {
                            b bVar = new b();
                            bVar.d = i10;
                            bVar.f7893b = itemTypeEntity.id;
                            bVar.c = itemTypeEntity.name;
                            aVar.f1093a.add(bVar);
                        }
                        this.mList.add(aVar);
                    }
                }
            }
        }
        List<a> list = this.mList;
        if (list == null || list.size() != 1) {
            return;
        }
        this.mList.get(0).f1094b = true;
    }

    public int getDetailTypeMode() {
        return this.mDetailTypeMode;
    }

    public String getInit() {
        return this.mInit;
    }

    public List<a> getList() {
        if (this.mList == null) {
            this.mList = new ArrayList();
        }
        return this.mList;
    }

    public long[] getResult() {
        if (this.mList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z4 = true;
        if (this.mHasItem) {
            Iterator<a> it = this.mList.iterator();
            while (it.hasNext()) {
                List<b> list = it.next().f1093a;
                if (list != null) {
                    for (b bVar : list) {
                        if (bVar.f7892a) {
                            arrayList.add(Long.valueOf(bVar.f7893b));
                        } else {
                            z4 = false;
                        }
                    }
                }
            }
        } else {
            for (a aVar : this.mList) {
                if (aVar.d) {
                    arrayList.add(Long.valueOf(aVar.f7891f));
                } else {
                    z4 = false;
                }
            }
        }
        if (z4) {
            return null;
        }
        return k0.a.H(arrayList);
    }

    public int getType() {
        return this.mType;
    }

    public boolean isSelectAll() {
        return isSelectAll(this.mList);
    }

    public boolean isSelectAll(List<a> list) {
        if (list == null) {
            return true;
        }
        for (a aVar : list) {
            if (!aVar.d) {
                return false;
            }
            List list2 = aVar.f1093a;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!((b) it.next()).f7892a) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    public void loadData() {
    }

    public List<a> search(String str) {
        if (this.mList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.mHasItem) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (a aVar : this.mList) {
                List<b> list = aVar.f1093a;
                if (list != null) {
                    for (b bVar : list) {
                        if (o1.a.d(bVar.c, str)) {
                            a aVar2 = (a) linkedHashMap.get(aVar.c);
                            if (aVar2 == null) {
                                aVar2 = new a();
                                aVar2.f1094b = true;
                                aVar2.g = aVar.g;
                                aVar2.f7891f = aVar.f7891f;
                                aVar2.c = aVar.c;
                                aVar2.f1093a = new ArrayList();
                                linkedHashMap.put(aVar2.c, aVar2);
                            }
                            aVar2.f1093a.add(bVar);
                        }
                    }
                }
            }
            for (Map.Entry entry : ((java.util.Map<?, ?>) linkedHashMap).entrySet()) {
                updateGroupCheck((a) entry.getValue());
                arrayList.add((a) entry.getValue());
            }
        } else {
            for (a aVar3 : this.mList) {
                if (o1.a.d(aVar3.c, str)) {
                    arrayList.add(aVar3);
                }
            }
        }
        return arrayList;
    }

    public List<a> searchAll() {
        if (this.mHasItem) {
            for (a aVar : this.mList) {
                boolean zC = k0.a.C(aVar.f1093a);
                Iterator it = aVar.f1093a.iterator();
                boolean z4 = false;
                while (it.hasNext()) {
                    if (((b) it.next()).f7892a) {
                        z4 = true;
                    } else {
                        zC = false;
                    }
                }
                aVar.d = zC;
                if (!zC) {
                    aVar.f7890e = z4;
                }
            }
        }
        return new ArrayList(this.mList);
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mList.clear();
        long[] longArray = bundle.getLongArray("init");
        long[] longArray2 = bundle.getLongArray("init3");
        if (longArray2 == null) {
            QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
            queryBuilderL.equal(AccountBookEntity_.isDelete, false);
            Query queryD = queryBuilderL.build();
            long[] jArr = queryD.property(AccountBookEntity_.id).findLongs();
            queryD.close();
            longArray2 = jArr;
        }
        this.mInit = com.ledger.jz.utils.a.f(longArray);
        this.mType = bundle.getInt("init2");
        this.mDetailTypeMode = bundle.getInt("init4", 0);
        int i10 = this.mType;
        if (i10 == com.ledger.jz.R.string.detail_filter_type) {
            this.mHasItem = true;
            loadType(longArray2);
            initSelect(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.detail_filter_member) {
            loadMember(longArray2);
            initSelect2(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.detail_filter_account) {
            loadAccount(longArray2);
            initSelect2(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.detail_filter_from) {
            loadFrom();
            initSelect2(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.detail_filter_bx) {
            loadBx();
            initSelect2(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.budget_label) {
            loadBudget();
            initSelect2(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.pre_title) {
            loadPre();
            initSelect2(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.account_reconciliation) {
            loadCheck();
            initSelect2(longArray);
            return;
        }
        if (i10 == com.ledger.jz.R.string.detail_filter_tag) {
            this.mHasItem = true;
            loadTag(longArray2);
            initSelect(longArray);
        } else if (i10 == com.ledger.jz.R.string.book) {
            loadBook();
            initSelect2(longArray);
        } else if (i10 == com.ledger.jz.R.string.detail_filter_currency) {
            loadCurrency();
            initSelect2(longArray);
        } else if (i10 == com.ledger.jz.R.string.detail_shop_title) {
            this.mHasItem = true;
            loadShop(longArray2);
            initSelect(longArray);
        }
    }

    public void updateGroupCheck(a aVar) {
        boolean z4;
        boolean z7;
        List list = aVar.f1093a;
        Iterator it = list.iterator();
        while (true) {
            z4 = false;
            if (!it.hasNext()) {
                z7 = true;
                break;
            } else if (!((b) it.next()).f7892a) {
                z7 = false;
                break;
            }
        }
        if (!z7) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((b) it2.next()).f7892a) {
                    z4 = true;
                    break;
                }
            }
        }
        aVar.d = z7;
        aVar.f7890e = z4;
    }
}
