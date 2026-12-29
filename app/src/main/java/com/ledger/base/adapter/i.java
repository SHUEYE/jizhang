package com.ledger.base.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f1104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GroupRecyclerAdapter f1105b;

    public i(GroupRecyclerAdapter groupRecyclerAdapter, RecyclerView.ViewHolder viewHolder) {
        this.f1105b = groupRecyclerAdapter;
        this.f1104a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        GroupRecyclerAdapter groupRecyclerAdapter = this.f1105b;
        if (groupRecyclerAdapter.mOnChildLongClickListener == null) {
            return true;
        }
        int adapterPosition = this.f1104a.getAdapterPosition() - groupRecyclerAdapter.mHeaderCount;
        j groupChildPosition = groupRecyclerAdapter.getGroupChildPosition(adapterPosition);
        groupRecyclerAdapter.mOnChildLongClickListener.i(groupChildPosition.f1106a, groupChildPosition.f1107b, adapterPosition);
        return true;
    }
}
