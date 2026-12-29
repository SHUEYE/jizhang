package com.ledger.jz.detail;

import android.view.View;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.detail.vm.DetailCalendarViewModel;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarViewModel f1378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarActivity f1379b;

    public j(DetailCalendarActivity detailCalendarActivity, DetailCalendarViewModel detailCalendarViewModel) {
        this.f1379b = detailCalendarActivity;
        this.f1378a = detailCalendarViewModel;
    }
    public final void b(int i10, View view) {
        if (this.f1378a.isBatchMode()) {
            view.performClick();
            return;
        }
        DetailCalendarActivity detailCalendarActivity = this.f1379b;
        if (detailCalendarActivity.mMonthAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.ledger.base.adapter.j groupChildPosition = detailCalendarActivity.mMonthAdapter.getGroupChildPosition(i10);
            detailCalendarActivity.showItemEditDialog((DetailEntity) detailCalendarActivity.mMonthAdapter.getGroupList().get(groupChildPosition.f1106a).f1093a.get(groupChildPosition.f1107b));
        }
    }
}
