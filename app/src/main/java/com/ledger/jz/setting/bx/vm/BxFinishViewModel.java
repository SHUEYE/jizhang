package com.ledger.jz.setting.bx.vm;

import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.vm.f;
import com.ledger.jz.setting.recycle.j;
import java.util.List;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class BxFinishViewModel extends BaseViewModel {
    public final MutableLiveData<List<f>> mDetailList = new MutableLiveData<>();
    public DetailFilterModel mFilterModel = null;
    public long mBookId = d.c();

    public long getBookId() {
        return this.mBookId;
    }

    public MutableLiveData<List<f>> getDetailList() {
        return this.mDetailList;
    }

    public DetailFilterModel getFilterModel() {
        return this.mFilterModel;
    }
    public void loadData() {
        g.a(new j(28, this));
    }

    public void setBookId(long j3) {
        this.mBookId = j3;
    }

    public void setFilterModel(DetailFilterModel detailFilterModel) {
        this.mFilterModel = detailFilterModel;
    }
}
