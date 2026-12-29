package com.ledger.base.adapter;

import android.view.View;
import com.yanzhenjie.recyclerview.ExpandableAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExpandableAdapter.ExpandableViewHolder f1108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SortExpandableAdapter f1109b;

    public m(SortExpandableAdapter sortExpandableAdapter, ExpandableAdapter.ExpandableViewHolder viewHolder) {
        this.f1109b = sortExpandableAdapter;
        this.f1108a = viewHolder;
    }
    public final boolean onLongClick(View view) {
        this.f1109b.mChildItemSortTouchListener.a(this.f1108a);
        return true;
    }
}
