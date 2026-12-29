package com.cxincx.jz.account;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.account.vm.AccountDetailCheckViewModel;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.databinding.AccountReconciliationActivityBinding;
import com.cxincx.jz.detail.adapter.DetailReconciliationListAdapter;
import com.cxincx.jz.detail.search.SearchFilterActivity;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountDetailCheckActivity extends XxLoadingActivity<AccountDetailCheckViewModel> {
    public static final int REQUEST_FILTER = 0;
    public DetailReconciliationListAdapter mAdapter;
    public AccountReconciliationActivityBinding mBinding;
    public MenuItem mMenuItem;
    public String[] mTitles;
    public final x3.d mVoiceRecordHelper = new x3.d();

    /* JADX INFO: Access modifiers changed from: private */
    public void showConfirmDialog(boolean z4) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setTitle(z4 ? com.cxincx.jz.R.string.account_reconciliation_confirm_title : com.cxincx.jz.R.string.account_reconciliation_not_confirm_title);
        materialAlertDialogBuilder.setMessage(z4 ? com.cxincx.jz.R.string.account_reconciliation_confirm_msg : com.cxincx.jz.R.string.account_reconciliation_not_confirm_msg);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) new w(this, z4, 0));
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteItemDialog(DetailEntity detailEntity) {
        com.cxincx.jz.account.vm.b.u(this, detailEntity, false, new b(3, detailEntity));
    }

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) AccountDetailCheckActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTitle() {
        int currentMode = ((AccountDetailCheckViewModel) getViewModel()).getCurrentMode();
        this.mBinding.tvTitle.setText(this.mTitles[currentMode]);
        if (currentMode == 0) {
            this.mBinding.layoutTitle.setBackgroundColor(com.cxincx.jz.core.util.c.b(this));
            int iB = f6.e.b(this, a6.c.colorOnError, ViewCompat.MEASURED_STATE_MASK);
            this.mBinding.tvTitle.setTextColor(iB);
            this.mBinding.imgMore.setImageTintList(ColorStateList.valueOf(iB));
            return;
        }
        if (currentMode == 1) {
            this.mBinding.layoutTitle.setBackgroundColor(com.cxincx.jz.core.util.c.g(this));
            int iB2 = f6.e.b(this, a6.c.colorOnPrimary, ViewCompat.MEASURED_STATE_MASK);
            this.mBinding.tvTitle.setTextColor(iB2);
            this.mBinding.imgMore.setImageTintList(ColorStateList.valueOf(iB2));
            return;
        }
        this.mBinding.layoutTitle.setBackgroundColor(f6.e.b(this, a6.c.colorSecondary, ViewCompat.MEASURED_STATE_MASK));
        int iB3 = f6.e.b(this, a6.c.colorOnSecondary, ViewCompat.MEASURED_STATE_MASK);
        this.mBinding.tvTitle.setTextColor(iB3);
        this.mBinding.imgMore.setImageTintList(ColorStateList.valueOf(iB3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(AccountDetailCheckViewModel accountDetailCheckViewModel) {
        String str;
        String str2;
        CurrencyEntity currencyEntityD = com.cxincx.jz.setting.currency.c.d(accountDetailCheckViewModel.getAccountEntity().currency);
        if (com.cxincx.jz.setting.currency.c.i((int) currencyEntityD.id)) {
            str = "";
        } else {
            str = " " + currencyEntityD.code;
        }
        if (accountDetailCheckViewModel.getAccountEntity().type == 2) {
            str2 = getString(com.cxincx.jz.R.string.account_create_credit_limit_balance) + " " + com.cxincx.jz.utils.b.e(accountDetailCheckViewModel.getBalance() + accountDetailCheckViewModel.getAccountEntity().maxLimit) + str;
        } else {
            str2 = getString(com.cxincx.jz.R.string.account_create_amount) + " " + com.cxincx.jz.utils.b.e(accountDetailCheckViewModel.getBalance()) + str;
        }
        getSupportActionBar().setSubtitle(str2);
        DetailReconciliationListAdapter detailReconciliationListAdapter = this.mAdapter;
        if (detailReconciliationListAdapter != null) {
            detailReconciliationListAdapter.updateData(accountDetailCheckViewModel.getList());
            return;
        }
        DetailReconciliationListAdapter detailReconciliationListAdapter2 = new DetailReconciliationListAdapter(getActivity(), accountDetailCheckViewModel.getList(), accountDetailCheckViewModel.getAccountEntity());
        this.mAdapter = detailReconciliationListAdapter2;
        detailReconciliationListAdapter2.setOnItemClickListener(new v(this));
        this.mAdapter.setOnItemLongClickListener(new v(this));
        this.mAdapter.setOnCheckBoxClickListener(new j7.d(6, this, accountDetailCheckViewModel));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(AccountDetailCheckViewModel accountDetailCheckViewModel) {
        return accountDetailCheckViewModel.getAccountEntity() != null;
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        AccountReconciliationActivityBinding accountReconciliationActivityBindingInflate = AccountReconciliationActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountReconciliationActivityBindingInflate;
        setContentView(accountReconciliationActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.cxincx.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountDetailCheckViewModel accountDetailCheckViewModel) {
        setActionBarTitle(accountDetailCheckViewModel.getAccountEntity().name);
        this.mTitles = getResources().getStringArray(com.cxincx.jz.R.array.account_reconciliation_title);
        updateTitle();
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        c4.a aVar = new c4.a(2, this, accountDetailCheckViewModel);
        this.mBinding.imgMore.setOnClickListener(aVar);
        this.mBinding.tvTitle.setOnClickListener(aVar);
        w3.a.a(this.mBinding.fab);
        this.mBinding.fab.setOnClickListener(new u(0, this));
        accountDetailCheckViewModel.getDetailList().observe(this, new Observer<List<DetailEntity>>() { // from class: com.cxincx.jz.account.AccountDetailCheckActivity.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(List<DetailEntity> list) {
                AccountDetailCheckActivity.this.dismissContentLoading();
                AccountDetailCheckActivity accountDetailCheckActivity = AccountDetailCheckActivity.this;
                accountDetailCheckActivity.updateView((AccountDetailCheckViewModel) accountDetailCheckActivity.getViewModel());
            }
        });
        if (!AppConfigEntity.a("show_account_rec_tip", false)) {
            AppConfigEntity.d(Boolean.TRUE, "show_account_rec_tip");
            com.cxincx.jz.widget.dialog.d.t(this, getString(com.cxincx.jz.R.string.account_reconciliation), getString(com.cxincx.jz.R.string.account_reconciliation_info));
        }
        this.mVoiceRecordHelper.d(this, this.mBinding.fab);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountDetailCheckViewModel initViewModel(Bundle bundle) {
        return (AccountDetailCheckViewModel) new ViewModelProvider(this).get(AccountDetailCheckViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && intent != null && i10 == 0) {
            ((AccountDetailCheckViewModel) getViewModel()).setFilterModel((DetailFilterModel) intent.getParcelableExtra("result"));
            updateView((AccountDetailCheckViewModel) getViewModel());
            MenuItem menuItem = this.mMenuItem;
            if (menuItem != null) {
                menuItem.setIcon((((AccountDetailCheckViewModel) getViewModel()).getFilterModel() == null || ((AccountDetailCheckViewModel) getViewModel()).getFilterModel().l()) ? com.cxincx.jz.R.drawable.ic_action_filter : com.cxincx.jz.R.drawable.ic_action_filter_check);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (!((AccountDetailCheckViewModel) getViewModel()).isUse()) {
            return false;
        }
        ConfigEntity configEntityS = com.cxincx.jz.core.state.d.s();
        int i10 = configEntityS.rc + 1;
        configEntityS.rc = i10;
        if (i10 <= s5.a.i()) {
            com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
        }
        da.e.b().e(new k3.g());
        return false;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_filter, menu);
        this.mMenuItem = menu.findItem(com.cxincx.jz.R.id.action_filter);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
        this.mVoiceRecordHelper.e();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        showContentLoading();
        ((AccountDetailCheckViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_filter) {
            return super.onOptionsItemSelected(menuItem);
        }
        startActivityForResult(SearchFilterActivity.create(this, ((AccountDetailCheckViewModel) getViewModel()).getFilterModel(), 3, 0), 0);
        return true;
    }
    public void onStart() {
        super.onStart();
        kotlin.reflect.w.z(this);
    }
    public void onStop() {
        super.onStop();
        this.mVoiceRecordHelper.f();
    }
}
