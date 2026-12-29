package com.cxincx.jz.detail.adapter;

import android.view.View;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {
    public DetailReconciliationListAdapter _outer() { return this.f1301a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailReconciliationListAdapter.ViewHolder f1301a;

    public c(DetailReconciliationListAdapter.ViewHolder viewHolder) {
        this.f1301a = viewHolder;
    }
    public final void onClick(View view) {
        DetailReconciliationListAdapter.ViewHolder viewHolder = this.f1301a;
        int adapterPosition = viewHolder.getAdapterPosition() - ((BaseObjectRecyclerViewAdapter) this.f1301a._outer()).mHeaderCount;
        DetailEntity item = this.f1301a._outer().getItem(adapterPosition);
        if (item != null) {
            this.f1301a._outer().mCheckBoxClickListener.k(view, adapterPosition, item, 0);
        }
    }
}
