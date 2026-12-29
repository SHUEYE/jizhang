package com.ledger.jz.detail;

import android.view.View;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.detail.vm.DetailCalendarViewModel;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarViewModel f1384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarActivity f1385b;

    public k(DetailCalendarActivity detailCalendarActivity, DetailCalendarViewModel detailCalendarViewModel) {
        this.f1385b = detailCalendarActivity;
        this.f1384a = detailCalendarViewModel;
    }
    public final void e(int i10, View view) {
        DetailCalendarActivity detailCalendarActivity = this.f1385b;
        GroupRecyclerAdapter.ItemType itemType = detailCalendarActivity.mMonthAdapter.getItemType(i10);
        GroupRecyclerAdapter.ItemType itemType2 = GroupRecyclerAdapter.ItemType.GROUP_TITLE;
        DetailCalendarViewModel detailCalendarViewModel = this.f1384a;
        if (itemType == itemType2) {
            if (k0.a.C(detailCalendarActivity.mMonthAdapter.getGroup(detailCalendarActivity.mMonthAdapter.getGroupChildPosition(i10).f1106a).f1093a)) {
                detailCalendarViewModel.sort(detailCalendarActivity.mMonthAdapter.getGroupList().get(0).f1093a);
                detailCalendarActivity.mMonthAdapter.notifyItemRangeChanged(0, detailCalendarActivity.mMonthAdapter.getItemCount());
                detailCalendarActivity.mBinding.fab.performHapticFeedback(3);
                return;
            }
            return;
        }
        com.ledger.base.adapter.j groupChildPosition = detailCalendarActivity.mMonthAdapter.getGroupChildPosition(i10);
        DetailEntity detailEntity = (DetailEntity) detailCalendarActivity.mMonthAdapter.getGroup(groupChildPosition.f1106a).f1093a.get(groupChildPosition.f1107b);
        if (!detailCalendarViewModel.isBatchMode()) {
            DetailCreateStarter.startToEdit(detailCalendarActivity.getActivity(), detailEntity);
        } else {
            detailCalendarViewModel.selectItem(detailEntity);
            detailCalendarActivity.mMonthAdapter.notifyItemChanged(i10);
        }
    }
}
