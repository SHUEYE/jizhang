package com.ledger.jz.main.entry;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.yanzhenjie.recyclerview.touch.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickEntryActivity f1987a;

    public b(QuickEntryActivity quickEntryActivity) {
        this.f1987a = quickEntryActivity;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        return d.d(viewHolder, viewHolder2, this.f1987a.mQuickEntryAdapter);
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
    }
}
