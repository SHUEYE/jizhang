package com.ledger.jz.account.vm;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.p;
import com.ledger.jz.core.db.q;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.DetailEntity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountFragmentViewModel extends AccountManageViewModel {
    public boolean mHideAmount;
    public final MutableLiveData<k> mSumModelLiveData = new MutableLiveData<>();
    public long mMaskId = -1;

    public AccountFragmentViewModel() {
        setShowHidden(false);
        this.mHideAmount = com.ledger.jz.core.state.d.b("hide_account_amount", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAccountAmount(@NonNull List<j> list) {
        AccountEntity accountEntityK;
        int i10;
        k kVar = new k();
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        queryBuilderL.equal(AccountEntity_.isHide, true);
        q.a(queryBuilderL, 0L);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (!listR.isEmpty() && !com.ledger.jz.utils.a.f2408b) {
            j8.a aVarN = com.ledger.jz.core.db.h.n(DetailEntity.class);
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((AccountEntity) it.next()).f(aVarN, null, null, false);
            }
        }
        j jVar = new j(-1);
        jVar.f1093a = listR;
        ArrayList<j> arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(jVar);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (j jVar2 : arrayList) {
            List<AccountEntity> list2 = jVar2.f1093a;
            if (!k0.a.B(list2)) {
                for (AccountEntity accountEntity : list2) {
                    if (accountEntity.isRecordNetAssets) {
                        arrayList2.add(Long.valueOf(accountEntity.id));
                        double d = accountEntity.balance;
                        if (d >= 0.0d || !((i10 = accountEntity.type) == 2 || i10 == 7)) {
                            kVar.f1229a += d;
                        } else {
                            kVar.f1230b = (d * (-1.0d)) + kVar.f1230b;
                        }
                    } else {
                        arrayList3.add(Long.valueOf(accountEntity.id));
                    }
                }
                if (jVar2.d == 2 && list2.size() > 1 && (accountEntityK = q.K(com.ledger.jz.core.state.d.c())) != null) {
                    this.mMaskId = accountEntityK.id;
                }
            }
        }
        p pVarK = q.k(k0.a.H(arrayList2), null, null);
        p pVarK2 = q.k(k0.a.H(arrayList3), null, null);
        kVar.d = pVarK.f327b + pVarK2.f327b;
        kVar.f1231e = pVarK.f326a + pVarK2.f326a;
        if (!com.ledger.jz.core.state.d.s().bxNotInclude) {
            kVar.f1229a += pVarK.f327b;
        }
        kVar.c = kVar.f1229a - kVar.f1230b;
        this.mSumModelLiveData.postValue(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccountHide() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.hideType, 1L);
        Query queryD = queryBuilderL.build();
        List<AccountEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            ArrayList arrayList = new ArrayList();
            for (AccountEntity accountEntity : listR) {
                boolean z4 = accountEntity.isHide;
                accountEntity.f(com.ledger.jz.core.db.h.n(DetailEntity.class), null, null, false);
                boolean zH = com.ledger.jz.core.util.d.h(accountEntity.balanceCurrency, 0.0d);
                if (z4 != zH) {
                    accountEntity.isHide = zH;
                    arrayList.add(accountEntity);
                    j7.c.a("update auto hide:" + accountEntity.name + " " + accountEntity.isHide);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            com.ledger.jz.core.db.h.n(AccountEntity.class).k(arrayList);
            da.e.b().e(new z2.a());
        }
    }

    public long getMaskId() {
        return this.mMaskId;
    }

    public MutableLiveData<k> getSumModelLiveData() {
        return this.mSumModelLiveData;
    }

    public boolean isHideAmount() {
        return this.mHideAmount;
    }
    public void loadData() {
        j7.c.a("AccountFragmentViewModel loadData");
        this.mMaskId = -1L;
        com.ledger.jz.core.util.g.a(new a8.c(20, this));
    }

    public void setHideAmount(boolean z4) {
        this.mHideAmount = z4;
        com.ledger.jz.core.state.d.A(Boolean.valueOf(z4), "hide_account_amount");
        MutableLiveData<k> mutableLiveData = this.mSumModelLiveData;
        mutableLiveData.setValue(mutableLiveData.getValue());
    }

    public void updateExpand() {
        List<j> value = getAccountGroupModelLiveData().getValue();
        if (k0.a.C(value)) {
            com.ledger.jz.core.util.g.a(new com.ledger.jz.core.db.b(value, 2));
        }
    }
}
