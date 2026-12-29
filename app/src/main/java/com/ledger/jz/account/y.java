package com.ledger.jz.account;

import android.content.Intent;
import android.view.View;
import com.ledger.jz.account.vm.AccountEditViewModel;
import com.ledger.jz.setting.HelpActivity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountEditActivity f1239b;

    public /* synthetic */ y(AccountEditActivity accountEditActivity, int i10) {
        this.f1238a = i10;
        this.f1239b = accountEditActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1238a) {
            case 0:
                AccountEditActivity accountEditActivity = this.f1239b;
                kotlin.collections.z.h(accountEditActivity.getActivity());
                KeyboardDialog keyboardDialog = new KeyboardDialog(accountEditActivity.getActivity());
                keyboardDialog.setInitValue(accountEditActivity.mBinding.tvAmount.getText().toString());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setKbOnTextChangeListener(new b(4, this));
                keyboardDialog.show();
                break;
            case 1:
                HelpActivity.start(this.f1239b.getActivity(), "file:///android_asset/support/common/4.html");
                break;
            case 2:
                HelpActivity.start(this.f1239b.getActivity(), "file:///android_asset/support/common/8.html");
                break;
            case 3:
                AccountEditActivity accountEditActivity2 = this.f1239b;
                accountEditActivity2.startActivityForResult(AccountTypeSelectActivity.createForAccountEdit(accountEditActivity2.getActivity()), 2);
                break;
            case 4:
                com.ledger.jz.setting.currency.c.l(this.f1239b.getActivity(), new b(6, this));
                break;
            case 5:
                AccountEditActivity accountEditActivity3 = this.f1239b;
                accountEditActivity3.startActivityForResult(new Intent(accountEditActivity3.getActivity(), (Class<?>) AccountIconActivity.class), 0);
                break;
            case 6:
                AccountEditActivity accountEditActivity4 = this.f1239b;
                kotlin.collections.z.h(accountEditActivity4.getActivity());
                KeyboardDialog keyboardDialog2 = new KeyboardDialog(accountEditActivity4.getActivity());
                keyboardDialog2.setInitValue(accountEditActivity4.mBinding.tvAmount.getText().toString());
                keyboardDialog2.setKbOnTextChangeListener(new b(7, this));
                keyboardDialog2.show();
                break;
            case 7:
                this.f1239b.save();
                break;
            default:
                AccountEditActivity accountEditActivity5 = this.f1239b;
                AccountEditActivity.showDeleteAccountDialog(accountEditActivity5, ((AccountEditViewModel) accountEditActivity5.getViewModel()).getEntity());
                break;
        }
    }
}
