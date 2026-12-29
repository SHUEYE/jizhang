package com.cxincx.jz.account;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements com.yanzhenjie.recyclerview.touch.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountGroupSortActivity f1158a;

    public h0(AccountGroupSortActivity accountGroupSortActivity) {
        this.f1158a = accountGroupSortActivity;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        AccountGroupSortActivity accountGroupSortActivity = this.f1158a;
        List<com.cxincx.jz.account.vm.j> data = accountGroupSortActivity.mAdapter.getData();
        int i10 = data.get(adapterPosition).f1228f;
        data.get(adapterPosition).f1228f = data.get(adapterPosition2).f1228f;
        data.get(adapterPosition2).f1228f = i10;
        Collections.swap(data, adapterPosition, adapterPosition2);
        accountGroupSortActivity.mAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder) {
    }
}
