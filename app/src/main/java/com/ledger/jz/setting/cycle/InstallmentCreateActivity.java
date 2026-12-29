package com.ledger.jz.setting.cycle;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.databinding.InstallmentCreateActivityBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapSettingActivity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.HelpActivity;
import com.ledger.jz.setting.cycle.vm.CycleDetailModel;
import com.ledger.jz.setting.cycle.vm.InstallmentCreateViewModel;
import com.ledger.jz.setting.cycle.vm.InstallmentDetailViewModel;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public class InstallmentCreateActivity extends SelectDialogWrapSettingActivity<InstallmentCreateViewModel> {
    public static final int REQUEST_DETAIL = 0;
    public static final int REQUEST_PREVIEW = 1;
    public InstallmentCreateActivityBinding mBinding;
    public String[] mHandleFeeType;
    public String[] mRecentType;

    public static Intent create(Context context, long j3, long j4, boolean z4) {
        Intent intentA = com.ledger.jz.account.vm.e.a(context, InstallmentCreateActivity.class, "init", j3);
        intentA.putExtra("init2", j4);
        intentA.putExtra("init4", z4);
        return intentA;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        CycleEntity cycleEntity = ((InstallmentCreateViewModel) getViewModel()).getCycleEntity();
        int i10 = cycleEntity.addCount;
        int i11 = cycleEntity.executeCount;
        if (i10 > i11) {
            cycleEntity.addCount = i11;
        }
        if (cycleEntity.h()) {
            cycleEntity.notIncludeSum = false;
        } else {
            cycleEntity.notIncludeSum = !this.mBinding.switchIncludeAll.c.isChecked();
        }
        cycleEntity.handleFeeInLimit = this.mBinding.switchInclude.c.isChecked();
        ((InstallmentCreateViewModel) getViewModel()).save();
        ((InstallmentCreateViewModel) getViewModel()).deleteInitDetailEntity();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(boolean z4) {
        com.ledger.jz.widget.dialog.d.e(this, getString(z4 ? com.ledger.jz.R.string.cycle_installment_delete_all : com.ledger.jz.R.string.cycle_installment_delete), new com.ledger.jz.account.w(this, z4, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSaveDialog(CycleEntity cycleEntity) {
        com.ledger.jz.widget.dialog.d.k(this, com.ledger.jz.R.array.cycle_installment_save, new com.ledger.jz.setting.auto.accessibility.f(13, this, cycleEntity, false));
    }

    public static void start(Context context, long j3, boolean z4) {
        Intent intentA = com.ledger.jz.account.vm.e.a(context, InstallmentCreateActivity.class, "init3", j3);
        if (z4) {
            intentA.addFlags(268435456);
        }
        context.startActivity(intentA);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startPreview(CycleEntity cycleEntity) {
        startActivityForResult(InstallmentDetailActivity.create(getActivity(), InstallmentDetailViewModel.genInstallmentDetail(cycleEntity), cycleEntity.addCount, cycleEntity.detailEntity.h(), cycleEntity.handleFee, ((InstallmentCreateViewModel) getViewModel()).isEditMode(), cycleEntity.h()), 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCount() {
        CycleEntity cycleEntity = ((InstallmentCreateViewModel) getViewModel()).getCycleEntity();
        this.mBinding.tvCount.setText(getString(com.ledger.jz.R.string.cycle_installment_count_text, Integer.valueOf(cycleEntity.executeCount)));
        int i10 = cycleEntity.addCount;
        int i11 = cycleEntity.executeCount;
        if (i10 > i11) {
            cycleEntity.addCount = i11;
            this.mBinding.tvAddCount.setText(getString(com.ledger.jz.R.string.cycle_installment_count_text, Integer.valueOf(i11)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateDetail() {
        CycleEntity cycleEntity = ((InstallmentCreateViewModel) getViewModel()).getCycleEntity();
        DetailEntity detailEntity = cycleEntity.detailEntity;
        if (cycleEntity.h()) {
            if (((InstallmentCreateViewModel) getViewModel()).getAccountEntity() == null) {
                this.mBinding.tvInstallmentAccount.setText(com.ledger.jz.R.string.new_detail_tip_account_error);
            } else {
                this.mBinding.tvInstallmentAccount.setText(((InstallmentCreateViewModel) getViewModel()).getAccountEntity().name);
            }
            if (detailEntity == null) {
                this.mBinding.tvInstallmentAmount.setText(com.ledger.jz.utils.b.a(0.0d));
                return;
            } else {
                this.mBinding.tvInstallmentAmount.setText(com.ledger.jz.utils.b.a(detailEntity.h()));
                return;
            }
        }
        if (detailEntity == null) {
            this.mBinding.layoutDetail.root.setVisibility(8);
            this.mBinding.tvEmpty.setVisibility(0);
            return;
        }
        this.mBinding.layoutDetail.root.setVisibility(0);
        this.mBinding.tvEmpty.setVisibility(8);
        com.ledger.jz.detail.adapter.b bVar = new com.ledger.jz.detail.adapter.b(this, this.mBinding.layoutDetail, false);
        bVar.c(detailEntity, false, true, false);
        bVar.d(detailEntity, false, false);
        this.mBinding.layoutDetail.tvAmount.setText(com.ledger.jz.utils.b.b(detailEntity.h(), detailEntity.currency));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateHandleFeeType() {
        this.mBinding.tvHandlingFeeType.setText(this.mHandleFeeType[((InstallmentCreateViewModel) getViewModel()).getCycleEntity().handleFeeType]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateRecent() {
        this.mBinding.tvRecentType.setText(this.mRecentType[((InstallmentCreateViewModel) getViewModel()).getCycleEntity().recentType]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTip() {
        char c;
        CycleEntity cycleEntity = ((InstallmentCreateViewModel) getViewModel()).getCycleEntity();
        DetailEntity detailEntity = cycleEntity.detailEntity;
        String string = "";
        if (detailEntity == null) {
            this.mBinding.tvEditTip.setText("");
            return;
        }
        int i10 = cycleEntity.recentType;
        RoundingMode roundingMode = (i10 == 0 || i10 == 1) ? RoundingMode.DOWN : RoundingMode.HALF_UP;
        double dH = detailEntity.h();
        double dDoubleValue = BigDecimal.valueOf(com.ledger.jz.core.util.d.g(dH, cycleEntity.executeCount)).setScale(2, roundingMode).doubleValue();
        int i11 = cycleEntity.executeCount;
        double d = dH - (((double) i11) * dDoubleValue);
        double d7 = cycleEntity.handleFee;
        if (d7 > 0.0d) {
            c = 0;
            if (cycleEntity.handleFeeType == 0) {
                double dDoubleValue2 = BigDecimal.valueOf(com.ledger.jz.core.util.d.g(d7, i11)).setScale(2, roundingMode).doubleValue();
                dDoubleValue += dDoubleValue2;
                d += cycleEntity.handleFee - (((double) cycleEntity.executeCount) * dDoubleValue2);
            } else {
                string = getString(com.ledger.jz.R.string.cycle_installment_handle_fee_tip, com.ledger.jz.utils.b.a(d7));
            }
        } else {
            c = 0;
        }
        if (d == 0) {
            TextView textView = this.mBinding.tvEditTip;
            int i12 = com.ledger.jz.R.string.cycle_installment_amount_tip3;
            Object[] objArr = new Object[1];
            objArr[c] = com.ledger.jz.utils.b.a(dDoubleValue) + string;
            textView.setText(getString(i12, objArr));
            return;
        }
        int i13 = cycleEntity.recentType;
        if (i13 == 0 || i13 == 2) {
            TextView textView2 = this.mBinding.tvEditTip;
            int i14 = com.ledger.jz.R.string.cycle_installment_amount_tip1;
            String strA = com.ledger.jz.utils.b.a(d + dDoubleValue);
            String str = com.ledger.jz.utils.b.a(dDoubleValue) + string;
            Object[] objArr2 = new Object[2];
            objArr2[c] = strA;
            objArr2[1] = str;
            textView2.setText(getString(i14, objArr2));
            return;
        }
        TextView textView3 = this.mBinding.tvEditTip;
        int i15 = com.ledger.jz.R.string.cycle_installment_amount_tip2;
        String strA2 = com.ledger.jz.utils.b.a(d + dDoubleValue);
        String str2 = com.ledger.jz.utils.b.a(dDoubleValue) + string;
        Object[] objArr3 = new Object[2];
        objArr3[c] = strA2;
        objArr3[1] = str2;
        textView3.setText(getString(i15, objArr3));
    }
    public void initContentView() {
        InstallmentCreateActivityBinding installmentCreateActivityBindingInflate = InstallmentCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = installmentCreateActivityBindingInflate;
        setContentView(installmentCreateActivityBindingInflate.getRoot());
        this.mHandleFeeType = getResources().getStringArray(com.ledger.jz.R.array.cycle_installment_handle_fee);
        this.mRecentType = getResources().getStringArray(com.ledger.jz.R.array.cycle_installment_recent);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(InstallmentCreateViewModel installmentCreateViewModel) {
        int i10 = 2;
        int i11 = 1;
        CycleEntity cycleEntity = installmentCreateViewModel.getCycleEntity();
        int i12 = 0;
        if (cycleEntity.h()) {
            setActionBarTitle(com.ledger.jz.R.string.cycle_menu_installment2);
            this.mBinding.tvTitle2.setVisibility(8);
            this.mBinding.layoutAccount.setVisibility(0);
            this.mBinding.layoutDetail.getRoot().setVisibility(8);
            this.mBinding.tvEmpty.setVisibility(8);
            this.mBinding.tvInstallmentAccount.setOnClickListener(new t(this, i12));
            this.mBinding.tvInstallmentAmount.setOnClickListener(new t(this, i11));
            this.mBinding.tvAddCount.setVisibility(8);
            this.mBinding.switchIncludeAll.setVisibility(8);
        } else {
            this.mBinding.tvTitle2.setVisibility(0);
            this.mBinding.layoutAccount.setVisibility(8);
            this.mBinding.layoutDetail.getRoot().setVisibility(0);
            this.mBinding.tvEmpty.setVisibility(0);
            this.mBinding.tvEmpty.setText(com.ledger.jz.R.string.cycle_detail_empty_installment);
            com.ledger.jz.core.util.j.j(this.mBinding.layoutDetail.root);
            this.mBinding.layoutDetail.tvAccount.setMaxWidth((int) (f1.b.m() / 2.0f));
            this.mBinding.layoutTop.setOnClickListener(new c4.a(15, this, installmentCreateViewModel));
            this.mBinding.tvAddCount.setVisibility(0);
            this.mBinding.tvAddCount.setText(getString(com.ledger.jz.R.string.cycle_installment_count_text, Integer.valueOf(cycleEntity.addCount)));
            this.mBinding.switchIncludeAll.setVisibility(0);
            this.mBinding.switchIncludeAll.setChecked(!cycleEntity.notIncludeSum);
        }
        this.mBinding.switchInclude.setChecked(cycleEntity.handleFeeInLimit);
        this.mBinding.switchInclude.setVisibility(cycleEntity.notIncludeSum ? 8 : 0);
        this.mBinding.tvHandlingFee.setText(com.ledger.jz.utils.b.a(cycleEntity.handleFee));
        this.mBinding.tvStartTime.setText(o1.h.v(cycleEntity.startTime));
        if (installmentCreateViewModel.isEditMode()) {
            this.mBinding.btnDelete.setVisibility(0);
            this.mBinding.ckbDeleteAll.setVisibility(0);
            this.mBinding.btnDelete.setOnClickListener(new t(this, i10));
            this.mBinding.btnSave.setText(com.ledger.jz.R.string.cycle_installment_preview2);
        }
        this.mBinding.switchIncludeAll.setOnCheckedChangeListener(new com.ledger.jz.detail.selector.h(7, this));
        this.mBinding.tvStartTime.setText(o1.h.v(cycleEntity.startTime));
        this.mBinding.tvStartTime.setOnClickListener(new r(this, cycleEntity, i10));
        this.mBinding.tvCount.setOnClickListener(new r(this, cycleEntity, 3));
        this.mBinding.tvAddCount.setOnClickListener(new r(this, cycleEntity, 4));
        this.mBinding.tvHandlingFee.setOnClickListener(new r(this, cycleEntity, 5));
        this.mBinding.tvHandlingFeeType.setOnClickListener(new r(this, cycleEntity, i12));
        this.mBinding.tvRecentType.setOnClickListener(new r(this, cycleEntity, i11));
        this.mBinding.btnSave.setOnClickListener(new com.ledger.jz.detail.widget.i(this, cycleEntity, installmentCreateViewModel, i11));
        updateDetail();
        updateCount();
        updateHandleFeeType();
        updateRecent();
        updateTip();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public InstallmentCreateViewModel initViewModel(Bundle bundle) {
        return (InstallmentCreateViewModel) new ViewModelProvider(this).get(InstallmentCreateViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0 && i11 == -1 && intent != null) {
            CycleDetailModel cycleDetailModel = (CycleDetailModel) intent.getParcelableExtra("result");
            if (cycleDetailModel != null) {
                ((InstallmentCreateViewModel) getViewModel()).getCycleEntity().k(cycleDetailModel);
                updateDetail();
                updateTip();
                return;
            }
            return;
        }
        if (i10 == 1 && i11 == -1 && intent != null) {
            ((InstallmentCreateViewModel) getViewModel()).getCycleEntity().customList = (CycleEntity.CustomData) intent.getParcelableExtra("result");
            save();
        }
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(this, "file:///android_asset/support/common/5.html");
        return true;
    }
}
