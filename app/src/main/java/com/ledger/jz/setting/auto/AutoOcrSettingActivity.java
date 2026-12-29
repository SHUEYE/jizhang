package com.ledger.jz.setting.auto;

import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.CompoundButton;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.R;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingAutoOcrActivityBinding;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.auto.service.AutoService;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.hjq.toast.Toaster;

public class AutoOcrSettingActivity extends XxSettingActivity<BaseViewModel> {
    private SettingAutoOcrActivityBinding mBinding;

    @Override
    public void initContentView() {
        this.mBinding = SettingAutoOcrActivityBinding.inflate(getLayoutInflater());
        setContentView(this.mBinding.getRoot());
    }

    @Override
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutOcrStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean overlayOk;
                try {
                    overlayOk = Settings.canDrawOverlays(AutoOcrSettingActivity.this);
                } catch (Exception ignored) {
                    overlayOk = false;
                }
                if (!overlayOk) {
                    AutoSettingActivity.showOverlayDialog(AutoOcrSettingActivity.this);
                } else if (!AutoService.f2066t) {
                    kotlin.collections.c0.h(getActivity());
                } else {
                    Toaster.show((CharSequence) "无障碍与悬浮窗权限均已就绪");
                }
            }
        });

        this.mBinding.rowOcrTile.setText(Build.VERSION.SDK_INT >= 33 ? "一键添加" : "查看方法");
        this.mBinding.rowOcrTile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OcrSettingHelper.requestAddTilePublic(AutoOcrSettingActivity.this);
            }
        });

        int curMode = OcrSettingHelper.getOcrMode();
        int checkedId = R.id.rb_ocr_local_first;
        if (curMode == OcrSettingHelper.MODE_AI_FIRST) {
            checkedId = R.id.rb_ocr_ai_first;
        } else if (curMode == OcrSettingHelper.MODE_LOCAL_ONLY) {
            checkedId = R.id.rb_ocr_local_only;
        }
        this.mBinding.rgOcrMode.check(checkedId);
        this.mBinding.rgOcrMode.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener() {
            @Override
            public void onButtonChecked(MaterialButtonToggleGroup group, int id, boolean isChecked) {
                if (!isChecked) {
                    return;
                }
                int mode = OcrSettingHelper.MODE_LOCAL_FIRST;
                if (id == R.id.rb_ocr_ai_first) {
                    mode = OcrSettingHelper.MODE_AI_FIRST;
                } else if (id == R.id.rb_ocr_local_only) {
                    mode = OcrSettingHelper.MODE_LOCAL_ONLY;
                }
                AppConfigEntity.d(Integer.valueOf(mode), OcrSettingHelper.KEY_OCR_MODE);
                AppConfigEntity.d(Boolean.valueOf(mode != OcrSettingHelper.MODE_LOCAL_ONLY), OcrSettingHelper.KEY_OCR_USE_AI);
            }
        });

        this.mBinding.switchOcrStatusBar.setCheckedWithoutAnim(
                AppConfigEntity.a(OcrSettingHelper.KEY_OCR_FILTER_STATUS_BAR, true));
        this.mBinding.switchOcrStatusBar.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppConfigEntity.d(Boolean.valueOf(isChecked), OcrSettingHelper.KEY_OCR_FILTER_STATUS_BAR);
            }
        });

        refreshDelayRow();
        this.mBinding.rowOcrDelay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final int[] values = new int[]{300, 400, 600, 900};
                String[] labels = new String[]{"300ms（极速）", "400ms（推荐）", "600ms（稳妥）", "900ms（兼容）"};
                com.ledger.jz.widget.dialog.d.o(AutoOcrSettingActivity.this, labels, false, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which >= 0 && which < values.length) {
                            AppConfigEntity.d(Integer.valueOf(values[which]), OcrSettingHelper.KEY_OCR_DELAY_MS);
                            refreshDelayRow();
                        }
                    }
                });
            }
        });
    }

    private void refreshDelayRow() {
        int delay = AppConfigEntity.b(OcrSettingHelper.KEY_OCR_DELAY_MS, 400);
        if (delay != 300 && delay != 400 && delay != 600 && delay != 900) {
            delay = 400;
        }
        this.mBinding.rowOcrDelay.setText(delay + "ms");
    }

    @Override
    protected void onStart() {
        super.onStart();
        boolean overlayOk;
        try {
            overlayOk = Settings.canDrawOverlays(this);
        } catch (Exception ignored) {
            overlayOk = false;
        }
        boolean serviceOk = AutoService.f2066t;
        String statusDesc = "无障碍：" + (serviceOk ? "已运行" : "未开启") + "  ·  悬浮窗：" + (overlayOk ? "已授权" : "未授权");
        this.mBinding.tvOcrStatusTip.setText(statusDesc + "\n温馨提示：下拉系统控制中心点击「截屏记账」即可离线识别当前账单并弹出记账卡片。");
    }

    @Override
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
