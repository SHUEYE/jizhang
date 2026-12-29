package com.cxincx.jz.detail.selector;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.cxincx.base.adapter.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountSelectDialog f1484a;

    public c(AccountSelectDialog accountSelectDialog) {
        this.f1484a = accountSelectDialog;
    }
    public final void a(RecyclerView.ViewHolder viewHolder) {
        AccountSelectDialog accountSelectDialog = this.f1484a;
        if (accountSelectDialog.mAdapter.canDragSort(viewHolder.getAdapterPosition())) {
            accountSelectDialog.mBinding.rvList.startDrag(viewHolder);
        }
    }
}
