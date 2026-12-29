package com.cxincx.jz.setting.auto;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.widget.CommonSettingSwitch;
import com.cxincx.jz.widget.CommonSettingTextView;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoSettingActivity f2059b;

    public /* synthetic */ q(AutoSettingActivity autoSettingActivity, int i10) {
        this.f2058a = i10;
        this.f2059b = autoSettingActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2058a) {
            case 0:
                XXPermissions.with(this.f2059b.getActivity()).permission(Permission.RECEIVE_SMS).request(new com.cxincx.jz.main.home.f(7, this));
                break;
            case 100: {
                AutoSettingActivity activity = this.f2059b;
                int style = i10 == 1 ? 1 : 0;
                AppConfigEntity.d(Integer.valueOf(style), "auto_card_style");
                ViewGroup parent = (ViewGroup) activity.mBinding.layoutNotify.getParent();
                View row = parent.findViewWithTag("auto_card_style_row");
                if (row instanceof CommonSettingTextView) {
                    ((CommonSettingTextView) row).setText(style == 1 ? "顶部悬浮卡片" : "经典底部面板");
                }
                break;
            }
            case 101:
            case 102: {
                AutoSettingActivity activity = this.f2059b;
                if (dialogInterface instanceof AlertDialog) {
                    AlertDialog dlg = (AlertDialog) dialogInterface;
                    View vEn = dlg.getWindow() != null ? dlg.getWindow().getDecorView().findViewWithTag("ai_sw_enable") : null;
                    View vFirst = dlg.getWindow() != null ? dlg.getWindow().getDecorView().findViewWithTag("ai_sw_first") : null;
                    View vUrl = dlg.getWindow() != null ? dlg.getWindow().getDecorView().findViewWithTag("ai_et_url") : null;
                    View vKey = dlg.getWindow() != null ? dlg.getWindow().getDecorView().findViewWithTag("ai_et_key") : null;
                    View vModel = dlg.getWindow() != null ? dlg.getWindow().getDecorView().findViewWithTag("ai_et_model") : null;

                    boolean enable = vEn instanceof CommonSettingSwitch && ((CommonSettingSwitch) vEn).c.isChecked();
                    boolean first = vFirst instanceof CommonSettingSwitch && ((CommonSettingSwitch) vFirst).c.isChecked();
                    String url = vUrl instanceof EditText ? ((EditText) vUrl).getText().toString().trim() : "";
                    String key = vKey instanceof EditText ? ((EditText) vKey).getText().toString().trim() : "";
                    String model = vModel instanceof EditText ? ((EditText) vModel).getText().toString().trim() : "";

                    AppConfigEntity.d(Boolean.valueOf(enable), "ai_auto_enable");
                    AppConfigEntity.d(Boolean.valueOf(first), "ai_auto_first");
                    AppConfigEntity.d(url, "ai_api_url");
                    AppConfigEntity.d(key, "ai_api_key");
                    AppConfigEntity.d(model, "ai_api_model");

                    ViewGroup parent = (ViewGroup) activity.mBinding.layoutNotify.getParent();
                    View row = parent.findViewWithTag("ai_auto_row");
                    if (row instanceof CommonSettingTextView) {
                        ((CommonSettingTextView) row).setText(enable ? (first ? "已开启·AI优先" : "已开启·智能兜底") : "未开启");
                    }
                    OcrSettingHelper.refreshRowStatus(activity);

                    if (this.f2058a == 102) {
                        Toaster.show("正在测试 AI 连接...");
                        com.cxincx.jz.core.util.g.a(new com.cxincx.jz.setting.auto.accessibility.e(null, url + "\n" + key + "\n" + model, 0L, 100));
                    } else {
                        Toaster.show("AI 大模型配置已保存");
                    }
                }
                break;
            }
            case 103: {
                AutoSettingActivity activity = this.f2059b;
                String cached = AppConfigEntity.c("ai_models_cache", "");
                if (!cached.isEmpty()) {
                    String[] models = cached.split("\n");
                    if (i10 >= 0 && i10 < models.length) {
                        String picked = models[i10].trim();
                        if (!picked.isEmpty()) {
                            AppConfigEntity.d(picked, "ai_api_model");
                            Object tag = activity.mBinding.layoutNotify.getTag();
                            if (tag instanceof EditText) {
                                ((EditText) tag).setText(picked);
                            }
                            Toaster.show("已选择模型：" + picked);
                        }
                    }
                }
                break;
            }
            default:
                AutoSettingActivity.sHasShownAccessibilityDialog = true;
                AutoSettingActivity autoSettingActivity = this.f2059b;
                autoSettingActivity.mBinding.switchAuto.setChecked(true);
                kotlin.collections.c0.h(autoSettingActivity.getActivity());
                break;
        }
    }
}
