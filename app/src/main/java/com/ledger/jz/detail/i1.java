package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.selector.TypeSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailSplitViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 implements View.OnClickListener {
    public DetailSplitActivity _outer() { return this.f1377a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailSplitActivity.ViewHolder f1377a;

    public i1(DetailSplitActivity.ViewHolder viewHolder) {
        this.f1377a = viewHolder;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        DetailSplitActivity.ViewHolder viewHolder = this.f1377a;
        int adapterPosition = viewHolder.getAdapterPosition();
        com.ledger.jz.detail.vm.k item = this.f1377a._outer().mAdapter.getItem(adapterPosition);
        if (item != null) {
            DetailSplitActivity detailSplitActivity = this.f1377a._outer();
            ((SelectDialogWrapActivity) detailSplitActivity).mSelectDialog = TypeSelectDialog.showDialog(detailSplitActivity.getActivity(), ((DetailSplitViewModel) this.f1377a._outer().getViewModel()).getDetailEntity().detailType, ((DetailSplitViewModel) this.f1377a._outer().getViewModel()).getDetailEntity().accountBook.getTargetId(), new DetailH1(this, item, adapterPosition));
        }
    }
}
