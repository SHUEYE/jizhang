package com.cxincx.jz.detail;

import android.content.DialogInterface;
import com.cxincx.jz.detail.vm.DetailRefundListViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailRefundListActivity f1310b;

    public b1(DetailRefundListActivity detailRefundListActivity, int i10) {
        this.f1310b = detailRefundListActivity;
        this.f1309a = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        DetailRefundListActivity detailRefundListActivity = this.f1310b;
        DetailRefundListViewModel detailRefundListViewModel = (DetailRefundListViewModel) detailRefundListActivity.getViewModel();
        int i11 = this.f1309a;
        detailRefundListViewModel.remove(i11);
        detailRefundListActivity.mAdapter.notifyItemRemoved(i11);
        detailRefundListActivity.updateTitle();
    }
}
