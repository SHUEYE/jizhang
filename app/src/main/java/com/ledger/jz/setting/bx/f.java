package com.ledger.jz.setting.bx;

import android.view.View;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.yanzhenjie.recyclerview.f, com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BxFinishFragment f2139a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.bx.BxFinishFragment.initView(android.view.View, com.ledger.jz.setting.bx.vm.BxFinishViewModel):void] */
    public /* synthetic */ f(BxFinishFragment bxFinishFragment) {
        this.f2139a = bxFinishFragment;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.bx.BxFinishFragment.a(com.ledger.jz.setting.bx.BxFinishFragment):com.ledger.jz.detail.adapter.DetailYearListAdapter */
    public void b(int i10, View view) {
        BxFinishFragment bxFinishFragment = this.f2139a;
        if (bxFinishFragment.mYearAdapter.isParentItem(i10)) {
            return;
        }
        bxFinishFragment.showDeleteDialog(bxFinishFragment.mYearAdapter.getGroupList(), bxFinishFragment.mYearAdapter.getParentItemPosition(i10), bxFinishFragment.mYearAdapter.getChildItemPosition(i10), i10);
    }
    public void e(int i10, View view) {
        BxFinishFragment bxFinishFragment = this.f2139a;
        if (bxFinishFragment.mYearAdapter.isParentItem(i10)) {
            bxFinishFragment.mYearAdapter.handleOnClickParent(i10);
            return;
        }
        int parentItemPosition = bxFinishFragment.mYearAdapter.getParentItemPosition(i10);
        DetailCreateStarter.startToEdit(bxFinishFragment.getActivity(), (DetailEntity) ((com.ledger.jz.detail.vm.f) bxFinishFragment.mYearAdapter.getGroupList().get(parentItemPosition)).f1093a.get(bxFinishFragment.mYearAdapter.getChildItemPosition(i10)));
    }
}
