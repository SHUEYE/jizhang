package com.ledger.jz.setting.bx;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.databinding.BxConfirmActivityBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.u0;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.bx.vm.BxConfirmViewModel;
import com.ledger.jz.setting.bx.vm.BxParams;
import com.hjq.toast.Toaster;
import java.util.HashSet;
import java.util.Iterator;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public class BxConfirmActivity extends SelectDialogWrapActivity<BxConfirmViewModel> {
    public BxConfirmActivityBinding mBinding;

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save(double d, boolean z4) {
        if (((BxConfirmViewModel) getViewModel()).getAccountEntity() == null) {
            Toaster.show(com.ledger.jz.R.string.bx_account_none);
        } else {
            showLoadingDialog(com.ledger.jz.R.string.doing);
            new e(this, d, z4).f(new Void[0]);
        }
    }

    public static void start(Context context, @NonNull HashSet<DetailEntity> hashSet, BxParams bxParams, long j3) {
        long[] jArr = new long[hashSet.size()];
        Iterator<DetailEntity> it = hashSet.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().id;
            i10++;
        }
        Intent intent = new Intent(context, (Class<?>) BxConfirmActivity.class);
        intent.putExtra("init", jArr);
        if (bxParams != null) {
            intent.putExtra("init2", bxParams);
        }
        intent.putExtra("init3", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCurrency() {
        BxConfirmViewModel bxConfirmViewModel = (BxConfirmViewModel) getViewModel();
        if (com.ledger.jz.setting.currency.c.i(bxConfirmViewModel.getCurrency()) && bxConfirmViewModel.getCurrency() == bxConfirmViewModel.getAccountCurrency()) {
            this.mBinding.tvBxAmountTitle.setText(com.ledger.jz.R.string.bx_amount_title);
        } else {
            this.mBinding.tvBxAmountTitle.setText(getString(com.ledger.jz.R.string.bx_amount_title2, com.ledger.jz.setting.currency.c.d(bxConfirmViewModel.getCurrency()).code));
        }
        if (bxConfirmViewModel.getCurrency() == bxConfirmViewModel.getAccountCurrency()) {
            this.mBinding.tvCurrencyTip.setVisibility(8);
        } else {
            this.mBinding.tvCurrencyTip.setVisibility(0);
            this.mBinding.tvCurrencyTip.setText(getString(com.ledger.jz.R.string.bx_currency_tip, com.ledger.jz.setting.currency.c.d(bxConfirmViewModel.getCurrency()).code, com.ledger.jz.setting.currency.c.d(bxConfirmViewModel.getAccountCurrency()).code));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateFinishCkb(double d) {
        if (((BxConfirmViewModel) getViewModel()).getList().size() != 1) {
            this.mBinding.ckbFinish.setChecked(true);
            this.mBinding.ckbFinish.setEnabled(false);
            this.mBinding.tvTip.setText(com.ledger.jz.R.string.bx_ckb_finish_tip2);
        } else if (d >= ((BxConfirmViewModel) getViewModel()).getAmount()) {
            this.mBinding.ckbFinish.setChecked(true);
            this.mBinding.ckbFinish.setEnabled(false);
            this.mBinding.tvTip.setText(com.ledger.jz.R.string.bx_ckb_finish_tip);
        } else {
            this.mBinding.ckbFinish.setChecked(false);
            this.mBinding.ckbFinish.setEnabled(true);
            this.mBinding.tvTip.setText(com.ledger.jz.R.string.bx_ckb_finish_tip_def);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(BxConfirmViewModel bxConfirmViewModel) {
        return bxConfirmViewModel.getList() != null;
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        BxConfirmActivityBinding bxConfirmActivityBindingInflate = BxConfirmActivityBinding.inflate(getLayoutInflater());
        this.mBinding = bxConfirmActivityBindingInflate;
        setContentView(bxConfirmActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(BxConfirmViewModel bxConfirmViewModel) {
        this.mAppBarLayout.setBackgroundColor(com.ledger.jz.core.util.c.h(this));
        double initAmount = bxConfirmViewModel.getInitAmount();
        this.mBinding.tvBxAmount.setText(com.ledger.jz.utils.b.a(initAmount));
        int i10 = 0;
        int i11 = 1;
        this.mBinding.tvInfo.setText(getString(com.ledger.jz.R.string.bx_sum_info, Integer.valueOf(bxConfirmViewModel.getList().size()), com.ledger.jz.utils.b.b(bxConfirmViewModel.getAmount(), bxConfirmViewModel.getCurrency())));
        if (bxConfirmViewModel.getAccountEntity() != null) {
            this.mBinding.tvBxAccount.setText(bxConfirmViewModel.getAccountEntity().name);
        } else {
            this.mBinding.tvBxAccount.setText(com.ledger.jz.R.string.bx_account_none);
        }
        updateFinishCkb(initAmount);
        updateCurrency();
        this.mBinding.tvBxAmount.setOnClickListener(new u0(3));
        BxConfirmActivityBinding bxConfirmActivityBinding = this.mBinding;
        bxConfirmActivityBinding.keyboard.setInitValue(bxConfirmActivityBinding.tvBxAmount.getText().toString());
        this.mBinding.keyboard.setType(2);
        this.mBinding.keyboard.setKbOnConfirmListener(new a(this));
        this.mBinding.keyboard.setKbOnTextChangeListener(new a(this));
        this.mBinding.tvBxAccount.setOnClickListener(new com.ledger.jz.book.a(22, this));
        this.mBinding.tvDate.setText(h.v(bxConfirmViewModel.getDate().getTime()));
        this.mBinding.tvTime.setText(h.n(bxConfirmViewModel.getDate().getTime()));
        this.mBinding.tvDate.setOnClickListener(new c(this, bxConfirmViewModel, i10));
        this.mBinding.tvTime.setOnClickListener(new c(this, bxConfirmViewModel, i11));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public BxConfirmViewModel initViewModel(Bundle bundle) {
        return (BxConfirmViewModel) new ViewModelProvider(this).get(BxConfirmViewModel.class);
    }
}
