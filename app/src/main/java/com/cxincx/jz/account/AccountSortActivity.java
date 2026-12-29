package com.cxincx.jz.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.account.adapter.AccountListAdapter;
import com.cxincx.jz.account.vm.AccountManageViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.AccountSortActivityBinding;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSortActivity extends XxActivity<AccountManageViewModel> {
    public AccountListAdapter mAdapter;
    public AccountSortActivityBinding mBinding;
    public boolean mChanged = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<com.cxincx.jz.account.vm.j> list) {
        AccountListAdapter accountListAdapter = new AccountListAdapter(getActivity(), list);
        this.mAdapter = accountListAdapter;
        accountListAdapter.setShowGroupAmount(false);
        this.mAdapter.setShowSortButton(true, new m0(this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        AccountSortActivityBinding accountSortActivityBindingInflate = AccountSortActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountSortActivityBindingInflate;
        setContentView(accountSortActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvList);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountManageViewModel accountManageViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        AccountSortActivityBinding accountSortActivityBinding = this.mBinding;
        accountSortActivityBinding.rvList.setEmptyView(accountSortActivityBinding.emptyView);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.addFooterView(LayoutInflater.from(this).inflate(com.cxincx.jz.R.layout.account_sort_tip, (ViewGroup) this.mBinding.rvList, false));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setOnItemMoveListener(new AccountK0(this));
        this.mBinding.rvList.setOnItemStateChangedListener(new l0(this));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountManageViewModel initViewModel(Bundle bundle) {
        AccountManageViewModel accountManageViewModel = (AccountManageViewModel) new ViewModelProvider(this).get(AccountManageViewModel.class);
        accountManageViewModel.setShowHidden(false);
        accountManageViewModel.setShowGroupIfItemCountMoreThen(1);
        accountManageViewModel.getAccountGroupModelLiveData().observe(this, new Observer<List<com.cxincx.jz.account.vm.j>>() { // from class: com.cxincx.jz.account.AccountSortActivity.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.cxincx.jz.account.vm.j> list) {
                AccountSortActivity.this.updateList(list);
            }
        });
        return accountManageViewModel;
    }
    public boolean onBackPressedCompat() {
        if (!this.mChanged) {
            return false;
        }
        da.e.b().e(new z2.e());
        return false;
    }
}
