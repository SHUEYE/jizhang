package com.ledger.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.account.vm.CreditManageFeeViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.CreditManageFeeActivityBinding;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class CreditManageFeeActivity extends XxSettingActivity<CreditManageFeeViewModel> {
    public CreditManageFeeActivityBinding mBinding;

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) CreditManageFeeActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updatePreview() {
        String string;
        Date dateA = ((CreditManageFeeViewModel) getViewModel()).getEntity().a();
        ((CreditManageFeeViewModel) getViewModel()).getEntity().getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateA);
        calendar.add(1, 1);
        calendar.add(5, -1);
        Date dateN = com.ledger.jz.setting.cycle.m.n(calendar.getTime());
        String str = "";
        if (((CreditManageFeeViewModel) getViewModel()).getEntity().startTime != null && System.currentTimeMillis() < ((CreditManageFeeViewModel) getViewModel()).getEntity().startTime.getTime()) {
            str = "" + getString(com.ledger.jz.R.string.credit_fee_preview_no_start, o1.h.v(dateA.getTime())) + "\n\n";
        }
        if (((CreditManageFeeViewModel) getViewModel()).getEntity().type == 2) {
            StringBuilder sbV = androidx.appcompat.app.f.v(str);
            sbV.append(getString(com.ledger.jz.R.string.credit_fee_preview_month, o1.h.v(dateA.getTime()), o1.h.v(dateN.getTime()), Integer.valueOf((int) ((CreditManageFeeViewModel) getViewModel()).getEntity().value)));
            string = sbV.toString();
        } else {
            StringBuilder sbV2 = androidx.appcompat.app.f.v(str);
            sbV2.append(getString(com.ledger.jz.R.string.credit_fee_preview, o1.h.v(dateA.getTime()), o1.h.v(dateN.getTime()), BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.credit_fee_type)[((CreditManageFeeViewModel) getViewModel()).getEntity().type], ((CreditManageFeeViewModel) getViewModel()).getValue()));
            string = sbV2.toString();
        }
        this.mBinding.tvPreview.setText(string);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateType() {
        this.mBinding.tvType.setText(BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.credit_fee_type)[((CreditManageFeeViewModel) getViewModel()).getEntity().type]);
        if (((CreditManageFeeViewModel) getViewModel()).getEntity().type == 0) {
            this.mBinding.tvValue.setTitle(com.ledger.jz.R.string.credit_fee_sum_count);
        } else if (((CreditManageFeeViewModel) getViewModel()).getEntity().type == 1) {
            this.mBinding.tvValue.setTitle(com.ledger.jz.R.string.credit_fee_sum_amount);
        } else {
            this.mBinding.tvValue.setTitle(com.ledger.jz.R.string.credit_fee_sum_month);
        }
        this.mBinding.tvValue.setText(((CreditManageFeeViewModel) getViewModel()).getValue());
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(CreditManageFeeViewModel creditManageFeeViewModel) {
        return creditManageFeeViewModel.getEntity() != null;
    }
    public void initContentView() {
        CreditManageFeeActivityBinding creditManageFeeActivityBindingInflate = CreditManageFeeActivityBinding.inflate(getLayoutInflater());
        this.mBinding = creditManageFeeActivityBindingInflate;
        setContentView(creditManageFeeActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(CreditManageFeeViewModel creditManageFeeViewModel) {
        this.mBinding.tvStartDate.setText(o1.h.v(creditManageFeeViewModel.getEntity().startTime.getTime()));
        this.mBinding.tvStartDate.setOnClickListener(new u0(this, creditManageFeeViewModel, 0));
        this.mBinding.tvType.setOnClickListener(new u0(this, creditManageFeeViewModel, 1));
        updateType();
        this.mBinding.tvValue.setOnClickListener(new u0(this, creditManageFeeViewModel, 2));
        int i10 = 3;
        this.mBinding.ckbOpen.setOnCheckedChangeListener(new c(this, i10));
        this.mBinding.ckbOpen.setChecked(creditManageFeeViewModel.isEditMode());
        this.mBinding.btnSave.setOnClickListener(new u0(this, creditManageFeeViewModel, i10));
        updatePreview();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public CreditManageFeeViewModel initViewModel(Bundle bundle) {
        return (CreditManageFeeViewModel) new ViewModelProvider(this).get(CreditManageFeeViewModel.class);
    }
}
