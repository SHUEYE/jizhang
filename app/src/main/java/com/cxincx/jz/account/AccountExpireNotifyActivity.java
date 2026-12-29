package com.cxincx.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.account.vm.AccountExpireNotifyViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.AccountExpireNotifyActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class AccountExpireNotifyActivity extends XxSettingActivity<AccountExpireNotifyViewModel> {
    public AccountExpireNotifyActivityBinding mBinding;

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) AccountExpireNotifyActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updatePreview() {
        String strN = ((AccountExpireNotifyViewModel) getViewModel()).getEntity().n(this, false, true);
        if (strN == null) {
            this.mBinding.tvPreview.setVisibility(8);
        } else {
            this.mBinding.tvPreview.setVisibility(0);
            this.mBinding.tvPreview.setText(Html.fromHtml(strN));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTime() {
        this.mBinding.tvExpire.setText(((AccountExpireNotifyViewModel) getViewModel()).getEntity().expireDate == null ? "无" : o1.h.v(((AccountExpireNotifyViewModel) getViewModel()).getEntity().expireDate.getTime()));
        updatePreview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView() {
        if (this.mBinding.ckbOpen.c.isChecked()) {
            this.mBinding.tvType.setVisibility(0);
            this.mBinding.tvExpire.setVisibility(0);
            this.mBinding.chipGroup.setVisibility(0);
            updatePreview();
            return;
        }
        this.mBinding.tvType.setVisibility(8);
        this.mBinding.tvExpire.setVisibility(8);
        this.mBinding.chipGroup.setVisibility(8);
        this.mBinding.tvPreview.setVisibility(8);
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(AccountExpireNotifyViewModel accountExpireNotifyViewModel) {
        return accountExpireNotifyViewModel.getEntity() != null;
    }
    public void initContentView() {
        AccountExpireNotifyActivityBinding accountExpireNotifyActivityBindingInflate = AccountExpireNotifyActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountExpireNotifyActivityBindingInflate;
        setContentView(accountExpireNotifyActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountExpireNotifyViewModel accountExpireNotifyViewModel) {
        this.mBinding.tvTip.autoVisibility("account_expire_notify_tip");
        this.mBinding.ckbOpen.setChecked(accountExpireNotifyViewModel.getEntity().expireDate != null);
        this.mBinding.ckbOpen.setOnCheckedChangeListener(new c(this, 2));
        this.mBinding.tvType.setText(getResources().getStringArray(com.cxincx.jz.R.array.account_create_expire_ckb_simple)[accountExpireNotifyViewModel.getExpireTextIndex()]);
        this.mBinding.tvType.setOnClickListener(new b0(this, accountExpireNotifyViewModel, 0));
        updateTime();
        this.mBinding.tvExpire.setOnClickListener(new b0(this, accountExpireNotifyViewModel, 1));
        this.mBinding.tvAddMonth.setOnClickListener(new d0(this, 0));
        this.mBinding.tvSubMonth.setOnClickListener(new d0(this, 1));
        this.mBinding.tvAddYear.setOnClickListener(new d0(this, 2));
        this.mBinding.tvSubYear.setOnClickListener(new d0(this, 3));
        this.mBinding.btnSave.setOnClickListener(new b0(this, accountExpireNotifyViewModel, 2));
        updateView();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountExpireNotifyViewModel initViewModel(Bundle bundle) {
        return (AccountExpireNotifyViewModel) new ViewModelProvider(this).get(AccountExpireNotifyViewModel.class);
    }
}
