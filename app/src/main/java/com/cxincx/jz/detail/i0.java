package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.detail.vm.DetailListViewModel;
import com.cxincx.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailListViewModel f1375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailListActivity f1376b;

    public i0(DetailListActivity detailListActivity, DetailListViewModel detailListViewModel) {
        this.f1376b = detailListActivity;
        this.f1375a = detailListViewModel;
    }
    public final void b(int i10, View view) {
        DetailListViewModel detailListViewModel = this.f1375a;
        if (detailListViewModel.isBatchMode()) {
            view.performClick();
            return;
        }
        boolean zIsYearDate = detailListViewModel.isYearDate();
        DetailListActivity detailListActivity = this.f1376b;
        if (!zIsYearDate) {
            if (detailListActivity.mMonthAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
                com.cxincx.base.adapter.j groupChildPosition = detailListActivity.mMonthAdapter.getGroupChildPosition(i10);
                detailListActivity.showItemEditDialog((DetailEntity) detailListActivity.mMonthAdapter.getGroupList().get(groupChildPosition.f1106a).f1093a.get(groupChildPosition.f1107b));
                return;
            }
            return;
        }
        if (detailListActivity.mYearAdapter.isParentItem(i10)) {
            view.performClick();
            return;
        }
        int parentItemPosition = detailListActivity.mYearAdapter.getParentItemPosition(i10);
        detailListActivity.showItemEditDialog((DetailEntity) ((com.cxincx.jz.detail.vm.f) detailListActivity.mYearAdapter.getGroupList().get(parentItemPosition)).f1093a.get(detailListActivity.mYearAdapter.getChildItemPosition(i10)));
    }
}
