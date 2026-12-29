package com.cxincx.jz.setting;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingHomeActivityBinding;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class SettingHomeActivity extends XxSettingActivity<BaseViewModel> {
    public SettingHomeActivityBinding mBinding;
    public void initContentView() {
        SettingHomeActivityBinding settingHomeActivityBindingInflate = SettingHomeActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingHomeActivityBindingInflate;
        setContentView(settingHomeActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.settingBookCard.setOnClickListener(new y0(this, 0));
        this.mBinding.settingDisplayCard.setOnClickListener(new y0(this, 1));
        this.mBinding.settingCreateCard.setOnClickListener(new y0(this, 2));
        this.mBinding.settingChartCard.setOnClickListener(new y0(this, 3));
        this.mBinding.settingNotificationCard.setOnClickListener(new y0(this, 4));
        this.mBinding.settingLockCard.setOnClickListener(new y0(this, 5));
        this.mBinding.settingMoreCard.setOnClickListener(new y0(this, 6));
        this.mBinding.settingAbout.setSubTitle("版本 ".concat(com.bumptech.glide.c.d(this)));
        this.mBinding.settingAboutCard.setOnClickListener(new y0(this, 7));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventFontScaleUpdated(com.cxincx.jz.core.event.k kVar) {
        recreate();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventThemeChanged(com.cxincx.jz.core.event.i iVar) {
        recreate();
    }
}
