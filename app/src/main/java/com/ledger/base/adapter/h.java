package com.ledger.base.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GroupRecyclerAdapter f1103b;

    public h(GroupRecyclerAdapter groupRecyclerAdapter, RecyclerView.ViewHolder viewHolder) {
        this.f1103b = groupRecyclerAdapter;
        this.f1102a = viewHolder;
    }
    public final void onClick(View view) {
        GroupRecyclerAdapter groupRecyclerAdapter = this.f1103b;
        if (groupRecyclerAdapter.mOnChildClickListener != null) {
            int adapterPosition = this.f1102a.getAdapterPosition() - groupRecyclerAdapter.mHeaderCount;
            j groupChildPosition = groupRecyclerAdapter.getGroupChildPosition(adapterPosition);
            groupRecyclerAdapter.mOnChildClickListener.i(groupChildPosition.f1106a, groupChildPosition.f1107b, adapterPosition);
        }
    }
}
