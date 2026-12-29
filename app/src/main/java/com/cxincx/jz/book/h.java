package com.cxincx.jz.book;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.entity.AccountBookEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.yanzhenjie.recyclerview.touch.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BookManageActivity f1256a;

    public h(BookManageActivity bookManageActivity) {
        this.f1256a = bookManageActivity;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            com.cxincx.jz.core.db.h.n(AccountBookEntity.class).k(this.f1256a.mAdapter.getData());
        }
    }
}
