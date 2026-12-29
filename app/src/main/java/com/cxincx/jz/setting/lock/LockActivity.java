package com.cxincx.jz.setting.lock;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import c0.b;
import com.bumptech.glide.manager.t;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.SettingLockActivityBinding;
import com.cxincx.jz.z.vm.VipSecretModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import da.e;
import da.k;
import m3.c;
import o1.a;
import org.greenrobot.eventbus.ThreadMode;
import x3.d;

/* JADX INFO: loaded from: classes3.dex */
public class LockActivity extends XxActivity<BaseViewModel> {
    public static final int TYPE_CREATE = 1;
    public static final int TYPE_CREATE_REPEAT = 2;
    public static final int TYPE_VERIFY = 0;
    public SettingLockActivityBinding mBinding;
    public int mCurrentType;
    public AlertDialog mFingerDialog;
    public String mTemp;
    public boolean mCloseFinger = false;
    public final d mVoiceRecordHelper = new d();

    /* JADX INFO: Access modifiers changed from: private */
    public void finishActivity() {
        this.mBinding.btnUnlock.setVisibility(8);
        e.b().e(new w4.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCreateSuccess() {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.lock_create_success_title);
        materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.lock_create_success);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) new w4.d(this, 0));
        materialAlertDialogBuilder.setNeutralButton(com.cxincx.jz.R.string.vip_copy_secret, (DialogInterface.OnClickListener) new w4.d(this, 1));
        materialAlertDialogBuilder.setOnCancelListener((DialogInterface.OnCancelListener) new c(1, this));
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showError(int i10) {
        this.mBinding.tvSubTitle.setVisibility(0);
        this.mBinding.tvSubTitle.setText(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFinger() {
        t tVar = new t((XXBaseActivity) this);
        tVar.c = !TextUtils.isEmpty(com.cxincx.jz.core.state.d.n());
        tVar.f1029b = new w4.c(this);
        this.mFingerDialog = tVar.a().f1125a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showForgetDialog() {
        com.cxincx.jz.widget.dialog.d.j(getActivity(), com.cxincx.jz.R.string.lock_forget, "", com.cxincx.jz.R.string.lock_forget_hint, -1, new w4.c(this));
    }

    public static void start(Activity activity, boolean z4) {
        Intent intent = new Intent(activity, (Class<?>) LockActivity.class);
        intent.putExtra("init", z4);
        activity.startActivity(intent);
        if (z4) {
            return;
        }
        activity.overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateState() {
        int i10 = this.mCurrentType;
        if (i10 == 1) {
            this.mBinding.tvTitle.setText(com.cxincx.jz.R.string.lock_create);
            this.mBinding.layoutCreate.setVisibility(4);
        } else {
            if (i10 == 2) {
                this.mBinding.tvTitle.setText(com.cxincx.jz.R.string.lock_create_repeat);
                this.mBinding.layoutCreate.setVisibility(4);
                return;
            }
            this.mBinding.tvTitle.setText(com.cxincx.jz.R.string.lock_verify);
            if (com.cxincx.jz.core.state.d.G) {
                this.mBinding.layoutCreate.setVisibility(0);
            } else {
                this.mBinding.layoutCreate.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean verifySecret(String str) {
        VipSecretModel vipSecretModel;
        String strJ = a.j();
        return TextUtils.isEmpty(strJ) || strJ.equals(str) || (vipSecretModel = (VipSecretModel) com.cxincx.jz.utils.a.b(VipSecretModel.class, b.e(strJ, com.cxincx.jz.core.state.l.n()))) == null || vipSecretModel.f2562o.equals(str);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        SettingLockActivityBinding settingLockActivityBindingInflate = SettingLockActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingLockActivityBindingInflate;
        setContentView(settingLockActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        updateState();
        this.mBinding.lockView.f717q.add(new w4.a(this));
        this.mBinding.layoutCreate.setOnClickListener(new w4.b(this, 0));
        this.mBinding.tvSubTitle.setOnClickListener(new w4.b(this, 1));
        this.mVoiceRecordHelper.d(this, this.mBinding.layoutCreate);
        this.mBinding.btnUnlock.setOnClickListener(new w4.b(this, 2));
        if (this.mCurrentType == 0) {
            if (!a.f7875i ? false : com.cxincx.jz.core.state.d.F) {
                this.mBinding.layoutFinger.setVisibility(0);
            }
        }
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onBackPressedCompat() {
        if (this.mCurrentType != 0) {
            return false;
        }
        com.bumptech.glide.c.h(this);
        return true;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_info_circle, menu);
        menu.findItem(com.cxincx.jz.R.id.action_info).setVisible(this.mCurrentType != 0);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        e.b().k(this);
        this.mVoiceRecordHelper.e();
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.cxincx.jz.widget.dialog.d.u(this, com.cxincx.jz.R.string.lock_help);
        return true;
    }
    public void onStart() {
        super.onStart();
        if (this.mCurrentType == 0) {
            if (!(!a.f7875i ? false : com.cxincx.jz.core.state.d.F) || this.mCloseFinger) {
                return;
            }
            this.mBinding.layoutFinger.setVisibility(0);
            showFinger();
        }
    }
    public void onStop() {
        AlertDialog alertDialog = this.mFingerDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mFingerDialog.dismiss();
        }
        super.onStop();
        this.mVoiceRecordHelper.f();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onUnLockSuccess(w4.e eVar) {
        finish();
        overridePendingTransition(0, n2.a.anim_fade_out);
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onVipStateChanged(o5.b bVar) {
        if (a.f7875i) {
            return;
        }
        finishActivity();
    }
    public boolean useSystemActionBar() {
        boolean booleanExtra = getIntent().getBooleanExtra("init", false);
        this.mCurrentType = booleanExtra ? 1 : 0;
        return booleanExtra;
    }
}
