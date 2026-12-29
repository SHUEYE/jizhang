package com.ledger.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.databinding.DetailRefundActivityBinding;
import com.ledger.jz.detail.search.vm.RefundParams;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.detail.vm.DetailRefundViewModel;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.AppConfigEntity_;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.service.AutoService;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRefundActivity extends SelectDialogWrapActivity<DetailRefundViewModel> {
    public DetailRefundActivityBinding mBinding;

    public static Intent create(Context context, int i10, DetailRefundModel detailRefundModel, boolean z4, boolean z7, long j3, RefundParams refundParams) {
        Intent intent = new Intent(context, (Class<?>) DetailRefundActivity.class);
        intent.putExtra("init", detailRefundModel);
        intent.putExtra("init2", z4);
        intent.putExtra("init3", i10);
        intent.putExtra("init4", z7);
        intent.putExtra("init5", j3);
        intent.putExtra(AutoWidget.INIT_AUTO_DATA, refundParams);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(DetailRefundViewModel detailRefundViewModel, double d, double d7) {
        DetailRefundModel detailRefundModel = new DetailRefundModel();
        detailRefundModel.f1569f = detailRefundViewModel.getCurrency();
        detailRefundModel.f1567b = d;
        detailRefundModel.f1571i = detailRefundViewModel.getAccountAmount();
        detailRefundModel.f1570h = d7;
        detailRefundModel.d = detailRefundViewModel.getAccountEntity().id;
        detailRefundModel.f1568e = this.mBinding.tvRemark.getText().toString().trim();
        detailRefundModel.c = detailRefundViewModel.getDate().getTime();
        if (detailRefundViewModel.getAccountEntity().currency == detailRefundModel.f1569f || !com.ledger.jz.setting.currency.c.i(detailRefundViewModel.getAccountEntity().currency)) {
            detailRefundModel.f1572j = com.ledger.jz.setting.currency.c.a(d, detailRefundModel.f1569f);
        } else {
            detailRefundModel.f1572j = detailRefundModel.f1571i;
        }
        if (!detailRefundViewModel.isSaveDb() || detailRefundViewModel.isEditMode()) {
            Intent intent = new Intent();
            if (detailRefundViewModel.isEditMode()) {
                intent.putExtra("result", detailRefundModel);
            } else {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(detailRefundModel);
                intent.putExtra("result", arrayList);
            }
            setResult(-1, intent);
        } else {
            detailRefundViewModel.save(detailRefundModel);
        }
        if (!detailRefundViewModel.isEditMode()) {
            String str = detailRefundViewModel.isIncomeType() ? "refund_account_income" : "refund_account_speeding";
            if (this.mBinding.ckbRemember.isChecked()) {
                AppConfigEntity.d(Long.valueOf(detailRefundModel.d), str);
            } else {
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AppConfigEntity.class).l();
                queryBuilderL.equal(AppConfigEntity_.key, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
                Query queryD = queryBuilderL.build();
                queryD.remove();
                queryD.close();
            }
        }
        if (detailRefundViewModel.getRefundParams() != null) {
            Toaster.show(com.ledger.jz.R.string.save_success);
            AutoService.p();
        }
        performBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog() {
        com.ledger.jz.widget.dialog.d.g(this, com.ledger.jz.R.string.action_delete, com.ledger.jz.R.string.detail_refund_delete, com.ledger.jz.R.string.action_confirm, new f0(11, this));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCurrency() {
        DetailRefundViewModel detailRefundViewModel = (DetailRefundViewModel) getViewModel();
        if (com.ledger.jz.setting.currency.c.i(detailRefundViewModel.getCurrency()) && detailRefundViewModel.getCurrency() == detailRefundViewModel.getAccountCurrency()) {
            this.mBinding.tvAmountTitle.setText(getString(com.ledger.jz.R.string.detail_refund_title));
        } else {
            this.mBinding.tvAmountTitle.setText(getString(com.ledger.jz.R.string.detail_refund_title_currency, com.ledger.jz.setting.currency.c.d(detailRefundViewModel.getCurrency()).code));
        }
        if (detailRefundViewModel.getCurrency() == detailRefundViewModel.getAccountCurrency()) {
            this.mBinding.tvAccountAmount.setVisibility(8);
            return;
        }
        this.mBinding.tvAccountAmount.setVisibility(0);
        this.mBinding.tvAccountAmount.setTitle(getString(com.ledger.jz.R.string.currency_detail_amount1, com.ledger.jz.setting.currency.c.d(detailRefundViewModel.getAccountCurrency()).code));
        this.mBinding.tvAccountAmount.setText(com.ledger.jz.utils.b.a(detailRefundViewModel.getAccountAmount()));
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        DetailRefundActivityBinding detailRefundActivityBindingInflate = DetailRefundActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailRefundActivityBindingInflate;
        setContentView(detailRefundActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(DetailRefundViewModel detailRefundViewModel) {
        this.mAppBarLayout.setBackgroundColor(com.ledger.jz.core.util.c.h(this));
        if (detailRefundViewModel.isIncomeType()) {
            this.mBinding.tvAccount.setTitle(com.ledger.jz.R.string.batch_account);
            this.mBinding.ckbRemember.setText(com.ledger.jz.R.string.detail_refund_account_ckb_income);
            this.mBinding.tipView.setTips(getString(com.ledger.jz.R.string.detail_refund_account_ckb_tip_income));
        }
        this.mBinding.tvAmount.setText(com.ledger.jz.utils.b.a(detailRefundViewModel.getAmount()));
        this.mBinding.tvDate.setText(o1.h.v(detailRefundViewModel.getDate().getTime()));
        this.mBinding.tvTime.setText(o1.h.n(detailRefundViewModel.getDate().getTime()));
        this.mBinding.tvRemark.setText(detailRefundViewModel.getRemark());
        if (detailRefundViewModel.isEditMode()) {
            this.mBinding.ckbLayout.setVisibility(8);
        } else {
            this.mBinding.ckbLayout.setVisibility(0);
            this.mBinding.ckbRemember.setChecked(detailRefundViewModel.isRememberAccount());
        }
        if (detailRefundViewModel.getAccountEntity() != null) {
            this.mBinding.tvAccount.setText(detailRefundViewModel.getAccountEntity().name);
        } else {
            this.mBinding.tvAccount.setText(com.ledger.jz.R.string.detail_refund_none);
        }
        this.mBinding.tvAccountAmount.setOnClickListener(new t0(this, detailRefundViewModel, 0));
        updateCurrency();
        this.mBinding.tvAmount.setOnClickListener(new u0(0));
        this.mBinding.tvAccount.setOnClickListener(new g(2, this));
        this.mBinding.tvDate.setOnClickListener(new t0(this, detailRefundViewModel, 1));
        this.mBinding.tvTime.setOnClickListener(new t0(this, detailRefundViewModel, 2));
        this.mBinding.tvRemark.setOnClickListener(new t0(this, detailRefundViewModel, 3));
        if (detailRefundViewModel.isEditMode()) {
            this.mBinding.keyboard.setType(3);
        } else {
            this.mBinding.keyboard.setType(2);
        }
        DetailRefundActivityBinding detailRefundActivityBinding = this.mBinding;
        detailRefundActivityBinding.keyboard.setInitValue(detailRefundActivityBinding.tvAmount.getText().toString());
        this.mBinding.keyboard.setKbOnTextChangeListener(new x0(this, detailRefundViewModel));
        this.mBinding.keyboard.setKbOnConfirmListener(new x0(this, detailRefundViewModel));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public DetailRefundViewModel initViewModel(Bundle bundle) {
        return (DetailRefundViewModel) new ViewModelProvider(this).get(DetailRefundViewModel.class);
    }
    public boolean onBackPressedCompat() {
        kotlin.collections.z.h(this);
        return false;
    }
}
