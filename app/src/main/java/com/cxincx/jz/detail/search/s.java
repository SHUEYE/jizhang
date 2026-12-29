package com.cxincx.jz.detail.search;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements View.OnClickListener {
    public SearchFilterSelectActivity _outer() { return this.f1454a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchFilterSelectActivity.GroupViewHolder f1454a;

    public s(SearchFilterSelectActivity.GroupViewHolder groupViewHolder) {
        this.f1454a = groupViewHolder;
    }
    public final void onClick(View view) {
        SearchFilterSelectActivity.GroupViewHolder groupViewHolder = this.f1454a;
        int adapterPosition = groupViewHolder.getAdapterPosition() - 1;
        if (this.f1454a._outer().mAdapter.isParentItem(adapterPosition)) {
            o3.a group = this.f1454a._outer().mAdapter.getGroup(this.f1454a._outer().mAdapter.getParentItemPosition(adapterPosition));
            group.d = !group.d;
            group.f7890e = false;
            if (k0.a.C(group.f1093a)) {
                Iterator it = group.f1093a.iterator();
                while (it.hasNext()) {
                    ((o3.b) it.next()).f7892a = group.d;
                }
            }
            this.f1454a._outer().updateCheck();
        }
    }
}
