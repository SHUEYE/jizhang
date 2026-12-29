package com.ledger.jz.main.budget;

import android.view.View;
import com.ledger.jz.main.budget.vm.BudgetTransferViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BudgetTransferViewModel f1985b;
    public final /* synthetic */ BudgetTransferActivity c;

    public /* synthetic */ k(BudgetTransferActivity budgetTransferActivity, BudgetTransferViewModel budgetTransferViewModel, int i10) {
        this.f1984a = i10;
        this.c = budgetTransferActivity;
        this.f1985b = budgetTransferViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        BudgetTransferActivity budgetTransferActivity = this.c;
        BudgetTransferViewModel budgetTransferViewModel = this.f1985b;
        switch (this.f1984a) {
            case 0:
                com.ledger.jz.widget.dialog.d.l(budgetTransferActivity.getActivity(), budgetTransferViewModel.getNames(), new com.ledger.jz.book.f(5, this));
                break;
            case 1:
                com.ledger.jz.widget.dialog.d.l(budgetTransferActivity.getActivity(), budgetTransferViewModel.getNames(), new com.ledger.jz.book.f(6, this));
                break;
            default:
                if (budgetTransferViewModel.getFromEntity() == null) {
                    Toaster.show(com.ledger.jz.R.string.budget_transfer_tip_from);
                } else if (budgetTransferViewModel.getToEntity() == null) {
                    Toaster.show(com.ledger.jz.R.string.budget_transfer_tip_to);
                } else if (budgetTransferViewModel.getFromEntity().id != budgetTransferViewModel.getToEntity().id) {
                    double dC = com.ledger.jz.core.util.d.C(budgetTransferActivity.mBinding.tvAmount.getText().toString());
                    if (dC <= 0.0d) {
                        Toaster.show(com.ledger.jz.R.string.budget_create_tip_amount);
                    } else if (dC <= ((BudgetTransferViewModel) budgetTransferActivity.getViewModel()).getMaxAmount()) {
                        budgetTransferViewModel.save(dC);
                        da.e.b().e(new r3.a());
                        budgetTransferActivity.setResult(-1);
                        budgetTransferActivity.finish();
                    } else {
                        Toaster.show((CharSequence) budgetTransferActivity.getString(com.ledger.jz.R.string.budget_transfer_tip, com.ledger.jz.utils.b.a(((BudgetTransferViewModel) budgetTransferActivity.getViewModel()).getMaxAmount())));
                    }
                } else {
                    Toaster.show(com.ledger.jz.R.string.budget_transfer_tip_same);
                }
                break;
        }
    }
}
