package com.ledger.jz.setting.export;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements View.OnClickListener {
    public ImportManageActivity _outer() { return this.f2271a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImportManageActivity.ViewHolder f2271a;

    public t(ImportManageActivity.ViewHolder viewHolder) {
        this.f2271a = viewHolder;
    }
    public final void onClick(View view) {
        ImportManageActivity.ViewHolder viewHolder = this.f2271a;
        this.f2271a._outer().showDeleteDialog(viewHolder.getAdapterPosition());
    }
}
