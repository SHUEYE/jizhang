package com.cxincx.jz.setting.auto;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.CompoundButton;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingAutoNotificationActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.auto.service.BillNotificationListenerService;
import com.cxincx.jz.setting.auto.service.NotificationBillParser;
import com.hjq.toast.Toaster;

public class AutoNotificationSettingActivity extends XxSettingActivity<BaseViewModel> {
    private SettingAutoNotificationActivityBinding mBinding;

    @Override
    public void initContentView() {
        this.mBinding = SettingAutoNotificationActivityBinding.inflate(getLayoutInflater());
        setContentView(this.mBinding.getRoot());
    }

    @Override
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutNotifyBillStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openRequiredPermission();
            }
        });

        this.mBinding.switchNotifyBillEnable.setCheckedWithoutAnim(
                AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_ENABLE, false));
        this.mBinding.switchNotifyBillEnable.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    boolean overlayOk = isOverlayGranted();
                    boolean listenerOk = BillNotificationListenerService.isNotificationAccessGranted(AutoNotificationSettingActivity.this);
                    if (!overlayOk) {
                        mBinding.switchNotifyBillEnable.setCheckedWithoutAnim(false);
                        AutoSettingActivity.showOverlayDialog(AutoNotificationSettingActivity.this);
                        return;
                    }
                    if (!listenerOk) {
                        AppConfigEntity.d(Boolean.TRUE, NotificationBillParser.KEY_NOTIFY_ENABLE);
                        openNotificationListenerSettings();
                        return;
                    }
                }
                AppConfigEntity.d(Boolean.valueOf(isChecked), NotificationBillParser.KEY_NOTIFY_ENABLE);
                refreshStatus();
            }
        });

        this.mBinding.switchNotifyWechat.setCheckedWithoutAnim(
                AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_WECHAT, true));
        this.mBinding.switchNotifyWechat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppConfigEntity.d(Boolean.valueOf(isChecked), NotificationBillParser.KEY_NOTIFY_WECHAT);
            }
        });

        this.mBinding.switchNotifyAlipay.setCheckedWithoutAnim(
                AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_ALIPAY, true));
        this.mBinding.switchNotifyAlipay.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppConfigEntity.d(Boolean.valueOf(isChecked), NotificationBillParser.KEY_NOTIFY_ALIPAY);
            }
        });

        this.mBinding.switchNotifyBank.setCheckedWithoutAnim(
                AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_BANK, true));
        this.mBinding.switchNotifyBank.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppConfigEntity.d(Boolean.valueOf(isChecked), NotificationBillParser.KEY_NOTIFY_BANK);
            }
        });
    }

    private boolean isOverlayGranted() {
        try {
            return Settings.canDrawOverlays(this);
        } catch (Exception ignored) {
            return false;
        }
    }

    private void openRequiredPermission() {
        if (!isOverlayGranted()) {
            AutoSettingActivity.showOverlayDialog(this);
        } else if (!BillNotificationListenerService.isNotificationAccessGranted(this)) {
            openNotificationListenerSettings();
        } else {
            Toaster.show((CharSequence) "通知使用权与悬浮窗权限均已就绪");
        }
    }

    private void openNotificationListenerSettings() {
        try {
            startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS));
            Toaster.show((CharSequence) "请在列表中找到「记账」并开启通知使用权");
        } catch (Exception ignored) {
            Toaster.show((CharSequence) "请在系统设置中手动开启「通知使用权」");
        }
    }

    private void refreshStatus() {
        boolean overlayOk = isOverlayGranted();
        boolean listenerOk = BillNotificationListenerService.isNotificationAccessGranted(this);
        if (!overlayOk) {
            this.mBinding.layoutNotifyBillStatus.setText("需悬浮窗权限");
        } else if (!listenerOk) {
            this.mBinding.layoutNotifyBillStatus.setText("未授权，点击开启");
        } else {
            this.mBinding.layoutNotifyBillStatus.setText("已就绪");
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        refreshStatus();
    }

    @Override
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
