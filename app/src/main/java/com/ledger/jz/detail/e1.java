package com.ledger.jz.detail;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements View.OnClickListener {
    public DetailSplitActivity _outer() { return this.f1352a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailSplitActivity.ViewHolder f1352a;

    public e1(DetailSplitActivity.ViewHolder viewHolder) {
        this.f1352a = viewHolder;
    }
    public final void onClick(View view) {
        DetailSplitActivity.ViewHolder viewHolder = this.f1352a;
        int adapterPosition = viewHolder.getAdapterPosition();
        if (adapterPosition != -1) {
            this.f1352a._outer().mAdapter.getData().remove(adapterPosition);
            this.f1352a._outer().mAdapter.notifyItemRemoved(adapterPosition);
            this.f1352a._outer().updateView();
        }
    }
}
