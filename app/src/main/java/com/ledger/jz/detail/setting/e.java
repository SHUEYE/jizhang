package com.ledger.jz.detail.setting;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {
    public DetailCommonRemarkManageActivity _outer() { return this.f1520a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCommonRemarkManageActivity.ViewHolder f1520a;

    public e(DetailCommonRemarkManageActivity.ViewHolder viewHolder) {
        this.f1520a = viewHolder;
    }
    public final void onClick(View view) {
        DetailCommonRemarkManageActivity.ViewHolder viewHolder = this.f1520a;
        this.f1520a._outer().deleteRemark(viewHolder.getBindingAdapterPosition());
    }
}
