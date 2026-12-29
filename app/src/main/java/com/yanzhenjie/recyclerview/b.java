package com.yanzhenjie.recyclerview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f6077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdapterWrapper f6078b;

    public b(AdapterWrapper adapterWrapper, RecyclerView.ViewHolder viewHolder) {
        this.f6078b = adapterWrapper;
        this.f6077a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        this.f6078b.mOnItemLongClickListener.b(this.f6077a.getAdapterPosition(), view);
        return true;
    }
}
