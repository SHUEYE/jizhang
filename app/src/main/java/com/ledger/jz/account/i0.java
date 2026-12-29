package com.ledger.jz.account;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements com.yanzhenjie.recyclerview.touch.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountGroupSortActivity f1161a;

    public i0(AccountGroupSortActivity accountGroupSortActivity) {
        this.f1161a = accountGroupSortActivity;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            this.f1161a.mChanged = true;
        }
    }
}
