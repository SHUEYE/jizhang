package com.ledger.jz.detail.selector;

import android.view.View;
import com.ledger.jz.account.vm.AccountSelectViewModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.ledger.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountSelectDialog f1485a;

    public d(AccountSelectDialog accountSelectDialog) {
        this.f1485a = accountSelectDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        com.ledger.jz.account.vm.j jVar = (com.ledger.jz.account.vm.j) obj;
        AccountSelectDialog accountSelectDialog = this.f1485a;
        if (accountSelectDialog.mGroupAdapter.getSelectPosition() != i10) {
            ((AccountSelectViewModel) accountSelectDialog.getViewModel()).setCurrentGroupPosition(i10, jVar);
            accountSelectDialog.updateChildView(new ArrayList(jVar.f1093a));
            accountSelectDialog.mGroupAdapter.setSelectPosition(i10);
            accountSelectDialog.mGroupAdapter.notifyDataSetChanged();
        }
    }
}
