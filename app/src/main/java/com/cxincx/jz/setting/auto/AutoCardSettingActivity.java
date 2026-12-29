package com.cxincx.jz.setting.auto;

import android.os.Bundle;
import android.widget.CompoundButton;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.R;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingAutoCardActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;
import com.google.android.material.button.MaterialButtonToggleGroup;

public class AutoCardSettingActivity extends XxSettingActivity<BaseViewModel> {
    private SettingAutoCardActivityBinding mBinding;

    @Override
    public void initContentView() {
        this.mBinding = SettingAutoCardActivityBinding.inflate(getLayoutInflater());
        setContentView(this.mBinding.getRoot());
    }

    @Override
    public void initView(BaseViewModel baseViewModel) {
        int style = AppConfigEntity.b("auto_card_style", 0);
        this.mBinding.rgCardStyle.check(style == 1 ? R.id.rb_card_top : R.id.rb_card_bottom);
        this.mBinding.rgCardStyle.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener() {
            @Override
            public void onButtonChecked(MaterialButtonToggleGroup group, int checkedId, boolean isChecked) {
                if (!isChecked) {
                    return;
                }
                int newStyle = checkedId == R.id.rb_card_top ? 1 : 0;
                AppConfigEntity.d(Integer.valueOf(newStyle), "auto_card_style");
            }
        });

        this.mBinding.switchCardDim.setCheckedWithoutAnim(AppConfigEntity.a("auto_card_dim", true));
        this.mBinding.switchCardDim.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppConfigEntity.d(Boolean.valueOf(isChecked), "auto_card_dim");
            }
        });
        com.cxincx.jz.ui.UiAutoDashboard.previewSettings(this, this.mBinding.getRoot());
    }

    @Override
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
