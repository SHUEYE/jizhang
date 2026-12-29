package com.cxincx.jz.setting.auto;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.R;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingAutoAiActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.hjq.toast.Toaster;

public class AutoAiSettingActivity extends XxSettingActivity<BaseViewModel> {
    private SettingAutoAiActivityBinding mBinding;

    @Override
    public void initContentView() {
        this.mBinding = SettingAutoAiActivityBinding.inflate(getLayoutInflater());
        setContentView(this.mBinding.getRoot());
    }

    @Override
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.switchAiEnable.setCheckedWithoutAnim(AppConfigEntity.a("ai_auto_enable", false));
        this.mBinding.switchAiEnable.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppConfigEntity.d(Boolean.valueOf(isChecked), "ai_auto_enable");
            }
        });

        boolean aiFirst = AppConfigEntity.a("ai_auto_first", false);
        this.mBinding.rgAiStrategy.check(aiFirst ? R.id.rb_ai_first : R.id.rb_ai_fallback);
        this.mBinding.rgAiStrategy.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener() {
            @Override
            public void onButtonChecked(MaterialButtonToggleGroup group, int checkedId, boolean isChecked) {
                if (!isChecked) {
                    return;
                }
                AppConfigEntity.d(Boolean.valueOf(checkedId == R.id.rb_ai_first), "ai_auto_first");
            }
        });

        this.mBinding.etAiUrl.setText(AppConfigEntity.c("ai_api_url", "https://api.deepseek.com/v1"));
        this.mBinding.etAiKey.setText(AppConfigEntity.c("ai_api_key", ""));
        this.mBinding.etAiModel.setText(AppConfigEntity.c("ai_api_model", "deepseek-chat"));

        this.mBinding.rowAiPreset.setText("填入");
        this.mBinding.rowAiPreset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mBinding.etAiUrl.setText("https://api.deepseek.com/v1");
                mBinding.etAiModel.setText("deepseek-chat");
                Toaster.show((CharSequence) "已填入 DeepSeek 官方配置");
            }
        });

        this.mBinding.rowAiModels.setText("选择");
        this.mBinding.rowAiModels.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final String url = safeText(mBinding.etAiUrl.getText());
                final String key = safeText(mBinding.etAiKey.getText());
                if (url.isEmpty() || key.isEmpty()) {
                    Toaster.show((CharSequence) "请先填写接口地址和 API Key");
                    return;
                }
                Toaster.show((CharSequence) "正在获取可用模型...");
                com.cxincx.jz.core.util.g.a(new Runnable() {
                    @Override
                    public void run() {
                        ParserModel res = new com.cxincx.jz.setting.auto.parser.a().v(-3L, url + "\n" + key);
                        if (res != null && !TextUtils.isEmpty(res.shop)) {
                            final String[] models = res.shop.split("\n");
                            com.cxincx.jz.core.util.i.t(new Runnable() {
                                @Override
                                public void run() {
                                    if (isFinishingOrDestroyed()) {
                                        return;
                                    }
                                    com.cxincx.jz.widget.dialog.d.o(AutoAiSettingActivity.this, models, false, new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialog, int which) {
                                            if (which >= 0 && which < models.length) {
                                                String picked = models[which].trim();
                                                if (!picked.isEmpty()) {
                                                    mBinding.etAiModel.setText(picked);
                                                    AppConfigEntity.d(picked, "ai_api_model");
                                                    Toaster.show((CharSequence) ("已选择模型：" + picked));
                                                }
                                            }
                                        }
                                    });
                                }
                            });
                        } else {
                            String err = (res != null && !TextUtils.isEmpty(res.error)) ? res.error : "获取模型列表失败";
                            Toaster.show((CharSequence) err);
                        }
                    }
                });
            }
        });

        this.mBinding.btnAiTest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveFields();
                String url = safeText(mBinding.etAiUrl.getText());
                String key = safeText(mBinding.etAiKey.getText());
                String model = safeText(mBinding.etAiModel.getText());
                if (url.isEmpty() || key.isEmpty()) {
                    Toaster.show((CharSequence) "请先填写接口地址和 API Key");
                    return;
                }
                Toaster.show((CharSequence) "正在测试连接...");
                com.cxincx.jz.core.util.g.a(new com.cxincx.jz.setting.auto.accessibility.e(null, url + "\n" + key + "\n" + model, 0L, 100));
            }
        });

        this.mBinding.btnAiSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveFields();
                Toaster.show((CharSequence) "AI 识别配置已保存");
                finish();
            }
        });
    }

    private void saveFields() {
        AppConfigEntity.d(Boolean.valueOf(this.mBinding.switchAiEnable.c.isChecked()), "ai_auto_enable");
        AppConfigEntity.d(Boolean.valueOf(this.mBinding.rgAiStrategy.getCheckedButtonId() == R.id.rb_ai_first), "ai_auto_first");
        AppConfigEntity.d(safeText(this.mBinding.etAiUrl.getText()), "ai_api_url");
        AppConfigEntity.d(safeText(this.mBinding.etAiKey.getText()), "ai_api_key");
        AppConfigEntity.d(safeText(this.mBinding.etAiModel.getText()), "ai_api_model");
    }

    private static String safeText(CharSequence cs) {
        return cs == null ? "" : cs.toString().trim();
    }

    @Override
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
