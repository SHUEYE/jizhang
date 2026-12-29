package com.ledger.jz.account.vm;

import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.setting.type.TypeIconActivity;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountIconViewModel extends BaseViewModel {
    public static final String BUTTON_MORE = "#more$";
    public final MutableLiveData<List<com.ledger.jz.setting.type.i>> mLiveData = new MutableLiveData<>();
    public boolean mLoadAllCustom = false;

    public ArrayList<String> getCustomFileNames() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.notEqual(AccountEntity_.deleteState, 2L);
        Property<AccountEntity> property = AccountEntity_.icon;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        queryBuilderL.endsWith(property, ".jpg", stringOrder);
        queryBuilderL.or();
        queryBuilderL.endsWith(property, ".png", stringOrder);
        Query queryD = queryBuilderL.build();
        PropertyQuery propertyQuery = (queryD).property(property);
        if (property.type != String.class) {
            throw new RuntimeException("Reserved for string properties, but got " + property);
        }
        propertyQuery.distinct(stringOrder);
        String[] strArrA = propertyQuery.findStrings();
        queryD.close();
        ArrayList<String> arrayList = new ArrayList<>();
        if (strArrA != null) {
            for (String str : strArrA) {
                if (com.ledger.jz.core.state.l.s(h1.a.r(str))) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<com.ledger.jz.setting.type.i> getIconList(boolean z4) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList<String> customFileNames = getCustomFileNames();
        if (k0.a.C(customFileNames)) {
            if (z4 || customFileNames.size() <= 10) {
                arrayList = new ArrayList(customFileNames.size());
                Iterator<String> it = customFileNames.iterator();
                while (it.hasNext()) {
                    arrayList.add(new com.ledger.jz.setting.type.h(it.next(), 0));
                }
            } else {
                arrayList = new ArrayList(10);
                for (int i10 = 0; i10 < 9; i10++) {
                    arrayList.add(new com.ledger.jz.setting.type.h(customFileNames.get(i10), 0));
                }
                arrayList.add(new com.ledger.jz.setting.type.h(BUTTON_MORE, com.ledger.jz.R.drawable.ic_more_account_icon));
            }
            arrayList2.add(new com.ledger.jz.setting.type.i("自定义", arrayList));
        }
        arrayList2.add(new com.ledger.jz.setting.type.i("通用", TypeIconActivity.mapToList(com.ledger.jz.core.db.a.j("通用", true))));
        arrayList2.add(new com.ledger.jz.setting.type.i("互联网", TypeIconActivity.mapToList(com.ledger.jz.core.db.a.j("互联网", true))));
        arrayList2.add(new com.ledger.jz.setting.type.i("银行", TypeIconActivity.mapToList(com.ledger.jz.core.db.a.j("银行", true))));
        return arrayList2;
    }

    public MutableLiveData<List<com.ledger.jz.setting.type.i>> getLiveData() {
        return this.mLiveData;
    }
    public void loadData() {
        com.ledger.jz.core.util.g.a(new a8.c(23, this));
    }

    public void setLoadAllCustom(boolean z4) {
        this.mLoadAllCustom = z4;
    }
}
