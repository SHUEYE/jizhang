package com.cxincx.jz.account;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.entity.AccountEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements com.yanzhenjie.recyclerview.touch.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountSortActivity f1167a;

    public l0(AccountSortActivity accountSortActivity) {
        this.f1167a = accountSortActivity;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            AccountSortActivity accountSortActivity = this.f1167a;
            accountSortActivity.mChanged = true;
            com.cxincx.jz.core.db.h.n(AccountEntity.class).k(accountSortActivity.mAdapter.getGroupList().get(accountSortActivity.mAdapter.getGroupChildPosition(viewHolder.getAdapterPosition()).f1106a).f1093a);
        }
    }
}
