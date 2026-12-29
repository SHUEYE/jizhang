package com.ledger.jz.account;

import androidx.recyclerview.widget.RecyclerView;
import com.ledger.jz.entity.AccountEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountK0 implements com.yanzhenjie.recyclerview.touch.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountSortActivity f1165a;

    public AccountK0(AccountSortActivity accountSortActivity) {
        this.f1165a = accountSortActivity;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        AccountSortActivity accountSortActivity = this.f1165a;
        com.ledger.base.adapter.j groupChildPosition = accountSortActivity.mAdapter.getGroupChildPosition(adapterPosition);
        com.ledger.base.adapter.j groupChildPosition2 = accountSortActivity.mAdapter.getGroupChildPosition(adapterPosition2);
        int i10 = groupChildPosition.f1106a;
        if (i10 == -1 || groupChildPosition.f1107b == -1 || groupChildPosition2.f1107b == -1 || i10 != groupChildPosition2.f1106a) {
            return false;
        }
        List list = accountSortActivity.mAdapter.getGroupList().get(groupChildPosition.f1106a).f1093a;
        long j3 = ((AccountEntity) list.get(groupChildPosition.f1107b)).order;
        ((AccountEntity) list.get(groupChildPosition.f1107b)).order = ((AccountEntity) list.get(groupChildPosition2.f1107b)).order;
        ((AccountEntity) list.get(groupChildPosition2.f1107b)).order = j3;
        Collections.swap(list, groupChildPosition.f1107b, groupChildPosition2.f1107b);
        accountSortActivity.mAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        accountSortActivity.mAdapter.notifyItemChanged(adapterPosition);
        accountSortActivity.mAdapter.notifyItemChanged(adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder) {
    }
}
