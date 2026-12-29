package com.cxincx.base.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseObjectRecyclerViewAdapter f1100b;

    public d(BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter, RecyclerView.ViewHolder viewHolder) {
        this.f1100b = baseObjectRecyclerViewAdapter;
        this.f1099a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        int adapterPosition = this.f1099a.getAdapterPosition();
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.f1100b;
        int i10 = adapterPosition - baseObjectRecyclerViewAdapter.mHeaderCount;
        return baseObjectRecyclerViewAdapter.mOnItemLongClickListener.n(i10, baseObjectRecyclerViewAdapter.getItemViewType(i10), baseObjectRecyclerViewAdapter.getItem(i10));
    }
}
