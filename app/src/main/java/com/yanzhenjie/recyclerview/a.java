package com.yanzhenjie.recyclerview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.ViewHolder f6075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdapterWrapper f6076b;

    public a(AdapterWrapper adapterWrapper, RecyclerView.ViewHolder viewHolder) {
        this.f6076b = adapterWrapper;
        this.f6075a = viewHolder;
    }
    public final void onClick(View view) {
        this.f6076b.mOnItemClickListener.e(this.f6075a.getAdapterPosition(), view);
    }
}
