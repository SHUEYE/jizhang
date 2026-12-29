package com.ledger.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.databinding.PreConfirmActivityBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.PreIncomeConfirmViewModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.bx.vm.BxParams;
import com.hjq.toast.Toaster;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class PreIncomeConfirmActivity extends SelectDialogWrapActivity<PreIncomeConfirmViewModel> {
    public PreConfirmActivityBinding mBinding;

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        if (((PreIncomeConfirmViewModel) getViewModel()).getAccountEntity() == null) {
            this.mBinding.tvBxAccount.setText(((PreIncomeConfirmViewModel) getViewModel()).isPreSpeeding() ? com.ledger.jz.R.string.pre_speeding_account_none : com.ledger.jz.R.string.pre_account_none);
            return;
        }
        double dB = com.ledger.jz.core.util.d.B(this.mBinding.tvAmount.getText().toString());
        if (dB <= 0.0d) {
            Toaster.show(com.ledger.jz.R.string.budget_create_tip_amount);
        } else {
            showLoadingDialog(com.ledger.jz.R.string.doing);
            new g2(this, dB).f(new Void[0]);
        }
    }

    public static void start(Context context, @NonNull HashSet<DetailEntity> hashSet, boolean z4, BxParams bxParams) {
        long[] jArr = new long[hashSet.size()];
        Iterator<DetailEntity> it = hashSet.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().id;
            i10++;
        }
        Intent intent = new Intent(context, (Class<?>) PreIncomeConfirmActivity.class);
        intent.putExtra("init", jArr);
        intent.putExtra("init2", z4);
        intent.putExtra(AutoWidget.INIT_AUTO_DATA, bxParams);
        context.startActivity(intent);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        PreConfirmActivityBinding preConfirmActivityBindingInflate = PreConfirmActivityBinding.inflate(getLayoutInflater());
        this.mBinding = preConfirmActivityBindingInflate;
        setContentView(preConfirmActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(PreIncomeConfirmViewModel preIncomeConfirmViewModel) {
        int i10 = 0;
        int i11 = 1;
        this.mAppBarLayout.setBackgroundColor(com.ledger.jz.core.util.c.h(this));
        if (preIncomeConfirmViewModel.getAccountEntity() != null) {
            this.mBinding.tvBxAccount.setText(preIncomeConfirmViewModel.getAccountEntity().name);
        } else {
            this.mBinding.tvBxAccount.setText(preIncomeConfirmViewModel.isPreSpeeding() ? com.ledger.jz.R.string.pre_speeding_account_none : com.ledger.jz.R.string.pre_account_none);
        }
        this.mBinding.tvAmount.setText(com.ledger.jz.utils.b.a(preIncomeConfirmViewModel.getSumAmount()));
        this.mBinding.tvBxAccount.setOnClickListener(new d2(this, i10));
        this.mBinding.tvDate.setText(o1.h.v(preIncomeConfirmViewModel.getDate().getTime()));
        this.mBinding.tvTime.setText(o1.h.n(preIncomeConfirmViewModel.getDate().getTime()));
        this.mBinding.tvDate.setOnClickListener(new e2(this, preIncomeConfirmViewModel, i10));
        this.mBinding.tvTime.setOnClickListener(new e2(this, preIncomeConfirmViewModel, i11));
        if (preIncomeConfirmViewModel.isPreSpeeding()) {
            this.mBinding.tvBxAccount.setTitle(com.ledger.jz.R.string.pre_account_speeding);
            this.mBinding.tvDate.setTitle(com.ledger.jz.R.string.pre_speeding_date);
            this.mBinding.tvTime.setTitle(com.ledger.jz.R.string.pre_speeding_time);
            this.mBinding.tvAmountTitle.setText(com.ledger.jz.R.string.pre_amount_speeding);
            setActionBarTitle(com.ledger.jz.R.string.pre_speeding_confirm);
        }
        if (preIncomeConfirmViewModel.getList() == null || preIncomeConfirmViewModel.getList().size() != 1) {
            this.mRootView.setBackgroundColor(com.ledger.jz.core.util.c.h(this));
            this.mBinding.keyboard.setVisibility(8);
            this.mBinding.ckb.setVisibility(0);
            this.mBinding.ckb.setText(getString(com.ledger.jz.R.string.pre_income_one, preIncomeConfirmViewModel.isPreSpeeding() ? "付款" : "收款"));
            this.mBinding.btnSave.setVisibility(0);
            this.mBinding.btnSave.setOnClickListener(new d2(this, i11));
            this.mBinding.tvAmount.setOnClickListener(new g(6, preIncomeConfirmViewModel));
            return;
        }
        this.mBinding.btnSave.setVisibility(8);
        this.mBinding.ckb.setVisibility(8);
        this.mBinding.keyboard.setVisibility(0);
        this.mBinding.keyboard.setType(2);
        PreConfirmActivityBinding preConfirmActivityBinding = this.mBinding;
        preConfirmActivityBinding.keyboard.setInitValue(preConfirmActivityBinding.tvAmount.getText().toString());
        this.mBinding.keyboard.setKbOnTextChangeListener(new f2(this));
        this.mBinding.keyboard.setKbOnConfirmListener(new f2(this));
        this.mBinding.tvAmount.setOnClickListener(new u0(1));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public PreIncomeConfirmViewModel initViewModel(Bundle bundle) {
        return (PreIncomeConfirmViewModel) new ViewModelProvider(this).get(PreIncomeConfirmViewModel.class);
    }
}
