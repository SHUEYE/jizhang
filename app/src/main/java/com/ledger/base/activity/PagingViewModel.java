package com.ledger.base.activity;

import a8.c;
import androidx.lifecycle.MutableLiveData;
import java.util.List;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PagingViewModel<Data> extends BaseViewModel {
    public int mCurrentPage = 0;
    public int mLimit = 300;
    public boolean mHasMoreData = true;
    public final MutableLiveData<List<Data>> mLiveData = new MutableLiveData<>();

    public int getCurrentPage() {
        return this.mCurrentPage;
    }

    public int getLimit() {
        return this.mLimit;
    }

    public MutableLiveData<List<Data>> getLiveData() {
        return this.mLiveData;
    }

    public boolean hasMoreData() {
        return this.mHasMoreData;
    }
    public void loadData() {
        g.a(new c(14, this));
    }

    public void loadMore() {
        this.mCurrentPage++;
        loadData();
    }

    public abstract List<Data> loadPageData(int i10, int i11);

    public void setCurrentPage(int i10) {
        this.mCurrentPage = i10;
    }

    public void setLimit(int i10) {
        this.mLimit = i10;
    }
}
