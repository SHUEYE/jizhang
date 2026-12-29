package com.cxincx.jz.setting;

import android.os.Bundle;
import android.view.View;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.SettingFontScaleActivityBinding;

/* JADX INFO: loaded from: classes3.dex */
public class SettingFontScaleActivity extends XxActivity<BaseViewModel> {
    public SettingFontScaleActivityBinding mBinding;

    public static String getScaleName(float f3) {
        int i10 = (int) (f3 * 10.0f);
        if (i10 == 9) {
            return "小号";
        }
        if (i10 == 11) {
            return "大号";
        }
        if (i10 == 12) {
            return "超大";
        }
        return i10 == 13 ? "特大" : "标准";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(float f3) {
        this.mBinding.tv1.setTextSize(1, 16.0f * f3);
        this.mBinding.tv2.setTextSize(1, 14.0f * f3);
        this.mBinding.tv3.setTextSize(1, 11.0f * f3);
        this.mBinding.tvValue.setTextSize(1, 18.0f * f3);
        this.mBinding.tvValue.setText(getScaleName(f3));
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        SettingFontScaleActivityBinding settingFontScaleActivityBindingInflate = SettingFontScaleActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingFontScaleActivityBindingInflate;
        setContentView(settingFontScaleActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        if (!BaseApplication.f1092a.getSharedPreferences("jz_config", 0).contains("font_scale_need_tip")) {
            com.cxincx.jz.core.state.d.A(Boolean.FALSE, "font_scale_need_tip");
        }
        int i10 = (int) (com.cxincx.jz.core.state.d.f9458n * 10.0f);
        if (i10 > 13) {
            i10 = 13;
        } else if (i10 < 9) {
            i10 = 9;
        }
        this.mBinding.slider.setValueFrom(9);
        this.mBinding.slider.setValueTo(13);
        this.mBinding.slider.setValue(i10);
        updateView(com.cxincx.jz.core.state.d.f9458n);
        this.mBinding.slider.addOnChangeListener(new x0(this));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onBackPressedCompat() {
        com.cxincx.jz.core.state.d.D(this.mBinding.slider.getValue() / 10.0f);
        return false;
    }
    public void onStop() {
        super.onStop();
        com.cxincx.jz.core.state.d.D(this.mBinding.slider.getValue() / 10.0f);
    }
}
