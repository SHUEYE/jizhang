package com.cxincx.jz.book;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnClickListener {
    public BookManageActivity _outer() { return this.f1257a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BookManageActivity.ViewHolder f1257a;

    public i(BookManageActivity.ViewHolder viewHolder) {
        this.f1257a = viewHolder;
    }
    public final void onClick(View view) {
        BookManageActivity.ViewHolder viewHolder = this.f1257a;
        BookManageActivity bookManageActivity = this.f1257a._outer();
        bookManageActivity.startActivity(BookEditActivity.getIntentForEdit(bookManageActivity.getActivity(), this.f1257a._outer().mAdapter.getItem(viewHolder.getAdapterPosition())));
    }
}
