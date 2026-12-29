package com.ledger.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.TemplateEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailTemplateViewModel extends BaseViewModel {
    public final MutableLiveData<List<TemplateEntity>> mLiveData = new MutableLiveData<>();
    public long mBookId = com.ledger.jz.core.state.d.s().a().id;

    public static long getAllCount() {
        return com.ledger.jz.core.db.h.n(TemplateEntity.class).c(0L);
    }

    public long getBookId() {
        return this.mBookId;
    }

    public MutableLiveData<List<TemplateEntity>> getLiveData() {
        return this.mLiveData;
    }
    public void loadData() {
        com.ledger.jz.core.util.g.a(new d(2, this));
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        this.mBookId = bundle.getLong("init", com.ledger.jz.core.state.d.s().a().id);
    }
}
