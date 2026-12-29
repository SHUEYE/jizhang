package com.ledger.jz.detail.base;

import com.ledger.jz.entity.DetailEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseDetailListViewModel extends BaseBatchEditViewModel {
    public static final int SORT_AMOUNT_ASC = 3;
    public static final int SORT_AMOUNT_DESC = 2;
    public static final int SORT_DATE_ASC = 1;
    public static final int SORT_DATE_DESC = 0;
    public List<DetailEntity> mDetailList;
    public int mSortType = 0;

    public String getCountText() {
        List<DetailEntity> list = this.mDetailList;
        return getString(com.ledger.jz.R.string.detail_sort_amount, Integer.valueOf(list == null ? 0 : list.size()));
    }

    public List<DetailEntity> getDetailList() {
        return this.mDetailList;
    }

    public String getSortText() {
        return getCountText() + " " + getStringArray(com.ledger.jz.R.array.detail_list_sort)[this.mSortType];
    }

    public boolean isSortByAmount() {
        int i10 = this.mSortType;
        return i10 == 3 || i10 == 2;
    }

    public void sortList() {
        Collections.sort(this.mDetailList, new e(this));
    }
}
