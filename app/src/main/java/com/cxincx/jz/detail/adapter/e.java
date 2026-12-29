package com.cxincx.jz.detail.adapter;

import android.view.View;
import com.cxincx.base.adapter.BaseExpandableAdapter;
import com.cxincx.jz.entity.DetailEntity;
import com.yanzhenjie.recyclerview.ExpandableAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {
    public DetailSelectYearListAdapter _outer() { return this.f1304b._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExpandableAdapter f1303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailSelectYearListAdapter.ChildHolder f1304b;

    public e(DetailSelectYearListAdapter.ChildHolder childHolder, ExpandableAdapter expandableAdapter) {
        this.f1304b = childHolder;
        this.f1303a = expandableAdapter;
    }
    public final void onClick(View view) {
        DetailSelectYearListAdapter.ChildHolder childHolder = this.f1304b;
        int bindingAdapterPosition = childHolder.getBindingAdapterPosition() - this.f1304b._outer().mHeaderCount;
        ExpandableAdapter expandableAdapter = this.f1303a;
        int parentItemPosition = expandableAdapter.getParentItemPosition(bindingAdapterPosition);
        int childItemPosition = expandableAdapter.getChildItemPosition(bindingAdapterPosition);
        if (parentItemPosition < 0 || childItemPosition < 0) {
            return;
        }
        this.f1304b._outer().mCheckBoxClickListener.k(view, bindingAdapterPosition, (DetailEntity) ((com.cxincx.jz.detail.vm.f) ((BaseExpandableAdapter) this.f1304b._outer()).mGroupList.get(parentItemPosition)).f1093a.get(childItemPosition), 0);
    }
}
