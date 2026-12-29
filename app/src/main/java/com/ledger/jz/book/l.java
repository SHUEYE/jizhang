package com.ledger.jz.book;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements View.OnLongClickListener {
    public BookManageActivity _outer() { return this.f1261a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BookManageActivity.ViewHolder f1261a;

    public l(BookManageActivity.ViewHolder viewHolder) {
        this.f1261a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        BookManageActivity.ViewHolder viewHolder = this.f1261a;
        this.f1261a._outer().mBinding.rvList.startDrag(viewHolder);
        return true;
    }
}
