package com.ledger.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.account.vm.AccountBalanceNotifyViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.AccountBalanceNotifyActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class AccountBalanceNotifyActivity extends XxSettingActivity<AccountBalanceNotifyViewModel> {
    public AccountBalanceNotifyActivityBinding mBinding;

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) AccountBalanceNotifyActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updatePreview() {
        StringBuilder sbV = androidx.appcompat.app.f.v(getString(((AccountBalanceNotifyViewModel) getViewModel()).getEntity().isGreater ? com.ledger.jz.R.string.account_balance_greater : com.ledger.jz.R.string.account_balance_less));
        sbV.append(com.ledger.jz.utils.b.f(((AccountBalanceNotifyViewModel) getViewModel()).getEntity().amount, ((AccountBalanceNotifyViewModel) getViewModel()).getCurrency()));
        this.mBinding.tvPreview.setText(getString(((AccountBalanceNotifyViewModel) getViewModel()).isCredit() ? com.ledger.jz.R.string.account_balance_preview_credit : com.ledger.jz.R.string.account_balance_preview, ((AccountBalanceNotifyViewModel) getViewModel()).getAccountName(), sbV.toString()));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateType() {
        this.mBinding.tvType.setText(getString(((AccountBalanceNotifyViewModel) getViewModel()).getEntity().isGreater ? com.ledger.jz.R.string.account_balance_greater : com.ledger.jz.R.string.account_balance_less));
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(AccountBalanceNotifyViewModel accountBalanceNotifyViewModel) {
        return accountBalanceNotifyViewModel.getEntity() != null;
    }
    public void initContentView() {
        AccountBalanceNotifyActivityBinding accountBalanceNotifyActivityBindingInflate = AccountBalanceNotifyActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountBalanceNotifyActivityBindingInflate;
        setContentView(accountBalanceNotifyActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(AccountBalanceNotifyViewModel accountBalanceNotifyViewModel) {
        if (accountBalanceNotifyViewModel.isCredit()) {
            this.mBinding.ckbOpen.setSubTitle(com.ledger.jz.R.string.account_balance_open_sub_credit);
        }
        this.mBinding.tvType.setOnClickListener(new a(this, accountBalanceNotifyViewModel, 0));
        updateType();
        this.mBinding.tvAmount.setOnClickListener(new a(this, accountBalanceNotifyViewModel, 1));
        this.mBinding.tvAmount.setText(com.ledger.jz.utils.b.a(accountBalanceNotifyViewModel.getEntity().amount));
        this.mBinding.ckbOpen.setOnCheckedChangeListener(new c(this, 0));
        this.mBinding.ckbOpen.setChecked(accountBalanceNotifyViewModel.isEditMode());
        this.mBinding.btnSave.setOnClickListener(new a(this, accountBalanceNotifyViewModel, 2));
        updatePreview();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public AccountBalanceNotifyViewModel initViewModel(Bundle bundle) {
        return (AccountBalanceNotifyViewModel) new ViewModelProvider(this).get(AccountBalanceNotifyViewModel.class);
    }
}
