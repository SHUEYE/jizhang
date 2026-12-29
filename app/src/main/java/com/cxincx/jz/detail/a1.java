package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.detail.vm.DetailRefundListViewModel;
import com.cxincx.jz.detail.vm.DetailRefundModel;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 implements com.cxincx.base.adapter.e, com.cxincx.base.adapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailRefundListActivity f1293a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.detail.DetailRefundListActivity.updateView(java.util.List<com.cxincx.jz.detail.vm.DetailRefundModel>):void] */
    public /* synthetic */ a1(DetailRefundListActivity detailRefundListActivity) {
        this.f1293a = detailRefundListActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r10v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(View view, int i10, Object obj, int i11) {
        DetailRefundModel detailRefundModel = (DetailRefundModel) obj;
        DetailRefundListActivity detailRefundListActivity = this.f1293a;
        detailRefundListActivity.mEditPosition = i10;
        detailRefundModel.f1566a = (((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).getMax() - ((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).getSum()) + detailRefundModel.f1567b;
        detailRefundListActivity.startActivityForResult(DetailRefundActivity.create(detailRefundListActivity.getActivity(), ((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).getType(), detailRefundModel, true, false, -1L, null), 1);
    }
    public boolean n(int i10, int i11, Object obj) {
        this.f1293a.showDeleteDialog(i10);
        return true;
    }
}
