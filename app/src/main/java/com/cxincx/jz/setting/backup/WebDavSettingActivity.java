package com.cxincx.jz.setting.backup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.BackupWebLoginActivityBinding;
import com.hjq.toast.Toaster;
import com.cxincx.jz.core.util.DeviceUtil;

/* JADX INFO: loaded from: classes3.dex */
public class WebDavSettingActivity extends XxSettingActivity<BaseViewModel> {
    public BackupWebLoginActivityBinding mBinding;
    public String mInitAccount;
    public String mInitPwd;
    public String mInitUrl;
    public boolean mJGY;
    public i4.e mSyncManager;

    public static void start(Context context, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) WebDavSettingActivity.class);
        intent.putExtra("init", z4);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verify() {
        if (!DeviceUtil.isOnline(this)) {
            Toaster.show(com.cxincx.jz.R.string.network_not_connect);
        } else {
            showLoadingDialog(com.cxincx.jz.R.string.backup_web_logining);
            new i(0, this).f(new Void[0]);
        }
    }
    public void initContentView() {
        BackupWebLoginActivityBinding backupWebLoginActivityBindingInflate = BackupWebLoginActivityBinding.inflate(getLayoutInflater());
        this.mBinding = backupWebLoginActivityBindingInflate;
        setContentView(backupWebLoginActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        i4.e eVar = new i4.e(getActivity());
        this.mSyncManager = eVar;
        i4.d dVar = eVar.f6496a;
        this.mInitUrl = dVar.e();
        this.mInitAccount = dVar.g();
        String string = dVar.f6494a.getString("password", "");
        dVar.f6495b.getClass();
        this.mInitPwd = c0.b.e(string, com.cxincx.jz.core.state.l.m());
        this.mBinding.tvUrl.setText(this.mInitUrl);
        this.mBinding.tvUsername.setText(this.mInitAccount);
        this.mBinding.tvPassword.setText(this.mInitPwd);
        this.mBinding.tvUsername.requestFocus();
        this.mBinding.btnSave.setOnClickListener(new c4.a(11, this, dVar));
        if (!this.mJGY) {
            this.mBinding.tvWebdavTip.setVisibility(0);
            this.mBinding.btnRegisterJgy.setVisibility(8);
            this.mBinding.tvTipJgy.setVisibility(8);
            this.mBinding.tlPassword.setHint(com.cxincx.jz.R.string.backup_web_password_hint2);
            return;
        }
        setTitle(com.cxincx.jz.R.string.backup_login_btn_jgy);
        this.mBinding.tvWebdavTip.setVisibility(8);
        this.mBinding.btnRegisterJgy.setVisibility(0);
        this.mBinding.btnRegisterJgy.setOnClickListener(new h(this, 0));
        this.mBinding.tvTipJgy.setVisibility(0);
        this.mBinding.tvTipJgy.setOnClickListener(new h(this, 1));
        this.mBinding.tlPassword.setHint(com.cxincx.jz.R.string.backup_web_password_hint2_gjy);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mJGY = getIntent().getBooleanExtra("init", false);
        return null;
    }
}
