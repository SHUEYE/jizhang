package com.ledger.jz.setting.cycle;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.databinding.FamilyCardActivityBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapSettingActivity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.cycle.vm.FamilyCardViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FamilyCardActivity extends SelectDialogWrapSettingActivity<FamilyCardViewModel> {
    public FamilyCardActivityBinding mBinding;

    public static Intent create(Context context, long j3) {
        return com.ledger.jz.account.vm.e.a(context, FamilyCardActivity.class, "init", j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(boolean z4) {
        com.ledger.jz.widget.dialog.d.e(this, getString(z4 ? com.ledger.jz.R.string.cycle_family_delete_all : com.ledger.jz.R.string.cycle_family_delete), new com.ledger.jz.account.w(this, z4, 2));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateDate() {
        this.mBinding.tvDate.setText(getString(com.ledger.jz.R.string.cycle_family_date, Integer.valueOf(((FamilyCardViewModel) getViewModel()).getDate())));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateDetail() {
        DetailEntity detailEntity = ((FamilyCardViewModel) getViewModel()).getCycleEntity().detailEntity;
        if (((FamilyCardViewModel) getViewModel()).getAccountEntity() == null) {
            this.mBinding.tvAccount.setText(com.ledger.jz.R.string.new_detail_tip_account_error);
        } else {
            this.mBinding.tvAccount.setText(((FamilyCardViewModel) getViewModel()).getAccountEntity().name);
        }
        if (detailEntity == null) {
            this.mBinding.tvAmount.setText(com.ledger.jz.utils.b.a(0.0d));
        } else {
            this.mBinding.tvAmount.setText(com.ledger.jz.utils.b.b(detailEntity.h(), detailEntity.currency));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTip() {
        CycleEntity cycleEntity = ((FamilyCardViewModel) getViewModel()).getCycleEntity();
        DetailEntity detailEntity = cycleEntity.detailEntity;
        if (detailEntity == null) {
            this.mBinding.tvEditTip.setText("");
        } else if (cycleEntity.type == 0) {
            this.mBinding.tvEditTip.setText(getString(com.ledger.jz.R.string.cycle_family_tip2, com.ledger.jz.utils.b.b(detailEntity.h(), cycleEntity.detailEntity.currency)));
        } else {
            this.mBinding.tvEditTip.setText(getString(com.ledger.jz.R.string.cycle_family_tip, Integer.valueOf(((FamilyCardViewModel) getViewModel()).getDate()), com.ledger.jz.utils.b.b(cycleEntity.detailEntity.h(), cycleEntity.detailEntity.currency)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateType() {
        String[] stringArray = getResources().getStringArray(com.ledger.jz.R.array.cycle_family_type);
        if (((FamilyCardViewModel) getViewModel()).getCycleEntity().type == 0) {
            this.mBinding.tvType.setText(stringArray[1]);
            this.mBinding.tvDate.setVisibility(8);
        } else {
            this.mBinding.tvType.setText(stringArray[0]);
            this.mBinding.tvDate.setVisibility(0);
        }
    }
    public void initContentView() {
        FamilyCardActivityBinding familyCardActivityBindingInflate = FamilyCardActivityBinding.inflate(getLayoutInflater());
        this.mBinding = familyCardActivityBindingInflate;
        setContentView(familyCardActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void initView(FamilyCardViewModel familyCardViewModel) {
        this.mBinding.tvType.setOnClickListener(new n(this, familyCardViewModel, 0));
        this.mBinding.tvDate.setOnClickListener(new n(this, familyCardViewModel, 1));
        this.mBinding.tvAccount.setOnClickListener(new o(this, 0));
        this.mBinding.tvAmount.setOnClickListener(new o(this, 1));
        if (familyCardViewModel.isEditMode()) {
            this.mBinding.btnDelete.setVisibility(0);
            this.mBinding.ckbDeleteAll.setVisibility(0);
            this.mBinding.btnDelete.setOnClickListener(new o(this, 2));
        } else {
            ((FamilyCardViewModel) getViewModel()).setAmount(0.0d);
            this.mBinding.btnSave.setText(com.ledger.jz.R.string.action_create);
            this.mBinding.btnDelete.setVisibility(8);
            this.mBinding.ckbDeleteAll.setVisibility(8);
        }
        this.mBinding.btnSave.setOnClickListener(new o(this, 3));
        updateType();
        updateDate();
        updateDetail();
        updateTip();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public FamilyCardViewModel initViewModel(Bundle bundle) {
        return (FamilyCardViewModel) new ViewModelProvider(this).get(FamilyCardViewModel.class);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.ledger.jz.widget.dialog.d.v(this, com.ledger.jz.R.string.cycle_family, com.ledger.jz.R.string.cycle_family_help, true);
        return true;
    }
}
