package com.ledger.jz.detail.selector;

import android.view.View;
import com.ledger.jz.entity.AccountEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.yanzhenjie.recyclerview.e, com.ledger.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountSelectDialog f1478a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.detail.selector.AccountSelectDialog.initSingleStyle(com.ledger.jz.account.vm.AccountSelectViewModel):void, com.ledger.jz.detail.selector.AccountSelectDialog.updateChildView(java.util.List<com.ledger.jz.entity.AccountEntity>):void] */
    public /* synthetic */ a(AccountSelectDialog accountSelectDialog) {
        this.f1478a = accountSelectDialog;
    }
    public void e(int i10, View view) {
        AccountSelectDialog accountSelectDialog = this.f1478a;
        if (accountSelectDialog.mAdapter.isParentItem(i10)) {
            accountSelectDialog.mAdapter.handleOnClickParent(i10);
            return;
        }
        int parentItemPosition = accountSelectDialog.mAdapter.getParentItemPosition(i10);
        accountSelectDialog.selectAccount((AccountEntity) ((com.ledger.jz.account.vm.j) accountSelectDialog.mAdapter.getGroupList().get(parentItemPosition)).f1093a.get(accountSelectDialog.mAdapter.getChildItemPosition(i10)));
    }
    public void k(View view, int i10, Object obj, int i11) {
        AccountEntity accountEntity = (AccountEntity) obj;
        if (accountEntity == null) {
            return;
        }
        this.f1478a.selectAccount(accountEntity);
    }
}
