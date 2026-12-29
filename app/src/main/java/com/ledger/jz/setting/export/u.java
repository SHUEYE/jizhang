package com.ledger.jz.setting.export;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements View.OnClickListener {
    public ImportManageActivity _outer() { return this.f2272a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImportManageActivity.ViewHolder f2272a;

    public u(ImportManageActivity.ViewHolder viewHolder) {
        this.f2272a = viewHolder;
    }
    public final void onClick(View view) {
        ImportManageActivity.ViewHolder viewHolder = this.f2272a;
        this.f2272a._outer().showRenameDialog(viewHolder.getAdapterPosition());
    }
}
