package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapSettingActivity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InstallmentCreateActivity f2194b;

    public /* synthetic */ t(InstallmentCreateActivity installmentCreateActivity, int i10) {
        this.f2193a = i10;
        this.f2194b = installmentCreateActivity;
    }
    public final void onClick(View view) {
        switch (this.f2193a) {
            case 0:
                InstallmentCreateActivity installmentCreateActivity = this.f2194b;
                ((SelectDialogWrapSettingActivity) installmentCreateActivity).mSelectDialog = AccountSelectDialog.showDialog(installmentCreateActivity.getActivity(), 4, com.ledger.jz.core.state.d.c(), new com.ledger.jz.main.home.f(23, this));
                break;
            case 1:
                InstallmentCreateActivity installmentCreateActivity2 = this.f2194b;
                KeyboardDialog keyboardDialog = new KeyboardDialog(installmentCreateActivity2.getActivity());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setInitValue(installmentCreateActivity2.mBinding.tvInstallmentAmount.getText());
                keyboardDialog.setKbOnTextChangeListener(new u(this));
                keyboardDialog.setKbOnConfirmListener(new u(this));
                keyboardDialog.show();
                break;
            default:
                InstallmentCreateActivity installmentCreateActivity3 = this.f2194b;
                installmentCreateActivity3.showDeleteDialog(installmentCreateActivity3.mBinding.ckbDeleteAll.isChecked());
                break;
        }
    }
}
