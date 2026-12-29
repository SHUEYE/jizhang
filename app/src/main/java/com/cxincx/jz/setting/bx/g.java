package com.cxincx.jz.setting.bx;

import android.view.View;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.bx.vm.BxWaitViewModel;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.cxincx.base.adapter.e, com.cxincx.base.widget.e, com.yanzhenjie.recyclerview.e, com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BxWaitFragment f2141b;

    public /* synthetic */ g(BxWaitFragment bxWaitFragment, int i10) {
        this.f2140a = i10;
        this.f2141b = bxWaitFragment;
    }
    public void a(boolean z4) {
        this.f2141b.mBinding.layoutButton.setVisibility(z4 ? 8 : 0);
    }
    public void b(int i10, View view) {
        BxWaitFragment bxWaitFragment = this.f2141b;
        if (bxWaitFragment.mAdapter.isParentItem(i10)) {
            return;
        }
        bxWaitFragment.showDeleteDialog(bxWaitFragment.mAdapter.getGroupList(), bxWaitFragment.mAdapter.getParentItemPosition(i10), bxWaitFragment.mAdapter.getChildItemPosition(i10), i10);
    }
    public void e(int i10, View view) {
        BxWaitFragment bxWaitFragment = this.f2141b;
        if (bxWaitFragment.mAdapter.isParentItem(i10)) {
            bxWaitFragment.mAdapter.handleOnClickParent(i10);
            return;
        }
        int parentItemPosition = bxWaitFragment.mAdapter.getParentItemPosition(i10);
        DetailCreateStarter.startToEdit(bxWaitFragment.getActivity(), (DetailEntity) ((com.cxincx.jz.detail.vm.f) bxWaitFragment.mAdapter.getGroupList().get(parentItemPosition)).f1093a.get(bxWaitFragment.mAdapter.getChildItemPosition(i10)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(View view, int i10, Object obj, int i11) {
        switch (this.f2140a) {
            case 0:
                DetailEntity detailEntity = (DetailEntity) obj;
                BxWaitFragment bxWaitFragment = this.f2141b;
                HashSet<DetailEntity> value = ((BxWaitViewModel) bxWaitFragment.getViewModel()).getSelectSet().getValue();
                if (value.contains(detailEntity)) {
                    value.remove(detailEntity);
                } else {
                    value.add(detailEntity);
                }
                ((BxWaitViewModel) bxWaitFragment.getViewModel()).getSelectSet().setValue(value);
                bxWaitFragment.mAdapter.notifyItemChanged(i10);
                bxWaitFragment.mAdapter.notifyItemChanged(bxWaitFragment.mAdapter.getParentItemPosition(i10));
                break;
            default:
                com.cxincx.jz.detail.vm.f fVar = (com.cxincx.jz.detail.vm.f) obj;
                BxWaitFragment bxWaitFragment2 = this.f2141b;
                HashSet<DetailEntity> value2 = ((BxWaitViewModel) bxWaitFragment2.getViewModel()).getSelectSet().getValue();
                if (bxWaitFragment2.mAdapter.getGroupCheckState(fVar) == 1) {
                    Iterator it = fVar.f1093a.iterator();
                    while (it.hasNext()) {
                        value2.remove((DetailEntity) it.next());
                    }
                } else {
                    Iterator it2 = fVar.f1093a.iterator();
                    while (it2.hasNext()) {
                        value2.add((DetailEntity) it2.next());
                    }
                }
                ((BxWaitViewModel) bxWaitFragment2.getViewModel()).getSelectSet().setValue(value2);
                bxWaitFragment2.mAdapter.notifyItemRangeChanged(0, bxWaitFragment2.mAdapter.getItemCount());
                break;
        }
    }
}
