package com.cxincx.jz.main.budget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.BudgetTransferActivityBinding;
import com.cxincx.jz.main.budget.vm.BudgetTransferViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetTransferActivity extends XxActivity<BudgetTransferViewModel> {
    public BudgetTransferActivityBinding mBinding;

    public static Intent create(Context context, long j3) {
        return com.cxincx.jz.account.vm.e.a(context, BudgetTransferActivity.class, "init", j3);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateFrom() {
        if (((BudgetTransferViewModel) getViewModel()).getFromEntity() != null) {
            this.mBinding.tvFrom.setText(((BudgetTransferViewModel) getViewModel()).getFromEntity().name);
            this.mBinding.tvInfo.setText(getString(com.cxincx.jz.R.string.budget_transfer_tip, com.cxincx.jz.utils.b.a(((BudgetTransferViewModel) getViewModel()).getMaxAmount())));
        } else {
            this.mBinding.tvFrom.setText("");
            this.mBinding.tvInfo.setText("");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTo() {
        if (((BudgetTransferViewModel) getViewModel()).getToEntity() != null) {
            this.mBinding.tvTo.setText(((BudgetTransferViewModel) getViewModel()).getToEntity().name);
        } else {
            this.mBinding.tvTo.setText("");
        }
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(BudgetTransferViewModel budgetTransferViewModel) {
        return budgetTransferViewModel.getFromEntity() != null;
    }
    public void initContentView() {
        BudgetTransferActivityBinding budgetTransferActivityBindingInflate = BudgetTransferActivityBinding.inflate(getLayoutInflater());
        this.mBinding = budgetTransferActivityBindingInflate;
        setContentView(budgetTransferActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(BudgetTransferViewModel budgetTransferViewModel) {
        int i10 = 0;
        int i11 = 1;
        if (budgetTransferViewModel.isSpeedingType()) {
            setTitle(com.cxincx.jz.R.string.budget_transfer_label_speeding);
            this.mBinding.tvTip.setText(getString(com.cxincx.jz.R.string.budget_transfer_tip2, "预算"));
        } else {
            setTitle(com.cxincx.jz.R.string.budget_transfer_label_income);
            this.mBinding.tvTip.setText(getString(com.cxincx.jz.R.string.budget_transfer_tip2, "目标"));
        }
        this.mBinding.tvAmount.setOnClickListener(new com.cxincx.jz.book.a(14, this));
        this.mBinding.tvFrom.setOnClickListener(new k(this, budgetTransferViewModel, i10));
        this.mBinding.tvTo.setOnClickListener(new k(this, budgetTransferViewModel, i11));
        this.mBinding.btnSave.setOnClickListener(new k(this, budgetTransferViewModel, 2));
        updateFrom();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public BudgetTransferViewModel initViewModel(Bundle bundle) {
        return (BudgetTransferViewModel) new ViewModelProvider(this).get(BudgetTransferViewModel.class);
    }
}
