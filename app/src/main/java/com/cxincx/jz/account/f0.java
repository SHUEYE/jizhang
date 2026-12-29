package com.cxincx.jz.account;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements com.cxincx.base.adapter.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountFragment f1152a;

    public f0(AccountFragment accountFragment) {
        this.f1152a = accountFragment;
    }
    public final void a(RecyclerView.ViewHolder viewHolder) {
        AccountFragment accountFragment = this.f1152a;
        if (accountFragment.mAdapter.canDragSort(viewHolder.getAdapterPosition() - accountFragment.mBinding.rvList.getHeaderCount())) {
            accountFragment.mBinding.rvList.startDrag(viewHolder);
        }
    }
}
