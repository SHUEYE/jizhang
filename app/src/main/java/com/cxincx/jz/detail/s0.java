package com.cxincx.jz.detail;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements com.yanzhenjie.recyclerview.touch.a {
    public DetailPhotoActivity _outer() { return this.f1422a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailPhotoActivity.SortDialog f1422a;

    public s0(DetailPhotoActivity.SortDialog sortDialog) {
        this.f1422a = sortDialog;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        DetailPhotoActivity.SortDialog sortDialog = this.f1422a;
        Collections.swap(this.f1422a._outer().mList, adapterPosition, adapterPosition2);
        sortDialog.sortAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        this.f1422a._outer().mAdapter.notifyDataSetChanged();
    }
}
