package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.vm.DetailSplitViewModel;
import com.ledger.jz.detail.widget.DetailRemarkDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements View.OnClickListener {
    public DetailSplitActivity _outer() { return this.f1400a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailSplitActivity.ViewHolder f1400a;

    public n1(DetailSplitActivity.ViewHolder viewHolder) {
        this.f1400a = viewHolder;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        DetailSplitActivity.ViewHolder viewHolder = this.f1400a;
        int adapterPosition = viewHolder.getAdapterPosition();
        com.ledger.jz.detail.vm.k item = this.f1400a._outer().mAdapter.getItem(adapterPosition);
        if (item != null) {
            DetailRemarkDialog.show(this.f1400a._outer().getActivity(), item.d, ((DetailSplitViewModel) this.f1400a._outer().getViewModel()).getDetailEntity().detailType, new m1(this, item, adapterPosition));
        }
    }
}
