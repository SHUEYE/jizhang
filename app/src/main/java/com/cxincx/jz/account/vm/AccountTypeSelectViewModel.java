package com.cxincx.jz.account.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.account.t0;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.AccountGroupEntity;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountTypeSelectViewModel extends BaseViewModel {
    public boolean mAccountEditMode = false;
    public final MutableLiveData<List<t0>> mLiveData = new MutableLiveData<>();

    public String deleteTag(AccountGroupEntity accountGroupEntity) {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.type, accountGroupEntity.id);
        queryBuilderL.notEqual(AccountEntity_.deleteState, 2L);
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(AccountEntity_.name).findStrings();
        queryD.close();
        if (strArrA == null || strArrA.length <= 0) {
            com.cxincx.jz.core.db.h.n(AccountGroupEntity.class).p(accountGroupEntity);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = strArrA.length;
        int i10 = 0;
        while (i10 < length) {
            String str = strArrA[i10];
            i10++;
            sb.append(i10);
            sb.append(". ");
            sb.append(str);
            sb.append("\n");
        }
        return sb.toString();
    }

    public MutableLiveData<List<t0>> getLiveData() {
        return this.mLiveData;
    }

    public boolean isAccountEditMode() {
        return this.mAccountEditMode;
    }
    public void loadData() {
        com.cxincx.jz.core.util.g.a(new a8.c(26, this));
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mAccountEditMode = bundle.getBoolean("init");
    }
}
