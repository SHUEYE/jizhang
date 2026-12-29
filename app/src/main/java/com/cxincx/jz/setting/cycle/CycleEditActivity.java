package com.cxincx.jz.setting.cycle;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.CycleCreateActivityBinding;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.cycle.vm.CycleDetailModel;
import com.cxincx.jz.setting.cycle.vm.CycleEditViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public class CycleEditActivity extends XxSettingActivity<CycleEditViewModel> {
    public static final int REQUEST_DETAIL = 0;
    public CycleCreateActivityBinding mBinding;
    public String[] mEndModeItems;
    public String[] mTypeItems;

    public static Intent create(Context context, long j3) {
        return com.cxincx.jz.account.vm.e.a(context, CycleEditActivity.class, "init", j3);
    }

    public static Intent create(Context context, DetailEntity detailEntity) {
        Intent intent = new Intent(context, (Class<?>) CycleEditActivity.class);
        intent.putExtra("init2", detailEntity.id);
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        CycleEntity cycleEntity = ((CycleEditViewModel) getViewModel()).getCycleEntity();
        if (cycleEntity.data == null) {
            Toaster.show(com.cxincx.jz.R.string.cycle_tip_no_detail);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = cycleEntity.startTime;
        if (jCurrentTimeMillis - j3 > 946080000000L) {
            Toaster.show(com.cxincx.jz.R.string.cycle_tip_start);
            return;
        }
        int i10 = cycleEntity.endMode;
        if (i10 == 1 && j3 > cycleEntity.endTime) {
            Toaster.show(com.cxincx.jz.R.string.cycle_tip_end);
        } else if (i10 == 2 && cycleEntity.executeCount <= 0) {
            Toaster.show(com.cxincx.jz.R.string.cycle_end_count_edit_tip);
        } else {
            ((CycleEditViewModel) getViewModel()).save();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(boolean z4) {
        com.cxincx.jz.widget.dialog.d.e(this, getString(z4 ? com.cxincx.jz.R.string.cycle_delete_all : com.cxincx.jz.R.string.cycle_delete), new com.cxincx.jz.account.w(this, z4, 1));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCycleType() {
        CycleEntity cycleEntity = ((CycleEditViewModel) getViewModel()).getCycleEntity();
        this.mBinding.tvType.setText(this.mTypeItems[cycleEntity.d()]);
        if (cycleEntity.type != 5) {
            this.mBinding.tvCustom.setVisibility(8);
            return;
        }
        this.mBinding.tvCustom.setVisibility(0);
        this.mBinding.tvCustom.setText(getString(com.cxincx.jz.R.string.cycle_end_custom, Integer.valueOf(cycleEntity.num)));
        this.mBinding.tvCustom.setOnClickListener(new l(this, cycleEntity, 3));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateDetail() {
        CycleEntity cycleEntity = ((CycleEditViewModel) getViewModel()).getCycleEntity();
        DetailEntity detailEntity = cycleEntity == null ? null : cycleEntity.detailEntity;
        if (detailEntity == null) {
            this.mBinding.layoutDetail.root.setVisibility(8);
            this.mBinding.tvEmpty.setVisibility(0);
            return;
        }
        this.mBinding.layoutDetail.root.setVisibility(0);
        this.mBinding.tvEmpty.setVisibility(8);
        com.cxincx.jz.detail.adapter.b bVar = new com.cxincx.jz.detail.adapter.b(this, this.mBinding.layoutDetail, false);
        bVar.c(detailEntity, false, true, false);
        bVar.d(detailEntity, false, false);
        this.mBinding.layoutDetail.tvAmount.setText(com.cxincx.jz.utils.b.b(detailEntity.h(), detailEntity.currency));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateEndMode() {
        CycleEntity cycleEntity = ((CycleEditViewModel) getViewModel()).getCycleEntity();
        this.mBinding.tvEndMode.setText(this.mEndModeItems[cycleEntity.endMode]);
        if (cycleEntity.endMode == 0) {
            this.mBinding.tvEndTime.setVisibility(8);
            return;
        }
        this.mBinding.tvEndTime.setVisibility(0);
        if (cycleEntity.endMode == 2) {
            this.mBinding.tvEndTime.setTitle(com.cxincx.jz.R.string.cycle_end_count_edit_title);
            this.mBinding.tvEndTime.setText(getString(com.cxincx.jz.R.string.cycle_end_count, Integer.valueOf(cycleEntity.executeCount)));
        } else {
            this.mBinding.tvEndTime.setTitle(com.cxincx.jz.R.string.cycle_end_time);
            this.mBinding.tvEndTime.setText(o1.h.v(cycleEntity.endTime));
        }
        this.mBinding.tvEndTime.setOnClickListener(new l(this, cycleEntity, 4));
    }
    public void initContentView() {
        CycleCreateActivityBinding cycleCreateActivityBindingInflate = CycleCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = cycleCreateActivityBindingInflate;
        setContentView(cycleCreateActivityBindingInflate.getRoot());
        this.mTypeItems = getResources().getStringArray(com.cxincx.jz.R.array.cycle_type);
        this.mEndModeItems = getResources().getStringArray(com.cxincx.jz.R.array.cycle_end_mode);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(CycleEditViewModel cycleEditViewModel) {
        CycleEntity cycleEntity = cycleEditViewModel.getCycleEntity();
        com.cxincx.jz.core.util.j.j(this.mBinding.layoutDetail.root);
        this.mBinding.layoutDetail.tvAccount.setMaxWidth((int) (f1.b.m() / 2.0f));
        this.mBinding.layoutTop.setOnClickListener(new c4.a(14, this, cycleEditViewModel));
        if (cycleEditViewModel.isEditMode()) {
            this.mBinding.btnDelete.setVisibility(0);
            this.mBinding.ckbDeleteAll.setVisibility(0);
            this.mBinding.btnDelete.setOnClickListener(new k(this, 0));
            this.mBinding.tvEditTip.setVisibility(0);
        } else {
            this.mBinding.btnSave.setText(com.cxincx.jz.R.string.action_create);
            this.mBinding.tvEditTip.setVisibility(8);
            this.mBinding.btnDelete.setVisibility(8);
            this.mBinding.ckbDeleteAll.setVisibility(8);
        }
        this.mBinding.tvStartTime.setText(o1.h.v(cycleEntity.startTime));
        this.mBinding.tvStartTime.setOnClickListener(new l(this, cycleEntity, 0));
        updateCycleType();
        this.mBinding.tvType.setOnClickListener(new l(this, cycleEntity, 1));
        updateDetail();
        updateEndMode();
        this.mBinding.tvEndMode.setOnClickListener(new l(this, cycleEntity, 2));
        this.mBinding.btnSave.setOnClickListener(new k(this, 1));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public CycleEditViewModel initViewModel(Bundle bundle) {
        return (CycleEditViewModel) new ViewModelProvider(this).get(CycleEditViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        CycleDetailModel cycleDetailModel;
        super.onActivityResult(i10, i11, intent);
        if (i10 != 0 || i11 != -1 || intent == null || (cycleDetailModel = (CycleDetailModel) intent.getParcelableExtra("result")) == null) {
            return;
        }
        ((CycleEditViewModel) getViewModel()).getCycleEntity().k(cycleDetailModel);
        updateDetail();
    }
}
