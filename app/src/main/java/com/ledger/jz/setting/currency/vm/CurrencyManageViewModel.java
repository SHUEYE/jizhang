package com.ledger.jz.setting.currency.vm;

import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.jz.core.db.q;
import com.ledger.jz.account.vm.e;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.CurrencyEntity_;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.base.i;
import com.ledger.jz.setting.currency.c;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import n4.a;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class CurrencyManageViewModel extends BaseManageViewModel<i, CurrencyEntity> {
    public static void updateBaseCurrency(int i10) {
        h.I(new a(i10));
        m.h();
    }
    public void copyToOtherBook(Collection<CurrencyEntity> collection, long j3) {
    }
    public boolean hasGroup() {
        return false;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void loadData() {
        List<CurrencyEntity> listM = q.m();
        ArrayList arrayList = new ArrayList(listM.size());
        for (CurrencyEntity currencyEntity : listM) {
            if (!c.i((int) currencyEntity.id)) {
                arrayList.add(currencyEntity);
            }
        }
        this.mChildLiveData.setValue(arrayList);
    }

    /* JADX DEBUG: Method merged with bridge method: moveDetail(Lcom/ledger/jz/setting/base/h;Lcom/ledger/jz/setting/base/h;Z)V */
    public void moveDetail(CurrencyEntity currencyEntity, CurrencyEntity currencyEntity2, boolean z4) {
    }
    public List<CurrencyEntity> searchKeyword(String str) {
        QueryBuilder queryBuilderL = h.n(CurrencyEntity.class).l();
        Property<CurrencyEntity> property = CurrencyEntity_.isDelete;
        e.d(queryBuilderL, property, false, property);
        queryBuilderL.notEqual(CurrencyEntity_.id, d.s().a().currency);
        Property<CurrencyEntity> property2 = CurrencyEntity_.name;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_INSENSITIVE;
        queryBuilderL.contains(property2, str, stringOrder);
        queryBuilderL.or();
        queryBuilderL.contains(CurrencyEntity_.code, str, stringOrder);
        queryBuilderL.order(CurrencyEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List<CurrencyEntity> listR = queryD.find();
        queryD.close();
        return listR;
    }
    public void updateChildToDB(Collection<CurrencyEntity> collection) {
        h.n(CurrencyEntity.class).k(collection);
    }
}
