package com.ledger.jz.detail;

import android.content.Context;
import android.view.View;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailSplitViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements View.OnClickListener {
    public DetailSplitActivity _outer() { return this.f1366a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailSplitActivity.ViewHolder f1366a;

    public g1(DetailSplitActivity.ViewHolder viewHolder) {
        this.f1366a = viewHolder;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        DetailSplitActivity.ViewHolder viewHolder = this.f1366a;
        int adapterPosition = viewHolder.getAdapterPosition();
        com.ledger.jz.detail.vm.k item = this.f1366a._outer().mAdapter.getItem(adapterPosition);
        if (item != null) {
            DetailSplitActivity detailSplitActivity = this.f1366a._outer();
            ((SelectDialogWrapActivity) detailSplitActivity).mSelectDialog = AccountSelectDialog.showDialog((Context) detailSplitActivity.getActivity(), false, ((DetailSplitViewModel) this.f1366a._outer().getViewModel()).getDetailEntity().accountBook.getTargetId(), (com.ledger.jz.detail.selector.base.b) new Detail_F1(this, item, adapterPosition));
        }
    }
}
