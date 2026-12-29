package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.detail.vm.PreFragmentViewModel;
import com.cxincx.jz.entity.DetailEntity;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 implements com.cxincx.base.adapter.e, com.cxincx.base.widget.e, com.yanzhenjie.recyclerview.e, com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PreFragment f1339b;

    public /* synthetic */ c2(PreFragment preFragment, int i10) {
        this.f1338a = i10;
        this.f1339b = preFragment;
    }
    public void a(boolean z4) {
        this.f1339b.mBinding.layoutButton.setVisibility(z4 ? 8 : 0);
    }
    public void b(int i10, View view) {
        PreFragment preFragment = this.f1339b;
        if (preFragment.mAdapter.isParentItem(i10)) {
            return;
        }
        preFragment.showDeleteDialog(preFragment.mAdapter.getGroupList(), preFragment.mAdapter.getParentItemPosition(i10), preFragment.mAdapter.getChildItemPosition(i10), i10);
    }
    public void e(int i10, View view) {
        PreFragment preFragment = this.f1339b;
        if (preFragment.mAdapter.isParentItem(i10)) {
            preFragment.mAdapter.handleOnClickParent(i10);
            return;
        }
        int parentItemPosition = preFragment.mAdapter.getParentItemPosition(i10);
        DetailCreateStarter.startToEdit(preFragment.getActivity(), (DetailEntity) ((com.cxincx.jz.detail.vm.f) preFragment.mAdapter.getGroupList().get(parentItemPosition)).f1093a.get(preFragment.mAdapter.getChildItemPosition(i10)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(View view, int i10, Object obj, int i11) {
        switch (this.f1338a) {
            case 0:
                DetailEntity detailEntity = (DetailEntity) obj;
                PreFragment preFragment = this.f1339b;
                HashSet<DetailEntity> value = ((PreFragmentViewModel) preFragment.getViewModel()).getSelectSet().getValue();
                if (value.contains(detailEntity)) {
                    value.remove(detailEntity);
                } else {
                    value.add(detailEntity);
                }
                ((PreFragmentViewModel) preFragment.getViewModel()).getSelectSet().setValue(value);
                preFragment.mAdapter.notifyItemChanged(i10);
                preFragment.mAdapter.notifyItemChanged(preFragment.mAdapter.getParentItemPosition(i10));
                break;
            default:
                com.cxincx.jz.detail.vm.f fVar = (com.cxincx.jz.detail.vm.f) obj;
                PreFragment preFragment2 = this.f1339b;
                HashSet<DetailEntity> value2 = ((PreFragmentViewModel) preFragment2.getViewModel()).getSelectSet().getValue();
                if (preFragment2.mAdapter.getGroupCheckState(fVar) == 1) {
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
                ((PreFragmentViewModel) preFragment2.getViewModel()).getSelectSet().setValue(value2);
                preFragment2.mAdapter.notifyItemRangeChanged(0, preFragment2.mAdapter.getItemCount());
                break;
        }
    }
}
