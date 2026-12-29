package com.ledger.jz.account;

import android.view.View;
import com.ledger.jz.account.vm.AccountDetailViewModel;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.vm.CreditRepayModel;
import com.ledger.jz.setting.cycle.InstallmentCreateActivity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountDetailActivity f1176b;

    public /* synthetic */ o(AccountDetailActivity accountDetailActivity, int i10) {
        this.f1175a = i10;
        this.f1176b = accountDetailActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v26, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v18, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1175a) {
            case 0:
                AccountDetailActivity accountDetailActivity = this.f1176b;
                CreditManageFeeActivity.start(accountDetailActivity.getActivity(), ((AccountDetailViewModel) accountDetailActivity.getViewModel()).getAccountEntity().id);
                break;
            case 1:
                AccountDetailActivity accountDetailActivity2 = this.f1176b;
                DetailCreateStarter.startToCreateNew(accountDetailActivity2.getActivity(), ((AccountDetailViewModel) accountDetailActivity2.getViewModel()).getAccountEntity());
                break;
            case 2:
                com.ledger.jz.account.vm.b.i(((AccountDetailViewModel) this.f1176b.getViewModel()).getAccountEntity().cardNum);
                break;
            case 3:
                AccountDetailActivity accountDetailActivity3 = this.f1176b;
                accountDetailActivity3.mHeaderBinding.layoutAmount.setVisibility(8);
                accountDetailActivity3.mHeaderBinding.tvAmount.setVisibility(0);
                accountDetailActivity3.mHeaderBinding.tvAmount.setText("");
                KeyboardDialog keyboardDialog = new KeyboardDialog(accountDetailActivity3.getActivity());
                if (((AccountDetailViewModel) accountDetailActivity3.getViewModel()).getAccountEntity().type != 7) {
                    double sumBalance = ((AccountDetailViewModel) accountDetailActivity3.getViewModel()).getSumBalance();
                    if (((AccountDetailViewModel) accountDetailActivity3.getViewModel()).getAccountEntity().type == 2 && sumBalance != 0.0d) {
                        sumBalance *= -1.0d;
                    }
                    keyboardDialog.setShowBalanceEdit(true, ((AccountDetailViewModel) accountDetailActivity3.getViewModel()).getBalanceEditCheck(), sumBalance);
                }
                keyboardDialog.setSupportNegative(true);
                keyboardDialog.setInitValue("");
                keyboardDialog.setKbOnTextChangeListener(new s(this));
                keyboardDialog.setKbOnConfirmListener(new s(this));
                keyboardDialog.show();
                break;
            case 4:
                CreditRepayModel creditRepayModel = new CreditRepayModel();
                AccountDetailActivity accountDetailActivity4 = this.f1176b;
                creditRepayModel.f1539a = ((AccountDetailViewModel) accountDetailActivity4.getViewModel()).getAccountEntity().type;
                creditRepayModel.c = ((AccountDetailViewModel) accountDetailActivity4.getViewModel()).getAccountEntity().id;
                if (creditRepayModel.f1539a == 2) {
                    creditRepayModel.f1540b = ((AccountDetailViewModel) accountDetailActivity4.getViewModel()).getAccountEntity().sumRepayCurrency;
                } else {
                    creditRepayModel.f1540b = ((AccountDetailViewModel) accountDetailActivity4.getViewModel()).getSumBalance();
                }
                DetailCreateStarter.startToCreateNew(accountDetailActivity4.getActivity(), creditRepayModel);
                break;
            default:
                AccountDetailActivity accountDetailActivity5 = this.f1176b;
                if (((AccountDetailViewModel) accountDetailActivity5.getViewModel()).getAccountEntity().type == 7) {
                    CreditRepayModel creditRepayModel2 = new CreditRepayModel();
                    creditRepayModel2.c = ((AccountDetailViewModel) accountDetailActivity5.getViewModel()).getAccountEntity().id;
                    double sumBalance2 = ((AccountDetailViewModel) accountDetailActivity5.getViewModel()).getSumBalance();
                    creditRepayModel2.f1540b = sumBalance2;
                    creditRepayModel2.f1539a = sumBalance2 > 0.0d ? 90 : 91;
                    DetailCreateStarter.startToCreateNew(accountDetailActivity5.getActivity(), creditRepayModel2);
                } else if (((AccountDetailViewModel) accountDetailActivity5.getViewModel()).getAccountEntity().type == 2) {
                    accountDetailActivity5.startActivity(InstallmentCreateActivity.create(accountDetailActivity5.getActivity(), -1L, ((AccountDetailViewModel) accountDetailActivity5.getViewModel()).getAccountEntity().id, true));
                }
                break;
        }
    }
}
