package com.cxincx.jz.account;

import android.view.View;
import com.cxincx.jz.account.vm.AccountBalanceNotifyViewModel;
import com.cxincx.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountBalanceNotifyViewModel f1127b;
    public final /* synthetic */ AccountBalanceNotifyActivity c;

    public /* synthetic */ a(AccountBalanceNotifyActivity accountBalanceNotifyActivity, AccountBalanceNotifyViewModel accountBalanceNotifyViewModel, int i10) {
        this.f1126a = i10;
        this.c = accountBalanceNotifyActivity;
        this.f1127b = accountBalanceNotifyViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1126a) {
            case 0:
                AccountBalanceNotifyViewModel accountBalanceNotifyViewModel = this.f1127b;
                accountBalanceNotifyViewModel.getEntity().isGreater = !accountBalanceNotifyViewModel.getEntity().isGreater;
                AccountBalanceNotifyActivity accountBalanceNotifyActivity = this.c;
                accountBalanceNotifyActivity.updateType();
                accountBalanceNotifyActivity.updatePreview();
                break;
            case 1:
                AccountBalanceNotifyActivity accountBalanceNotifyActivity2 = this.c;
                KeyboardDialog keyboardDialog = new KeyboardDialog(accountBalanceNotifyActivity2.getActivity());
                keyboardDialog.setInitValue(accountBalanceNotifyActivity2.mBinding.tvAmount.getText().toString());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setKbOnTextChangeListener(new b(0, this));
                keyboardDialog.show();
                break;
            default:
                AccountBalanceNotifyActivity accountBalanceNotifyActivity3 = this.c;
                boolean zIsChecked = accountBalanceNotifyActivity3.mBinding.ckbOpen.c.isChecked();
                AccountBalanceNotifyViewModel accountBalanceNotifyViewModel2 = this.f1127b;
                if (!zIsChecked) {
                    accountBalanceNotifyViewModel2.delete();
                    accountBalanceNotifyActivity3.finish();
                } else if (!accountBalanceNotifyViewModel2.canFreeUse()) {
                    o1.a.w(accountBalanceNotifyActivity3, 41, new d(0, this), null, true);
                } else {
                    accountBalanceNotifyViewModel2.save();
                    accountBalanceNotifyActivity3.finish();
                }
                break;
        }
    }
}
