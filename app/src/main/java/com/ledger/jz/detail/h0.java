package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.vm.DetailListViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailListViewModel f1370b;
    public final /* synthetic */ DetailListActivity c;

    public /* synthetic */ h0(DetailListActivity detailListActivity, DetailListViewModel detailListViewModel, int i10) {
        this.f1369a = i10;
        this.c = detailListActivity;
        this.f1370b = detailListViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1369a) {
            case 0:
                DetailListActivity detailListActivity = this.c;
                detailListActivity.showContentLoading();
                DetailListViewModel detailListViewModel = this.f1370b;
                detailListViewModel.updateDate(-1);
                detailListActivity.mTimeBinding.tvTitle.setText(detailListViewModel.getDate(false));
                detailListActivity.setTitle(detailListViewModel.getDate(true));
                break;
            case 1:
                DetailListActivity detailListActivity2 = this.c;
                detailListActivity2.showContentLoading();
                DetailListViewModel detailListViewModel2 = this.f1370b;
                detailListViewModel2.updateDate(1);
                detailListActivity2.mTimeBinding.tvTitle.setText(detailListViewModel2.getDate(false));
                detailListActivity2.setTitle(detailListViewModel2.getDate(true));
                break;
            default:
                int i10 = com.ledger.jz.R.array.detail_list_sort;
                com.ledger.jz.widget.dialog.d.q(view, view.getContext().getResources().getStringArray(i10), 5, new f0(0, this));
                break;
        }
    }
}
