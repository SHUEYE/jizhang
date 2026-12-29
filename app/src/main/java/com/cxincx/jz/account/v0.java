package com.cxincx.jz.account;

import android.app.Dialog;
import android.text.TextUtils;
import com.cxincx.jz.account.vm.CreditManageFeeViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements com.cxincx.jz.widget.dialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f1203b;

    public /* synthetic */ v0(u0 u0Var, int i10) {
        this.f1202a = i10;
        this.f1203b = u0Var;
    }
    public final void f(Dialog dialog, String str) {
        switch (this.f1202a) {
            case 0:
                if (!TextUtils.isEmpty(str)) {
                    u0 u0Var = this.f1203b;
                    CreditManageFeeViewModel creditManageFeeViewModel = u0Var.f1200b;
                    creditManageFeeViewModel.getEntity().value = Integer.parseInt(str);
                    CreditManageFeeActivity creditManageFeeActivity = u0Var.c;
                    creditManageFeeActivity.mBinding.tvValue.setText(creditManageFeeViewModel.getValue());
                    creditManageFeeActivity.updatePreview();
                    dialog.dismiss();
                } else {
                    Toaster.show(com.cxincx.jz.R.string.credit_fee_sum_count_hint);
                }
                break;
            case 1:
                if (!TextUtils.isEmpty(str)) {
                    u0 u0Var2 = this.f1203b;
                    CreditManageFeeViewModel creditManageFeeViewModel2 = u0Var2.f1200b;
                    creditManageFeeViewModel2.getEntity().value = com.cxincx.jz.core.util.d.B(str);
                    CreditManageFeeActivity creditManageFeeActivity2 = u0Var2.c;
                    creditManageFeeActivity2.mBinding.tvValue.setText(creditManageFeeViewModel2.getValue());
                    creditManageFeeActivity2.updatePreview();
                    dialog.dismiss();
                } else {
                    Toaster.show(com.cxincx.jz.R.string.credit_fee_sum_amount_hint);
                }
                break;
            default:
                if (!TextUtils.isEmpty(str)) {
                    u0 u0Var3 = this.f1203b;
                    CreditManageFeeViewModel creditManageFeeViewModel3 = u0Var3.f1200b;
                    creditManageFeeViewModel3.getEntity().value = Math.min(Integer.parseInt(str), 12);
                    CreditManageFeeActivity creditManageFeeActivity3 = u0Var3.c;
                    creditManageFeeActivity3.mBinding.tvValue.setText(creditManageFeeViewModel3.getValue());
                    creditManageFeeActivity3.updatePreview();
                    dialog.dismiss();
                } else {
                    Toaster.show(com.cxincx.jz.R.string.credit_fee_sum_month_hint);
                }
                break;
        }
    }
}
