package com.ledger.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.account.adapter.AccountListAdapter;
import com.ledger.jz.account.vm.AccountHiddenListViewModel;
import com.ledger.jz.base.XxLoadingActivity;
import com.ledger.jz.databinding.AccountListActivityHeaderBinding;
import com.ledger.jz.databinding.AccountManageActivityBinding;
import com.ledger.jz.widget.EmptyView;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountListActivity extends XxLoadingActivity<AccountHiddenListViewModel> {
    public AccountListAdapter mAdapter;
    public AccountManageActivityBinding mBinding;
    public AccountListActivityHeaderBinding mHeaderBinding;
    public SearchView mSearchView;

    public static void start(Context context, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) AccountListActivity.class);
        intent.putExtra("init", z4);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateList(List<com.ledger.jz.account.vm.j> list) {
        AccountListAdapter accountListAdapter = this.mAdapter;
        if (accountListAdapter == null) {
            AccountListAdapter accountListAdapter2 = new AccountListAdapter(getActivity(), list);
            this.mAdapter = accountListAdapter2;
            accountListAdapter2.setHeaderCount(1);
            this.mAdapter.setShowGroupAmount(true);
            this.mAdapter.setOnChildClickListener(new b(10, this));
            this.mBinding.rvList.setAdapter(this.mAdapter);
        } else {
            accountListAdapter.updateData(list);
        }
        this.mHeaderBinding.tvPreview.setText(((AccountHiddenListViewModel) getViewModel()).getSum(this, list));
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        AccountManageActivityBinding accountManageActivityBindingInflate = AccountManageActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountManageActivityBindingInflate;
        setContentView(accountManageActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvList);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(AccountHiddenListViewModel accountHiddenListViewModel) {
        if (!accountHiddenListViewModel.isOnlyHidden()) {
            setTitle(com.ledger.jz.R.string.menu_account);
        }
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        EmptyView emptyView = (EmptyView) findViewById(com.ledger.jz.R.id.empty_view);
        if (accountHiddenListViewModel.isOnlyHidden()) {
            emptyView.setText(com.ledger.jz.R.string.account_hide_empty_tip);
        } else {
            emptyView.setText(com.ledger.jz.R.string.account_empty_tip);
        }
        this.mBinding.rvList.setEmptyView(emptyView);
        AccountListActivityHeaderBinding accountListActivityHeaderBindingInflate = AccountListActivityHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        this.mHeaderBinding = accountListActivityHeaderBindingInflate;
        this.mBinding.rvList.addHeaderView(accountListActivityHeaderBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public AccountHiddenListViewModel initViewModel(Bundle bundle) {
        AccountHiddenListViewModel accountHiddenListViewModel = (AccountHiddenListViewModel) new ViewModelProvider(this).get(AccountHiddenListViewModel.class);
        accountHiddenListViewModel.getAccountGroupModelLiveData().observe(this, new Observer<List<com.ledger.jz.account.vm.j>>() { // from class: com.ledger.jz.account.AccountListActivity.2
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(List<com.ledger.jz.account.vm.j> list) {
                AccountListActivity.this.dismissContentLoading();
                if (AccountListActivity.this.mSearchView == null || AccountListActivity.this.mSearchView.isIconified() || TextUtils.isEmpty(AccountListActivity.this.mSearchView.getQuery().toString())) {
                    AccountListActivity.this.updateList(list);
                } else {
                    AccountListActivity accountListActivity = AccountListActivity.this;
                    accountListActivity.updateList(((AccountHiddenListViewModel) accountListActivity.getViewModel()).query(AccountListActivity.this.mSearchView.getQuery().toString().trim()));
                }
            }
        });
        return accountHiddenListViewModel;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_search_view, menu);
        SearchView searchView = (SearchView) menu.findItem(com.ledger.jz.R.id.action_search).getActionView();
        this.mSearchView = searchView;
        searchView.setMaxWidth(f1.b.m());
        this.mSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.ledger.jz.account.AccountListActivity.1
            /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onQueryTextChange(String str) {
                if (TextUtils.isEmpty(str)) {
                    AccountListActivity accountListActivity = AccountListActivity.this;
                    accountListActivity.updateList(((AccountHiddenListViewModel) accountListActivity.getViewModel()).loadList());
                    return true;
                }
                String strTrim = str.trim();
                AccountListActivity accountListActivity2 = AccountListActivity.this;
                accountListActivity2.updateList(((AccountHiddenListViewModel) accountListActivity2.getViewModel()).query(strTrim));
                return true;
            }
            public boolean onQueryTextSubmit(String str) {
                return false;
            }
        });
        if (!((AccountHiddenListViewModel) getViewModel()).isOnlyHidden()) {
            this.mSearchView.setIconified(false);
        }
        return super.onCreateOptionsMenu(menu);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountAutoHide(z2.a aVar) {
        j7.c.a("onEventAccountAutoHide");
        ((AccountHiddenListViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountUpdate(z2.e eVar) {
        ((AccountHiddenListViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        ((AccountHiddenListViewModel) getViewModel()).loadData();
    }
}
