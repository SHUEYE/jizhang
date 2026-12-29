package com.ledger.jz.setting;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingThemeActivityBinding;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.widget.CommonSettingTextView;
import org.greenrobot.eventbus.ThreadMode;
import static f1.b.j;

/* JADX INFO: loaded from: classes3.dex */
public class SettingThemeActivity extends XxSettingActivity<BaseViewModel> {
    public SettingThemeActivityBinding mBinding;
    public void initContentView() {
        SettingThemeActivityBinding settingThemeActivityBindingInflate = SettingThemeActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingThemeActivityBindingInflate;
        setContentView(settingThemeActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        if (f6.d.a()) {
            this.mBinding.ckbTheme.setCheckedWithoutAnim(com.ledger.jz.core.state.d.f9456l);
            this.mBinding.ckbTheme.setOnCheckedChangeListener(new com.ledger.jz.detail.selector.h(3, this));
            this.mBinding.ckbTheme.setBackground(null);
        } else {
            this.mBinding.ckbTheme.setCheckedWithoutAnim(false);
            this.mBinding.ckbTheme.setSubTitle("当前系统不支持动态主题");
            this.mBinding.ckbTheme.setEnabled(false);
        }
        this.mBinding.tvHome.setOnClickListener(new SettingH1(this, 0));
        this.mBinding.tvAmountColor.setText(com.ledger.jz.core.state.d.f9447e ? com.ledger.jz.R.string.setting_theme_color_speeding_red : com.ledger.jz.R.string.setting_theme_color_speeding_green);
        this.mBinding.tvAmountColor.setOnClickListener(new SettingH1(this, 1));
        this.mBinding.tvFont.setText(com.ledger.jz.core.state.d.c ? com.ledger.jz.R.string.setting_theme_dark_system : com.ledger.jz.R.string.setting_theme_font);
        this.mBinding.tvFont.setOnClickListener(new SettingH1(this, 2));
        this.mBinding.tvFontScale.setText(SettingFontScaleActivity.getScaleName(com.ledger.jz.core.state.d.f9458n));
        this.mBinding.tvFontScale.setOnClickListener(new SettingH1(this, 3));
        String[] stringArray = getResources().getStringArray(com.ledger.jz.R.array.setting_theme_dark);
        this.mBinding.tvDark.setText(stringArray[com.ledger.jz.core.state.d.f9457m]);
        this.mBinding.tvDark.setOnClickListener(new g1(this, stringArray, 1));
        this.mBinding.tvFeature.setOnClickListener(new SettingH1(this, 4));
        this.mBinding.tvDetailStyle.setOnClickListener(new SettingH1(this, 5));
        this.mBinding.switchSystemType.setCheckedWithoutAnim(com.ledger.jz.core.state.d.H);
        this.mBinding.switchSystemType.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(28));
        String[] stringArray2 = getResources().getStringArray(com.ledger.jz.R.array.setting_bottom_bar);
        this.mBinding.tvBarStyle.setText(stringArray2[AppConfigEntity.b("bottom_bar_style", 0)]);
        this.mBinding.tvBarStyle.setOnClickListener(new g1(this, stringArray2, 0));
        this.mBinding.switchTime.setCheckedWithoutAnim(!com.ledger.jz.core.state.d.J);
        this.mBinding.switchTime.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(23));
        this.mBinding.switchDateFormat.setCheckedWithoutAnim(o1.h.c);
        this.mBinding.switchDateFormat.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(24));
        this.mBinding.switchBar.setCheckedWithoutAnim(!AppConfigEntity.a("hide_home_bottom_tab", false));
        this.mBinding.switchBar.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(25));
        this.mBinding.ckbRoundType.setCheckedWithoutAnim(com.ledger.jz.core.state.d.f0);
        this.mBinding.ckbRoundType.setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(26));
        this.mBinding.ckbRoundAccount.setCheckedWithoutAnim(com.ledger.jz.core.state.d.f9448e0);
        this.mBinding.ckbRoundAccount.setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(27));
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
    public void onEventFontScaleUpdated(com.ledger.jz.core.event.k kVar) {
        recreate();
    }
}
