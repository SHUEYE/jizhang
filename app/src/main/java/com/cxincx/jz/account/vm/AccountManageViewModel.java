package com.cxincx.jz.account.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.DetailEntity;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AccountManageViewModel extends BaseViewModel {
    public static final int SHOW_ALL = 0;
    public static final int SHOW_NOT_BORROW = 2;
    public static final int SHOW_NOT_CREDIT_BORROW = 5;
    public static final int SHOW_ONLY_BORROW = 1;
    public static final int SHOW_ONLY_CREDIT = 4;
    public static final int SHOW_ONLY_HIDE = 3;
    public List<j> mAllData;
    public int mShowType = 0;
    public boolean isShowHidden = true;
    public boolean isShowAmount = true;
    public int showGroupIfItemCountMoreThen = 0;
    public long bookId = -1;
    public final MutableLiveData<List<j>> mAccountGroupModelLiveData = new MutableLiveData<>();

    public MutableLiveData<List<j>> getAccountGroupModelLiveData() {
        return this.mAccountGroupModelLiveData;
    }

    public int getShowType() {
        return this.mShowType;
    }
    public void loadData() {
        com.cxincx.jz.core.util.g.a(new a8.c(25, this));
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01c6  */
    public List<j> loadList() {
        ArrayList arrayList = new ArrayList();
        if (com.cxincx.jz.utils.a.f2408b) {
            return arrayList;
        }
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        q.a(queryBuilderL, this.bookId);
        int i10 = com.cxincx.jz.core.state.d.s().accountSort;
        if (i10 == 0) {
            queryBuilderL.order(AccountEntity_.order, 0);
        }
        if (!this.isShowHidden && this.mShowType != 3) {
            queryBuilderL.equal(AccountEntity_.isHide, false);
        }
        int i11 = this.mShowType;
        if (i11 == 1) {
            queryBuilderL.equal(AccountEntity_.type, 7L);
        } else if (i11 == 2) {
            queryBuilderL.notEqual(AccountEntity_.type, 7L);
        } else if (i11 == 3) {
            queryBuilderL.equal(AccountEntity_.isHide, true);
        } else if (i11 == 4) {
            queryBuilderL.equal(AccountEntity_.type, 2L);
        } else if (i11 == 5) {
            Property<AccountEntity> property = AccountEntity_.type;
            queryBuilderL.notEqual(property, 2L);
            queryBuilderL.notEqual(property, 7L);
        }
        boolean z4 = this.isShowHidden && this.mShowType != 3;
        if (z4) {
            queryBuilderL.equal(AccountEntity_.isHide, false);
        }
        Query queryD = queryBuilderL.build();
        List<AccountEntity> listR = queryD.find();
        HashMap map = new HashMap();
        for (AccountEntity accountEntity : listR) {
            if (map.containsKey(Integer.valueOf(accountEntity.type))) {
                ((j) map.get(Integer.valueOf(accountEntity.type))).f1093a.add(accountEntity);
            } else {
                j jVar = new j(accountEntity.type);
                if (z4) {
                    jVar.f1094b = true;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(accountEntity);
                jVar.f1093a = arrayList2;
                map.put(Integer.valueOf(accountEntity.type), jVar);
            }
        }
        if (z4) {
            queryD.setParameter(AccountEntity_.isHide, true);
            List listR2 = queryD.find();
            if (k0.a.C(listR2)) {
                j jVar2 = new j(-1);
                jVar2.f1093a = listR2;
                jVar2.f1094b = map.size() == 0;
                map.put(-1, jVar2);
            }
        }
        queryD.close();
        for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
            List<AccountEntity> list = ((j) entry.getValue()).f1093a;
            if (list.size() > this.showGroupIfItemCountMoreThen) {
                j jVar3 = (j) entry.getValue();
                if (this.isShowAmount) {
                    j8.a aVarN = com.cxincx.jz.core.db.h.n(DetailEntity.class);
                    double d = 0.0d;
                    for (AccountEntity accountEntity2 : list) {
                        if (accountEntity2.type == 2) {
                            accountEntity2.j();
                        }
                        accountEntity2.f(aVarN, null, null, false);
                        if (accountEntity2.isRecordNetAssets) {
                            d += accountEntity2.balance;
                        }
                    }
                    jVar3.f1227e = d;
                }
                for (AccountEntity accountEntity3 : list) {
                    accountEntity3.i();
                    l lVarS = accountEntity3.s();
                    accountEntity3.showCreditFeeMark = (lVarS == null || lVarS.f1232a) ? false : true;
                }
                if (jVar3.d != 2) {
                    if (i10 == 2) {
                        Collections.sort(jVar3.f1093a, new com.airbnb.lottie.parser.moshi.c(3));
                    } else if (i10 == 1) {
                        Collections.sort(jVar3.f1093a, new com.airbnb.lottie.parser.moshi.c(4));
                    }
                } else if (o1.a.f7875i && AppConfigEntity.a("credit_sort_auto", false)) {
                    Collections.sort(jVar3.f1093a, new com.airbnb.lottie.parser.moshi.c(1));
                } else if (AppConfigEntity.a("credit_sort_auto_amount", false)) {
                    Collections.sort(jVar3.f1093a, new com.airbnb.lottie.parser.moshi.c(2));
                } else if (i10 == 2) {
                    Collections.sort(jVar3.f1093a, new com.airbnb.lottie.parser.moshi.c(3));
                } else if (i10 == 1) {
                    Collections.sort(jVar3.f1093a, new com.airbnb.lottie.parser.moshi.c(4));
                }
                arrayList.add(jVar3);
            }
        }
        Collections.sort(arrayList);
        this.mAllData = new ArrayList(arrayList);
        this.mAccountGroupModelLiveData.postValue(arrayList);
        return arrayList;
    }

    public List<j> query(String str) {
        if (this.mAllData == null) {
            return null;
        }
        ArrayList<AccountEntity> arrayList = new ArrayList();
        Iterator<j> it = this.mAllData.iterator();
        while (it.hasNext()) {
            List<AccountEntity> list = it.next().f1093a;
            if (k0.a.C(list)) {
                for (AccountEntity accountEntity : list) {
                    String str2 = accountEntity.name;
                    if (str2 != null && str2.contains(str)) {
                        arrayList.add(accountEntity);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        j jVar = new j(-2);
        jVar.c = "搜索结果";
        jVar.f1093a = arrayList;
        jVar.f1094b = true;
        if (this.isShowAmount) {
            double d = 0.0d;
            for (AccountEntity accountEntity2 : arrayList) {
                if (accountEntity2.isRecordNetAssets) {
                    d += accountEntity2.balance;
                }
            }
            jVar.f1227e = d;
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(jVar);
        return arrayList2;
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mShowType = bundle.getInt("init", 0);
        this.bookId = bundle.getLong("init2", -1L);
    }

    public void setShowAmount(boolean z4) {
        this.isShowAmount = z4;
    }

    public void setShowGroupIfItemCountMoreThen(int i10) {
        this.showGroupIfItemCountMoreThen = i10;
    }

    public void setShowHidden(boolean z4) {
        this.isShowHidden = z4;
    }
}
