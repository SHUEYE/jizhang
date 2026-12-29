package com.cxincx.jz.setting;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingCreateActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCreateSettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingCreateActivityBinding mBinding;
    public boolean mChange = false;
    public boolean mFromDetailCreateActivity;

    /* JADX INFO: Access modifiers changed from: private */
    public void requestLocation() {
        XXBaseActivity<?> activity = getActivity();
        com.cxincx.jz.main.home.f fVar = new com.cxincx.jz.main.home.f(3, this);
        if (XXPermissions.isGranted(activity, Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION)) {
            fVar.i(Boolean.TRUE);
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(activity);
        materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.permission_tip_title);
        materialAlertDialogBuilderA.setMessage(com.cxincx.jz.R.string.setting_location_permission_tip);
        materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.tip_confirm, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(25, activity, fVar));
        materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.s(28, fVar));
        materialAlertDialogBuilderA.setOnCancelListener((DialogInterface.OnCancelListener) new m3.c(0, fVar));
        materialAlertDialogBuilderA.show();
    }
    public void initContentView() {
        SettingCreateActivityBinding settingCreateActivityBindingInflate = SettingCreateActivityBinding.inflate(LayoutInflater.from(this));
        this.mBinding = settingCreateActivityBindingInflate;
        setContentView(settingCreateActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutLocation.getTipView().setOnClickListener(new e0(this, 2));
        this.mBinding.layoutLocation.setChecked(com.cxincx.jz.core.state.d.b("location", false));
        this.mBinding.layoutLocation.setOnCheckedChangeListener(new c0(this, 2));
        this.mBinding.layoutDetailAction.setOnClickListener(new e0(this, 3));
        String[] strArr = {getString(com.cxincx.jz.R.string.speeding), getString(com.cxincx.jz.R.string.income), getString(com.cxincx.jz.R.string.transfer), getString(com.cxincx.jz.R.string.borrow)};
        this.mBinding.layoutDefaultTab.setText(strArr[com.cxincx.jz.core.state.d.W]);
        this.mBinding.layoutDefaultTab.setOnClickListener(new d0(this, strArr, 1));
        this.mBinding.layoutImageQuality.setText(getResources().getStringArray(com.cxincx.jz.R.array.image_quality)[!com.cxincx.jz.core.state.d.f9442a0 ? 1 : 0]);
        this.mBinding.layoutImageQuality.setOnClickListener(new e0(this, 4));
        this.mBinding.layoutImageDelete.getSwitch().setChecked(AppConfigEntity.a("image_auto_delete", false));
        this.mBinding.layoutImageDelete.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(11));
        this.mBinding.layoutTypeCount.setText(String.valueOf(com.cxincx.jz.core.state.d.f9441a));
        this.mBinding.layoutTypeCount.setOnClickListener(new d0(this, new String[]{"8", "12", "16"}, 2));
        this.mBinding.layoutChangeAccount.setChecked(AppConfigEntity.a("change_account_by_type", true));
        this.mBinding.layoutChangeAccount.setOnCheckedChangeListener(new c0(this, 3));
        this.mBinding.layoutChangeMember.setChecked(AppConfigEntity.a("change_member_by_type", true));
        this.mBinding.layoutChangeMember.setOnCheckedChangeListener(new c0(this, 4));
        this.mBinding.switchShowCalculate.setChecked(com.cxincx.jz.core.state.d.C);
        this.mBinding.switchShowCalculate.setOnCheckedChangeListener(new c0(this, 0));
        this.mBinding.switchHaptic.setChecked(com.cxincx.jz.core.state.d.f9449f);
        this.mBinding.switchHaptic.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(8));
        this.mBinding.switchKeyboardDesc.setChecked(com.cxincx.jz.core.state.d.B);
        this.mBinding.switchKeyboardDesc.setOnCheckedChangeListener(new c0(this, 1));
        String[] stringArray = getResources().getStringArray(com.cxincx.jz.R.array.setting_keyboard_large);
        this.mBinding.tvKeyboardSize.setText(com.cxincx.jz.core.state.d.D ? stringArray[1] : stringArray[0]);
        this.mBinding.tvKeyboardSize.setOnClickListener(new d0(this, stringArray, 0));
        this.mBinding.layoutCopy.getSwitch().setChecked(AppConfigEntity.a("copy_save_time", false));
        this.mBinding.layoutCopy.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(9));
        this.mBinding.layoutTag.getSwitch().setChecked(AppConfigEntity.a("tag_multi", false));
        this.mBinding.layoutTag.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(10));
        this.mBinding.tvRemark.setOnClickListener(new e0(this, 0));
        this.mBinding.layoutRestart.setOnClickListener(new e0(this, 1));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mFromDetailCreateActivity = getIntent().getBooleanExtra("init", false);
        return null;
    }
    public boolean onBackPressedCompat() {
        if (this.mFromDetailCreateActivity && this.mChange) {
            Toaster.showLong((CharSequence) "设置已更改，请退出界面重新进入");
        }
        return super.onBackPressedCompat();
    }
}
