package com.ledger.jz.account;

import android.view.View;
import com.ledger.jz.account.vm.CreditManageFeeViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CreditManageFeeViewModel f1200b;
    public final /* synthetic */ CreditManageFeeActivity c;

    public /* synthetic */ u0(CreditManageFeeActivity creditManageFeeActivity, CreditManageFeeViewModel creditManageFeeViewModel, int i10) {
        this.f1199a = i10;
        this.c = creditManageFeeActivity;
        this.f1200b = creditManageFeeViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1199a) {
            case 0:
                com.ledger.jz.widget.dialog.d.d(this.c.getActivity(), com.ledger.jz.R.string.credit_fee_start, this.f1200b.getEntity().startTime, new b(11, this));
                break;
            case 1:
                com.ledger.jz.widget.dialog.d.k(this.c.getActivity(), com.ledger.jz.R.array.credit_fee_type, new t(6, this));
                break;
            case 2:
                CreditManageFeeViewModel creditManageFeeViewModel = this.f1200b;
                int i10 = creditManageFeeViewModel.getEntity().type;
                CreditManageFeeActivity creditManageFeeActivity = this.c;
                if (i10 == 0) {
                    com.ledger.jz.widget.dialog.d.p(creditManageFeeActivity.getActivity(), com.ledger.jz.R.string.credit_fee_sum_count, (int) creditManageFeeViewModel.getEntity().value, com.ledger.jz.R.string.credit_fee_sum_count_hint, 5, new v0(this, 0));
                } else if (creditManageFeeViewModel.getEntity().type == 1) {
                    com.ledger.jz.widget.dialog.d.b(creditManageFeeActivity.getActivity(), com.ledger.jz.R.string.credit_fee_sum_amount, (int) creditManageFeeViewModel.getEntity().value, com.ledger.jz.R.string.credit_fee_sum_amount_hint, new v0(this, 1));
                } else if (creditManageFeeViewModel.getEntity().type == 2) {
                    com.ledger.jz.widget.dialog.d.p(creditManageFeeActivity.getActivity(), com.ledger.jz.R.string.credit_fee_sum_month, (int) creditManageFeeViewModel.getEntity().value, com.ledger.jz.R.string.credit_fee_sum_month_hint, 2, new v0(this, 2));
                }
                break;
            default:
                CreditManageFeeActivity creditManageFeeActivity2 = this.c;
                boolean zIsChecked = creditManageFeeActivity2.mBinding.ckbOpen.c.isChecked();
                CreditManageFeeViewModel creditManageFeeViewModel2 = this.f1200b;
                if (!zIsChecked) {
                    creditManageFeeViewModel2.delete();
                    creditManageFeeActivity2.finish();
                } else if (!creditManageFeeViewModel2.canFreeUse()) {
                    o1.a.w(creditManageFeeActivity2, 30, new d(7, this), null, true);
                } else {
                    creditManageFeeViewModel2.save();
                    creditManageFeeActivity2.finish();
                }
                break;
        }
    }
}
