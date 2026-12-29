package com.ledger.jz.account;

import android.content.Intent;
import android.view.View;
import com.ledger.jz.account.vm.AccountTypeSelectViewModel;
import com.ledger.jz.entity.AccountGroupEntity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements com.ledger.base.adapter.e, com.ledger.base.adapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountTypeSelectActivity f1184a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.account.AccountTypeSelectActivity.updateList(java.util.List<com.ledger.jz.account.t0>):void] */
    public /* synthetic */ q0(AccountTypeSelectActivity accountTypeSelectActivity) {
        this.f1184a = accountTypeSelectActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(View view, int i10, Object obj, int i11) {
        t0 t0Var = (t0) obj;
        AccountTypeSelectActivity accountTypeSelectActivity = this.f1184a;
        if (((AccountTypeSelectViewModel) accountTypeSelectActivity.getViewModel()).isAccountEditMode()) {
            Intent intent = new Intent();
            intent.putExtra("result", t0Var.f1194a);
            intent.putExtra("result2", t0Var.f1195b);
            accountTypeSelectActivity.setResult(-1, intent);
            accountTypeSelectActivity.finish();
            return;
        }
        int i12 = t0Var.f1194a;
        if (i12 == 2 || i12 == 1 || i12 == 3) {
            AccountBankSelectActivity.start(accountTypeSelectActivity.getActivity(), t0Var.f1194a);
        } else {
            AccountEditActivity.start(accountTypeSelectActivity, i12, t0Var.d, "", t0Var.f1195b);
        }
    }
    public boolean n(int i10, int i11, Object obj) {
        AccountGroupEntity accountGroupEntity = ((t0) obj).f1196e;
        if (accountGroupEntity == null || accountGroupEntity.id < 100) {
            Toaster.show(com.ledger.jz.R.string.account_type_cant_edit);
            return true;
        }
        this.f1184a.showItemActionDialog(accountGroupEntity, i10);
        return true;
    }
}
