package com.ledger.jz.detail;

import android.view.View;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.detail.vm.DetailListViewModel;
import com.ledger.jz.entity.DetailEntity;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailListViewModel f1380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailListActivity f1381b;

    public j0(DetailListActivity detailListActivity, DetailListViewModel detailListViewModel) {
        this.f1381b = detailListActivity;
        this.f1380a = detailListViewModel;
    }
    public final void e(int i10, View view) {
        DetailListViewModel detailListViewModel = this.f1380a;
        boolean zIsYearDate = detailListViewModel.isYearDate();
        DetailListActivity detailListActivity = this.f1381b;
        if (zIsYearDate) {
            if (detailListActivity.mYearAdapter.isParentItem(i10)) {
                detailListActivity.mYearAdapter.handleOnClickParent(i10);
                return;
            }
            int parentItemPosition = detailListActivity.mYearAdapter.getParentItemPosition(i10);
            DetailEntity detailEntity = (DetailEntity) ((com.ledger.jz.detail.vm.f) detailListActivity.mYearAdapter.getGroupList().get(parentItemPosition)).f1093a.get(detailListActivity.mYearAdapter.getChildItemPosition(i10));
            if (!detailListViewModel.isBatchMode()) {
                detailListActivity.startEdit(detailEntity);
                return;
            } else {
                detailListViewModel.selectItem(detailEntity);
                detailListActivity.mYearAdapter.notifyItemChanged(i10);
                return;
            }
        }
        if (detailListActivity.mMonthAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.ledger.base.adapter.j groupChildPosition = detailListActivity.mMonthAdapter.getGroupChildPosition(i10);
            DetailEntity detailEntity2 = (DetailEntity) detailListActivity.mMonthAdapter.getGroup(groupChildPosition.f1106a).f1093a.get(groupChildPosition.f1107b);
            if (!detailListViewModel.isBatchMode()) {
                detailListActivity.startEdit(detailEntity2);
                return;
            } else {
                detailListViewModel.selectItem(detailEntity2);
                detailListActivity.mMonthAdapter.notifyItemChanged(i10);
                return;
            }
        }
        if (detailListViewModel.isSortByAmount() || detailListViewModel.isBatchMode()) {
            return;
        }
        List list = detailListActivity.mMonthAdapter.getGroup(detailListActivity.mMonthAdapter.getGroupChildPosition(i10).f1106a).f1093a;
        if (k0.a.C(list)) {
            DetailEntity detailEntity3 = (DetailEntity) list.get(0);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(detailEntity3.time);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5));
            DetailCreateStarter.startToCreateNew(detailListActivity.getActivity(), calendar2.getTimeInMillis());
        }
    }
}
