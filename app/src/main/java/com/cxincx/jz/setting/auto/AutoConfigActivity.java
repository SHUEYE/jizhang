package com.cxincx.jz.setting.auto;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.AutoConfigActivityBinding;
import com.cxincx.jz.setting.auto.service.AutoConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class AutoConfigActivity extends XxSettingActivity<BaseViewModel> {
    public AutoConfigActivityBinding mBinding;
    public final AutoConfig mConfig = AutoConfig.getInstance();

    public void showRestartDialog() {
        com.cxincx.jz.widget.dialog.d.h(this, com.cxincx.jz.R.string.auto_config_change_title, com.cxincx.jz.R.string.auto_config_change_tip, com.cxincx.jz.R.string.auto_config_change_ok, new e(this, 0), com.cxincx.jz.R.string.action_cancel, new e(this, 1));
    }
    public void initContentView() {
        AutoConfigActivityBinding autoConfigActivityBindingInflate = AutoConfigActivityBinding.inflate(getLayoutInflater());
        this.mBinding = autoConfigActivityBindingInflate;
        setContentView(autoConfigActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutTip.setOnClickListener(new d(this, 0));
        this.mBinding.tvWxPkg.setOnClickListener(new d(this, 1));
        this.mBinding.switchWx.setChecked(this.mConfig.wx);
        this.mBinding.switchAli.setChecked(this.mConfig.ali);
        this.mBinding.switchWsbank.setChecked(this.mConfig.wsbank);
        this.mBinding.switchYsf.setChecked(this.mConfig.ysf);
        this.mBinding.switchJd.setChecked(this.mConfig.jd);
        this.mBinding.switchJdjr.setChecked(this.mConfig.jdjr);
        this.mBinding.switchJdwm.setChecked(this.mConfig.jdwm);
        this.mBinding.switchMt.setChecked(this.mConfig.mt);
        this.mBinding.switchMtwm.setChecked(this.mConfig.mtwm);
        this.mBinding.switchMtyx.setChecked(this.mConfig.mtyx);
        this.mBinding.switchDzdp.setChecked(this.mConfig.dzdp);
        this.mBinding.switchPdd.setChecked(this.mConfig.pdd);
        this.mBinding.switchDy.setChecked(this.mConfig.dy);
        this.mBinding.switchDyjs.setChecked(this.mConfig.dyjs);
        this.mBinding.switchDyhs.setChecked(this.mConfig.dyhs);
        this.mBinding.switchDysc.setChecked(this.mConfig.dysc);
        this.mBinding.switchDss.setChecked(this.mConfig.dss);
        this.mBinding.switchSzrmb.setChecked(this.mConfig.szrmb);
        this.mBinding.switchWx.setOnCheckedChangeListener(new c(this, 11));
        this.mBinding.switchAli.setOnCheckedChangeListener(new c(this, 12));
        this.mBinding.switchWsbank.setOnCheckedChangeListener(new c(this, 13));
        this.mBinding.switchYsf.setOnCheckedChangeListener(new c(this, 14));
        this.mBinding.switchJd.setOnCheckedChangeListener(new c(this, 15));
        this.mBinding.switchJdjr.setOnCheckedChangeListener(new c(this, 16));
        this.mBinding.switchJdwm.setOnCheckedChangeListener(new c(this, 17));
        this.mBinding.switchMt.setOnCheckedChangeListener(new c(this, 0));
        this.mBinding.switchMtwm.setOnCheckedChangeListener(new c(this, 1));
        this.mBinding.switchMtyx.setOnCheckedChangeListener(new c(this, 2));
        this.mBinding.switchDzdp.setOnCheckedChangeListener(new c(this, 3));
        this.mBinding.switchPdd.setOnCheckedChangeListener(new c(this, 4));
        this.mBinding.switchDy.setOnCheckedChangeListener(new c(this, 5));
        this.mBinding.switchDyjs.setOnCheckedChangeListener(new c(this, 6));
        this.mBinding.switchDyhs.setOnCheckedChangeListener(new c(this, 7));
        this.mBinding.switchDysc.setOnCheckedChangeListener(new c(this, 8));
        this.mBinding.switchDss.setOnCheckedChangeListener(new c(this, 9));
        this.mBinding.switchSzrmb.setOnCheckedChangeListener(new c(this, 10));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1 || intent == null) {
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("result");
        j7.c.a("pkg:" + stringArrayListExtra);
        if (i10 == 1) {
            this.mConfig.pkgWx = stringArrayListExtra;
        }
    }
    public boolean onBackPressedCompat() {
        if (this.mConfig.isEqual(AutoConfig.getInstance())) {
            return false;
        }
        AutoConfig.save(this.mConfig);
        if (!k0.a.y(this)) {
            return false;
        }
        showRestartDialog();
        return true;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_save, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        performBackPressed();
        return true;
    }
}
