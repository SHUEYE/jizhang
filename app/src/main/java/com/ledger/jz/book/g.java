package com.ledger.jz.book;

import androidx.recyclerview.widget.RecyclerView;
import com.ledger.jz.entity.AccountBookEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.yanzhenjie.recyclerview.touch.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BookManageActivity f1255a;

    public g(BookManageActivity bookManageActivity) {
        this.f1255a = bookManageActivity;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        BookManageActivity bookManageActivity = this.f1255a;
        List<AccountBookEntity> data = bookManageActivity.mAdapter.getData();
        long j3 = data.get(adapterPosition).order;
        data.get(adapterPosition).order = data.get(adapterPosition2).order;
        data.get(adapterPosition2).order = j3;
        Collections.swap(data, adapterPosition, adapterPosition2);
        bookManageActivity.mAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder) {
    }
}
