package com.cxincx.jz.account;

import android.os.Bundle;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.AccountSortHomeActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSortHomeActivity extends XxSettingActivity<BaseViewModel> {
    public AccountSortHomeActivityBinding mBinding;
    public int mInitType;

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView() {
        int i10 = com.cxincx.jz.core.state.d.s().accountSort;
        if (i10 == 0) {
            this.mBinding.tvSort.setVisibility(0);
        } else {
            this.mBinding.tvSort.setVisibility(8);
        }
        this.mBinding.tvSortType.setText(getResources().getStringArray(com.cxincx.jz.R.array.sort_type)[i10]);
    }
    public void initContentView() {
        AccountSortHomeActivityBinding accountSortHomeActivityBindingInflate = AccountSortHomeActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountSortHomeActivityBindingInflate;
        setContentView(accountSortHomeActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.ckbCredit.setChecked(o1.a.f7875i && AppConfigEntity.a("credit_sort_auto", false));
        this.mBinding.ckbCredit.setOnCheckedChangeListener(new o0(this, 0));
        this.mBinding.ckbCreditAmount.setChecked(AppConfigEntity.a("credit_sort_auto_amount", false));
        this.mBinding.ckbCreditAmount.setOnCheckedChangeListener(new o0(this, 1));
        this.mBinding.tvSort.setOnClickListener(new p0(this, 0));
        this.mBinding.tvGroupSort.setOnClickListener(new p0(this, 1));
        this.mBinding.tvSortType.setOnClickListener(new p0(this, 2));
        updateView();
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mInitType = com.cxincx.jz.core.state.d.s().accountSort;
        return null;
    }
    public boolean onBackPressedCompat() {
        if (this.mInitType == com.cxincx.jz.core.state.d.s().accountSort) {
            return false;
        }
        da.e.b().e(new z2.e());
        return false;
    }
}
