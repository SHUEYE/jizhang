package com.ledger.jz.setting.export;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.databinding.SettingExportFragmentBinding;
import com.ledger.jz.databinding.SettingExportFragmentSettingBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapFragment;
import com.ledger.jz.setting.export.vm.ExportConfig;
import com.ledger.jz.setting.export.vm.ExportViewModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public class ExportFragment extends SelectDialogWrapFragment<ExportViewModel> {
    public SettingExportFragmentBinding mBinding;

    public class SettingDialog extends BaseBottomSheetDialog<BaseViewModel> {
        public ExportFragment _outer() { return ExportFragment.this; }
        public SettingExportFragmentSettingBinding mBinding;

        public SettingDialog(Context context, Bundle bundle) {
            super(context, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateElement() {
            this.mBinding.tvElement.setText(ExportConfig.isSelectAll() ? "全部" : "部分");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void updateImageTips() {
            if (((ExportViewModel) ExportFragment.this.getViewModel()).getExportImage() == 0) {
                this.mBinding.tvExportImgTip.setVisibility(8);
                return;
            }
            this.mBinding.tvExportImgTip.setVisibility(0);
            if (((ExportViewModel) ExportFragment.this.getViewModel()).getExportImage() == 1) {
                this.mBinding.tvExportImgTip.setText(com.ledger.jz.R.string.setting_export_image_tip);
                this.mBinding.tvExportImgTip.setTextColor(com.ledger.jz.core.util.c.b(getContext()));
            } else {
                this.mBinding.tvExportImgTip.setText(com.ledger.jz.R.string.setting_export_image_tip2);
                this.mBinding.tvExportImgTip.setTextColor(com.ledger.jz.core.util.c.j(getContext()));
            }
        }
        public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
            SettingExportFragmentSettingBinding settingExportFragmentSettingBindingInflate = SettingExportFragmentSettingBinding.inflate(layoutInflater);
            this.mBinding = settingExportFragmentSettingBindingInflate;
            return settingExportFragmentSettingBindingInflate.getRoot();
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void initView(View view, BaseViewModel baseViewModel) {
            String[] stringArray = ExportFragment.this.getResources().getStringArray(com.ledger.jz.R.array.export_image);
            this.mBinding.tvExportImg.setText(stringArray[((ExportViewModel) ExportFragment.this.getViewModel()).getExportImage()]);
            this.mBinding.tvExportImg.setOnClickListener(new e(this, stringArray));
            updateImageTips();
            this.mBinding.tvElement.setOnClickListener(new g(this));
            updateElement();
        }
        public BaseViewModel initViewModel() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickExport() {
        if (XXPermissions.isGranted(getActivity(), Permission.MANAGE_EXTERNAL_STORAGE)) {
            runExportData();
        } else {
            com.ledger.jz.widget.dialog.d.g(getActivity(), com.ledger.jz.R.string.permission_tip_title, com.ledger.jz.R.string.setting_export_permission_tip, com.ledger.jz.R.string.tip_confirm, new com.ledger.jz.setting.auto.s(15, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPermission() {
        XXPermissions.with(this).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new com.ledger.jz.main.home.f(29, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runExportData() {
        if (getXxActivity() == null) {
            return;
        }
        getXxActivity().showLoadingDialog(com.ledger.jz.R.string.setting_exporting);
        new com.ledger.jz.book.d(5, this).f(new Void[0]);
    }

    public static void showExportSuccessDialog(XXBaseActivity<?> xXBaseActivity, String str) {
        com.ledger.jz.widget.dialog.d.f(xXBaseActivity, xXBaseActivity.getString(com.ledger.jz.R.string.setting_export_success_title), xXBaseActivity.getString(com.ledger.jz.R.string.setting_export_success, str), xXBaseActivity.getString(com.ledger.jz.R.string.setting_export_success_btn), new a(xXBaseActivity, str, 0));
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        SettingExportFragmentBinding settingExportFragmentBindingInflate = SettingExportFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = settingExportFragmentBindingInflate;
        return settingExportFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, ExportViewModel exportViewModel) {
        u2.b.b(0, this.mBinding.scrollView);
        this.mBinding.tvSetting.setOnClickListener(new b(this));
        this.mBinding.rgDate.addOnButtonCheckedListener(new com.ledger.jz.detail.widget.h(this, exportViewModel));
        this.mBinding.rgDate.check(com.ledger.jz.R.id.all);
        this.mBinding.tvStartDate.setOnClickListener(new c(this, exportViewModel, 0));
        this.mBinding.tvEndDate.setOnClickListener(new c(this, exportViewModel, 1));
        this.mBinding.btnExport.setOnClickListener(new com.ledger.jz.book.a(24, this));
        if (com.ledger.jz.core.state.d.I) {
            this.mBinding.tvBook.setVisibility(8);
        } else {
            this.mBinding.tvBook.setText(com.ledger.jz.R.string.chart_all_book);
            this.mBinding.tvBook.setOnClickListener(new c(this, exportViewModel, 2));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public ExportViewModel initViewModel() {
        return (ExportViewModel) new ViewModelProvider(this).get(ExportViewModel.class);
    }
}
