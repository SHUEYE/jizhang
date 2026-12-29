package com.cxincx.jz.detail.adapter;

import android.view.View;
import com.cxincx.base.adapter.BaseExpandableAdapter;
import com.yanzhenjie.recyclerview.ExpandableAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {
    public DetailSelectYearListAdapter _outer() { return this.f1306b._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExpandableAdapter f1305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailSelectYearListAdapter.ParentHolder f1306b;

    public f(DetailSelectYearListAdapter.ParentHolder parentHolder, ExpandableAdapter expandableAdapter) {
        this.f1306b = parentHolder;
        this.f1305a = expandableAdapter;
    }
    public final void onClick(View view) {
        DetailSelectYearListAdapter.ParentHolder parentHolder = this.f1306b;
        int bindingAdapterPosition = parentHolder.getBindingAdapterPosition() - this.f1306b._outer().mHeaderCount;
        int parentItemPosition = this.f1305a.getParentItemPosition(bindingAdapterPosition);
        if (parentItemPosition >= 0) {
            this.f1306b._outer().mGroupCheckBoxClickListener.k(view, bindingAdapterPosition, (com.cxincx.jz.detail.vm.f) ((BaseExpandableAdapter) this.f1306b._outer()).mGroupList.get(parentItemPosition), 0);
        }
    }
}
