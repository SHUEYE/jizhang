package com.cxincx.jz.book;

import android.view.View;
import com.cxincx.jz.book.vm.BookManageViewModel;
import com.cxincx.jz.entity.AccountBookEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements View.OnClickListener {
    public BookManageActivity _outer() { return this.f1260a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BookManageActivity.ViewHolder f1260a;

    public k(BookManageActivity.ViewHolder viewHolder) {
        this.f1260a = viewHolder;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        BookManageActivity.ViewHolder viewHolder = this.f1260a;
        AccountBookEntity item = this.f1260a._outer().mAdapter.getItem(viewHolder.getAdapterPosition());
        if (((BookManageViewModel) this.f1260a._outer().getViewModel()).isEditMode()) {
            BookManageActivity bookManageActivity = this.f1260a._outer();
            bookManageActivity.startActivity(BookEditActivity.getIntentForEdit(bookManageActivity.getActivity(), item));
            return;
        }
        long j3 = item.id;
        if (j3 == 1) {
            this.f1260a._outer().changeBook(j3);
        } else {
            o1.a.w(this.f1260a._outer(), 10, new j(this, item), null, false);
        }
    }
}
