package com.ledger.jz.detail.adapter;

import android.view.View;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {
    public DetailSelectListAdapter _outer() { return this.f1302a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailSelectListAdapter.ViewHolder f1302a;

    public d(DetailSelectListAdapter.ViewHolder viewHolder) {
        this.f1302a = viewHolder;
    }
    public final void onClick(View view) {
        DetailSelectListAdapter.ViewHolder viewHolder = this.f1302a;
        int adapterPosition = viewHolder.getAdapterPosition() - ((BaseObjectRecyclerViewAdapter) this.f1302a._outer()).mHeaderCount;
        this.f1302a._outer().mCheckBoxClickListener.k(view, adapterPosition, this.f1302a._outer().getItem(adapterPosition), 0);
    }
}
