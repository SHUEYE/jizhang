package com.ledger.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.account.vm.AccountTypeCreateViewModel;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.AccountTypeCreateActivityBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public class AccountTypeCreateActivity extends XxActivity<AccountTypeCreateViewModel> {
    public AccountTypeCreateActivityBinding mBinding;

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.ledger.jz.R.string.account_type_add_hint);
        } else if (!((AccountTypeCreateViewModel) getViewModel()).verifyTagName(strK)) {
            Toaster.show(com.ledger.jz.R.string.account_type_add_error_name);
        } else {
            ((AccountTypeCreateViewModel) getViewModel()).addTag(strK, this.mBinding.edtRemark.getText().toString().trim());
            finish();
        }
    }

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) AccountTypeCreateActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        AccountTypeCreateActivityBinding accountTypeCreateActivityBindingInflate = AccountTypeCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountTypeCreateActivityBindingInflate;
        setContentView(accountTypeCreateActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(AccountTypeCreateViewModel accountTypeCreateViewModel) {
        if (accountTypeCreateViewModel.isEditMode()) {
            this.mBinding.edtName.setText(accountTypeCreateViewModel.getEditEntity().name);
            TextInputEditText textInputEditText = this.mBinding.edtName;
            textInputEditText.setSelection(textInputEditText.getText().length());
            this.mBinding.edtRemark.setText(accountTypeCreateViewModel.getEditEntity().remark == null ? "" : accountTypeCreateViewModel.getEditEntity().remark);
            TextInputEditText textInputEditText2 = this.mBinding.edtRemark;
            textInputEditText2.setSelection(textInputEditText2.getText().length());
        } else {
            kotlin.collections.z.n(this.mBinding.edtName, getActivity());
        }
        this.mBinding.btnSave.setOnClickListener(new u(3, this));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public AccountTypeCreateViewModel initViewModel(Bundle bundle) {
        return (AccountTypeCreateViewModel) new ViewModelProvider(this).get(AccountTypeCreateViewModel.class);
    }
}
