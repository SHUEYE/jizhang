package com.cxincx.jz.setting;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.LockConfigActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class SettingLockActivity extends XxSettingActivity<BaseViewModel> {
    public LockConfigActivityBinding mBinding;
    public AlertDialog mFingerDialog;
    public void initContentView() {
        LockConfigActivityBinding lockConfigActivityBindingInflate = LockConfigActivityBinding.inflate(getLayoutInflater());
        this.mBinding = lockConfigActivityBindingInflate;
        setContentView(lockConfigActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.switchLockCanCreate.setChecked(com.cxincx.jz.core.state.d.G);
        this.mBinding.switchLockCanCreate.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(19));
        this.mBinding.switchLock.setChecked(!TextUtils.isEmpty(com.cxincx.jz.core.state.d.n()));
        this.mBinding.switchLock.setOnCheckedChangeListener(new a1(this, 0));
        this.mBinding.switchFinger.setChecked(!o1.a.f7875i ? false : com.cxincx.jz.core.state.d.F);
        this.mBinding.switchFinger.setOnCheckedChangeListener(new a1(this, 1));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(getActivity(), "file:///android_asset/support/common/12.html");
        return true;
    }
    public void onResume() {
        super.onResume();
        if (this.mBinding.switchLock.c.isChecked() && TextUtils.isEmpty(com.cxincx.jz.core.state.d.n())) {
            this.mBinding.switchLock.setChecked(false);
        }
    }
    public void onStop() {
        AlertDialog alertDialog = this.mFingerDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mFingerDialog.dismiss();
            this.mBinding.switchFinger.setChecked(false);
        }
        super.onStop();
    }
}
