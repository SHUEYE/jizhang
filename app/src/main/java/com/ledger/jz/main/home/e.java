package com.ledger.jz.main.home;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements com.yanzhenjie.recyclerview.touch.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeFragment f1998a;

    public e(HomeFragment homeFragment) {
        this.f1998a = homeFragment;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        return com.ledger.jz.main.entry.d.d(viewHolder, viewHolder2, this.f1998a.mQuickEntryAdapter);
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        com.ledger.jz.main.entry.d.e(this.f1998a.mQuickEntryAdapter.getData());
    }
}
