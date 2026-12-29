package com.cxincx.jz.setting.backup;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentTransaction;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseBottomSheetDialogFragment;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.databinding.BackupDialogBinding;
import com.google.android.material.tabs.TabLayout;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public class BackupDialog extends BaseBottomSheetDialogFragment<BaseViewModel> {
    public BackupDialogBinding mBinding;
    public BackupFragment mCurFragment;
    public int mInitPosition = -1;
    public BackupFragment mLocalFragment;
    public boolean mShowMenu;
    public BackupFragment mWebFragment;

    public static void showDialog(AppCompatActivity appCompatActivity, boolean z4) {
        showDialog(appCompatActivity, z4, -1);
    }

    public static void showDialog(AppCompatActivity appCompatActivity, boolean z4, int i10) {
        BackupDialog backupDialog = new BackupDialog();
        backupDialog.mShowMenu = z4;
        backupDialog.mInitPosition = i10;
        backupDialog.show(appCompatActivity.getSupportFragmentManager(), "backup");
    }

    public void changeFragment(BackupFragment backupFragment, String str) {
        if (backupFragment != this.mCurFragment) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            BackupFragment backupFragment2 = this.mCurFragment;
            if (backupFragment2 != null) {
                backupFragment2.onHide();
                fragmentTransactionBeginTransaction.hide(this.mCurFragment);
            }
            if (backupFragment.isAdded()) {
                backupFragment.onShow();
                fragmentTransactionBeginTransaction.show(backupFragment);
            } else {
                fragmentTransactionBeginTransaction.add(com.cxincx.jz.R.id.content_view, backupFragment, str);
                fragmentTransactionBeginTransaction.setTransition(0);
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.mCurFragment = backupFragment;
        }
    }
    public boolean heightMatchParent() {
        return true;
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        BackupDialogBinding backupDialogBindingInflate = BackupDialogBinding.inflate(layoutInflater);
        this.mBinding = backupDialogBindingInflate;
        return backupDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        if (!this.mShowMenu) {
            this.mBinding.toolbar.setTitle(com.cxincx.jz.R.string.setting_backup_import);
        }
        this.mBinding.toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.cxincx.jz.setting.backup.BackupDialog.1
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() == com.cxincx.jz.R.id.action_backup_local) {
                    com.cxincx.jz.setting.backup.backend.c.k(null).d((XXBaseActivity) BackupDialog.this.getActivity());
                    BackupDialog.this.dismissAllowingStateLoss();
                    return true;
                }
                if (menuItem.getItemId() != com.cxincx.jz.R.id.action_backup_web) {
                    if (menuItem.getItemId() != com.cxincx.jz.R.id.action_manage) {
                        return false;
                    }
                    BackupDialog.this.startActivity(new Intent(BackupDialog.this.getContext(), (Class<?>) BackupActivity.class));
                    BackupDialog.this.dismissAllowingStateLoss();
                    return true;
                }
                com.cxincx.jz.setting.backup.backend.c cVarK = com.cxincx.jz.setting.backup.backend.c.k(BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("type", "webdav"));
                if (cVarK.o()) {
                    cVarK.d((XXBaseActivity) BackupDialog.this.getActivity());
                } else {
                    BackupDialog.this.startActivity(new Intent(BackupDialog.this.getContext(), (Class<?>) BackupActivity.class));
                    Toaster.show(com.cxincx.jz.R.string.backup_web_no_login);
                }
                BackupDialog.this.dismissAllowingStateLoss();
                return true;
            }
        });
        this.mBinding.toolbar.setNavigationOnClickListener(new com.cxincx.jz.book.a(19, this));
        if (!this.mShowMenu) {
            this.mBinding.toolbar.getMenu().clear();
        }
        this.mLocalFragment = new BackupFragment();
        Bundle bundle = new Bundle();
        bundle.putString("init", "local");
        this.mLocalFragment.setArguments(bundle);
        this.mWebFragment = new BackupFragment();
        Bundle bundle2 = new Bundle();
        i4.d dVar = new i4.d(BaseApplication.f1092a);
        bundle2.putString("init", dVar.f());
        this.mWebFragment.setArguments(bundle2);
        this.mBinding.tabs.addOnTabSelectedListener(new c(this));
        int i10 = this.mInitPosition;
        if (i10 != -1) {
            if (i10 != 1) {
                changeFragment(this.mLocalFragment, "local");
                return;
            } else {
                TabLayout tabLayout = this.mBinding.tabs;
                tabLayout.selectTab(tabLayout.getTabAt(1), true);
                return;
            }
        }
        if (!o1.a.f7875i || !dVar.a()) {
            changeFragment(this.mLocalFragment, "local");
        } else {
            TabLayout tabLayout2 = this.mBinding.tabs;
            tabLayout2.selectTab(tabLayout2.getTabAt(1), true);
        }
    }
    public BaseViewModel initViewModel() {
        return null;
    }
}
