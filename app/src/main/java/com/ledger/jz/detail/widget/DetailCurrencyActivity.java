package com.ledger.jz.detail.widget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.DetailCurrencyActivityBinding;
import com.ledger.jz.detail.vm.DetailCurrencyViewModel;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCurrencyActivity extends XxSettingActivity<DetailCurrencyViewModel> {
    public DetailCurrencyActivityBinding mBinding;

    public static Intent create(Context context, double d, double d7, int i10, double d10, int i11, double d11, int i12, int i13) {
        Intent intent = new Intent(context, (Class<?>) DetailCurrencyActivity.class);
        intent.putExtra("init", d);
        intent.putExtra("init2", d7);
        intent.putExtra("init3", i10);
        intent.putExtra("init4", i11);
        intent.putExtra("init5", i12);
        intent.putExtra("init6", d10);
        intent.putExtra("init7", d11);
        intent.putExtra("init8", i13);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(DetailCurrencyViewModel detailCurrencyViewModel) {
        int currency = detailCurrencyViewModel.getCurrency();
        this.mBinding.layoutCurrency.setText(com.ledger.jz.setting.currency.c.d(currency).name);
        this.mBinding.layoutAmount.setVisibility(com.ledger.jz.setting.currency.c.i(currency) ? 8 : 0);
        this.mBinding.layoutAccountAmount.setVisibility((currency == detailCurrencyViewModel.getAccountCurrency() || com.ledger.jz.setting.currency.c.i(detailCurrencyViewModel.getAccountCurrency())) ? 8 : 0);
        if (DetailEntity.w(detailCurrencyViewModel.getDetailType())) {
            this.mBinding.layoutAccountAmount2.setVisibility(8);
        } else {
            this.mBinding.layoutAccountAmount2.setVisibility((currency == detailCurrencyViewModel.getAccountCurrency2() || com.ledger.jz.setting.currency.c.i(detailCurrencyViewModel.getAccountCurrency2())) ? 8 : 0);
        }
        this.mBinding.layoutCurrencyAmount.setText(com.ledger.jz.utils.b.a(detailCurrencyViewModel.getCurrencyAmount()));
        this.mBinding.layoutAmount.setText(com.ledger.jz.utils.b.a(detailCurrencyViewModel.getAmount()));
        this.mBinding.layoutAccountAmount.setText(com.ledger.jz.utils.b.a(detailCurrencyViewModel.getAccountAmount()));
        this.mBinding.layoutAccountAmount2.setText(com.ledger.jz.utils.b.a(detailCurrencyViewModel.getAccountAmount2()));
    }
    public void initContentView() {
        DetailCurrencyActivityBinding detailCurrencyActivityBindingInflate = DetailCurrencyActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailCurrencyActivityBindingInflate;
        setContentView(detailCurrencyActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(DetailCurrencyViewModel detailCurrencyViewModel) {
        this.mBinding.layoutAmount.setTitle(getString(com.ledger.jz.R.string.currency_detail_amount, com.ledger.jz.setting.currency.c.d(com.ledger.jz.core.state.d.s().a().currency).code));
        this.mBinding.layoutAccountAmount.setTitle(getString(com.ledger.jz.R.string.currency_detail_amount1, com.ledger.jz.setting.currency.c.d(detailCurrencyViewModel.getAccountCurrency()).code));
        this.mBinding.layoutAccountAmount2.setTitle(getString(com.ledger.jz.R.string.currency_detail_amount1, com.ledger.jz.setting.currency.c.d(detailCurrencyViewModel.getAccountCurrency2()).code));
        this.mBinding.layoutAmount.setText(com.ledger.jz.utils.b.a(detailCurrencyViewModel.getAmount()));
        this.mBinding.layoutCurrency.setText(com.ledger.jz.setting.currency.c.d(detailCurrencyViewModel.getCurrency()).name);
        updateView(detailCurrencyViewModel);
        this.mBinding.layoutCurrencyAmount.setOnClickListener(new d(this, detailCurrencyViewModel, 0));
        this.mBinding.layoutCurrency.setOnClickListener(new d(this, detailCurrencyViewModel, 1));
        this.mBinding.layoutAmount.setOnClickListener(new d(this, detailCurrencyViewModel, 2));
        this.mBinding.layoutAccountAmount.setOnClickListener(new d(this, detailCurrencyViewModel, 3));
        this.mBinding.layoutAccountAmount2.setOnClickListener(new d(this, detailCurrencyViewModel, 4));
        this.mBinding.btnSave.setOnClickListener(new d(this, detailCurrencyViewModel, 5));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public DetailCurrencyViewModel initViewModel(Bundle bundle) {
        return (DetailCurrencyViewModel) new ViewModelProvider(this).get(DetailCurrencyViewModel.class);
    }
}
