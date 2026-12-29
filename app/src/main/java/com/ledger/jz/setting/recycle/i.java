package com.ledger.jz.setting.recycle;

import android.view.View;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.recycle.vm.RecycleForDetailViewModel;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.ledger.base.widget.d, com.ledger.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecycleForDetailActivity f2321a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.recycle.RecycleForDetailActivity.initView(com.ledger.jz.setting.recycle.vm.RecycleForDetailViewModel):void, com.ledger.jz.setting.recycle.RecycleForDetailActivity.updateListView(java.util.List<com.ledger.jz.entity.DetailEntity>):void] */
    public /* synthetic */ i(RecycleForDetailActivity recycleForDetailActivity) {
        this.f2321a = recycleForDetailActivity;
    }
    public void a(boolean z4) {
        this.f2321a.mBinding.layoutButton.setVisibility(z4 ? 8 : 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(View view, int i10, Object obj, int i11) {
        DetailEntity detailEntity = (DetailEntity) obj;
        RecycleForDetailActivity recycleForDetailActivity = this.f2321a;
        HashSet<DetailEntity> value = ((RecycleForDetailViewModel) recycleForDetailActivity.getViewModel()).getSelectSet().getValue();
        if (value.contains(detailEntity)) {
            value.remove(detailEntity);
        } else {
            value.add(detailEntity);
        }
        ((RecycleForDetailViewModel) recycleForDetailActivity.getViewModel()).getSelectSet().setValue(value);
        recycleForDetailActivity.mAdapter.notifyItemChanged(i10);
    }
}
