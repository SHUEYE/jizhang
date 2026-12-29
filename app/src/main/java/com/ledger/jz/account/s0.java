package com.ledger.jz.account;

import android.content.DialogInterface;
import com.ledger.jz.account.vm.AccountTypeSelectViewModel;
import com.ledger.jz.entity.AccountGroupEntity;
import com.hjq.toast.Toaster;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountGroupEntity f1190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1191b;
    public final /* synthetic */ AccountTypeSelectActivity c;

    public s0(AccountTypeSelectActivity accountTypeSelectActivity, AccountGroupEntity accountGroupEntity, int i10) {
        this.c = accountTypeSelectActivity;
        this.f1190a = accountGroupEntity;
        this.f1191b = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        AccountTypeSelectActivity accountTypeSelectActivity = this.c;
        String strDeleteTag = ((AccountTypeSelectViewModel) accountTypeSelectActivity.getViewModel()).deleteTag(this.f1190a);
        if (strDeleteTag != null) {
            com.ledger.jz.widget.dialog.d.s(accountTypeSelectActivity.getActivity(), accountTypeSelectActivity.getString(com.ledger.jz.R.string.account_type_cant_delete, strDeleteTag));
            return;
        }
        List<t0> data = accountTypeSelectActivity.mItemAdapter.getData();
        int i11 = this.f1191b;
        data.remove(i11);
        accountTypeSelectActivity.mItemAdapter.notifyItemRemoved(i11);
        accountTypeSelectActivity.mItemAdapter.notifyItemChanged(i11);
        Toaster.show(com.ledger.jz.R.string.delete_success);
    }
}
