package com.ledger.base.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseObjectRecyclerViewAdapter f1098b;

    public c(BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter, RecyclerView.ViewHolder viewHolder) {
        this.f1098b = baseObjectRecyclerViewAdapter;
        this.f1097a = viewHolder;
    }
    public final void onClick(View view) {
        int adapterPosition = this.f1097a.getAdapterPosition();
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.f1098b;
        int i10 = adapterPosition - baseObjectRecyclerViewAdapter.mHeaderCount;
        baseObjectRecyclerViewAdapter.mOnItemClickListener.k(view, i10, baseObjectRecyclerViewAdapter.getItem(i10), baseObjectRecyclerViewAdapter.getItemViewType(i10));
    }
}
