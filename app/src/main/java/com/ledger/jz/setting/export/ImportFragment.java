package com.ledger.jz.setting.export;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.databinding.SettingImportFragmentBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapFragment;
import com.ledger.jz.setting.export.vm.ImportViewModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.io.File;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class ImportFragment extends SelectDialogWrapFragment<ImportViewModel> {
    public static final int REQUEST_FILE = 0;
    public SettingImportFragmentBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void doImport(int i10) {
        selectFile(i10 == com.ledger.jz.R.id.tv_alipay ? 2 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCustomFile() {
        new c5.a(5, this, ImportViewModel.getTemplateDir() + File.separator + "模板_" + System.currentTimeMillis() + ".csv").f(new Void[0]);
    }

    public String getImportPath() {
        if (getActivity() != null) {
            return ((ExportImportHomeActivity) getActivity()).getImportPath();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPermission(boolean z4) {
        XXPermissions xXPermissionsPermission = XXPermissions.with(this).permission(Permission.MANAGE_EXTERNAL_STORAGE);
        xXPermissionsPermission.request(new com.hjq.permissions.OnPermissionCallback() {
            @Override
            public void onGranted(java.util.List<String> permissions, boolean allGranted) {
                if (allGranted) {
                    if (z4) {
                        showFileManage();
                    } else {
                        getCustomFile();
                    }
                }
            }

            @Override
            public void onDenied(java.util.List<String> permissions, boolean doNotAskAgain) {
                if (doNotAskAgain && getActivity() != null) {
                    XXPermissions.startPermissionActivity(getActivity(), permissions);
                }
            }
        });
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void selectFile(int i10) {
        ((ImportViewModel) getViewModel()).setType(i10);
        if (getImportPath() != null) {
            runImportData(getXxActivity(), getImportPath());
        } else if (XXPermissions.isGranted(getActivity(), Permission.MANAGE_EXTERNAL_STORAGE)) {
            showFileManage();
        } else {
            com.ledger.jz.widget.dialog.d.g(getActivity(), com.ledger.jz.R.string.permission_tip_title, com.ledger.jz.R.string.setting_import_bill_permission_tip, com.ledger.jz.R.string.tip_confirm, new com.ledger.jz.setting.auto.s(18, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFileManage() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("*/*");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        startActivityForResult(intent, 0);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        SettingImportFragmentBinding settingImportFragmentBindingInflate = SettingImportFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = settingImportFragmentBindingInflate;
        return settingImportFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, ImportViewModel importViewModel) {
        u2.b.b(0, this.mBinding.scrollView);
        this.mBinding.layoutManage.setOnClickListener(new o(this, 0));
        if (com.ledger.jz.core.state.d.I) {
            this.mBinding.tvBook.setVisibility(8);
        } else {
            this.mBinding.tvBook.setText(importViewModel.getAccountBookEntity().name);
            this.mBinding.tvBook.setOnClickListener(new c4.a(17, this, importViewModel));
        }
        this.mBinding.btnImport.setOnClickListener(new o(this, 1));
        int i10 = 2;
        this.mBinding.radio.setOnCheckedChangeListener(new com.ledger.jz.setting.u(i10, this));
        this.mBinding.tvGetExcel.setOnClickListener(new o(this, i10));
        onImportUriUpdateEvent(null);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public ImportViewModel initViewModel() {
        return (ImportViewModel) new ViewModelProvider(this).get(ImportViewModel.class);
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        if (i10 == 0 && i11 == -1 && intent != null) {
            try {
                try {
                runImportData(getXxActivity(), com.ledger.jz.core.state.d.p(getActivity(), intent.getData()));
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onImportUriUpdateEvent(q4.a aVar) {
        byte b10 = 0;
        String importPath = getImportPath();
        if (importPath == null) {
            this.mBinding.tvImportUri.setVisibility(8);
            return;
        }
        String name = new File(importPath).getName();
        this.mBinding.tvImportUri.setVisibility(0);
        this.mBinding.tvImportUri.setText(getString(com.ledger.jz.R.string.import_uri_tip, name));
        if (TextUtils.isEmpty(name)) {
            b10 = -1;
        } else if (name.contains("alipay") || name.contains("支付宝")) {
            b10 = 2;
        } else if (name.contains("微信")) {
            b10 = 1;
        } else if (name.contains("QianJi") || name.contains("钱迹")) {
            b10 = 3;
        } else if (name.contains("薄荷")) {
            b10 = 4;
        } else if (name.contains("wacai") || name.contains("挖财")) {
            b10 = 80;
        } else if (name.contains("微记账")) {
            b10 = 82;
        } else if (name.startsWith("记账_")) {
            b10 = 83;
        } else if (!name.contains("模板_") || !name.endsWith(".csv")) {
            if (name.endsWith(".xls") && (name.startsWith("账单_") || name.startsWith("转账_") || name.startsWith("债务_") || name.startsWith("理财_"))) {
                b10 = 81;
            } else {
                b10 = -1;
            }
        }
        if (b10 == 1) {
            this.mBinding.radio.check(com.ledger.jz.R.id.tv_wx);
        } else if (b10 == 2) {
            this.mBinding.radio.check(com.ledger.jz.R.id.tv_alipay);
        } else if (b10 == 83) {
            this.mBinding.radio.check(com.ledger.jz.R.id.tv_jz);
        } else if (b10 == 0) {
            this.mBinding.radio.check(com.ledger.jz.R.id.tv_custom);
        } else {
            this.mBinding.radio.check(com.ledger.jz.R.id.tv_other);
        }
        this.mBinding.tvTip.setVisibility(8);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void runImportData(XXBaseActivity<?> xXBaseActivity, String str) {
        int i10 = 1;
        if (TextUtils.isEmpty(str)) {
            Toaster.show(com.ledger.jz.R.string.setting_import_path_error);
            return;
        }
        if (!s4.d.c(str)) {
            Toaster.show(com.ledger.jz.R.string.setting_import_file_error);
            return;
        }
        if (((ImportViewModel) getViewModel()).getAccountBookEntity() == null) {
            Toaster.show(com.ledger.jz.R.string.setting_import_book_error);
            return;
        }
        int type = ((ImportViewModel) getViewModel()).getType();
        if (type < 80 && type != 1 && !str.endsWith(".csv")) {
            Toaster.show((CharSequence) getString(com.ledger.jz.R.string.setting_import_file_error_csv, s4.d.b(((ImportViewModel) getViewModel()).getType()), "csv"));
        } else if (((ImportViewModel) getViewModel()).getType() > 80 && !str.endsWith(".xls")) {
            Toaster.show((CharSequence) getString(com.ledger.jz.R.string.setting_import_file_error_csv, s4.d.b(((ImportViewModel) getViewModel()).getType()), "xls"));
        } else {
            xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.setting_importing);
            new com.ledger.jz.detail.base.d(this, str, xXBaseActivity, i10).f(new Void[0]);
        }
    }
}
