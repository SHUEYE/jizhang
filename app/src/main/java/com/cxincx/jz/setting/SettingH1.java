package com.cxincx.jz.setting;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.widget.CommonSettingSwitch;
import static f1.b.j;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingH1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingThemeActivity f2286b;

    public /* synthetic */ SettingH1(SettingThemeActivity settingThemeActivity, int i10) {
        this.f2285a = i10;
        this.f2286b = settingThemeActivity;
    }
    public final void onClick(View view) {
        switch (this.f2285a) {
            case 0:
                SettingThemeActivity settingThemeActivity = this.f2286b;
                settingThemeActivity.startActivity(new Intent(settingThemeActivity.getActivity(), (Class<?>) HomeDataSettingActivity.class));
                break;
            case 1:
                com.cxincx.jz.widget.dialog.d.k(this.f2286b.getActivity(), com.cxincx.jz.R.array.setting_amount_color, new com.cxincx.jz.book.f(24, this));
                break;
            case 2:
                com.cxincx.jz.widget.dialog.d.k(this.f2286b.getActivity(), com.cxincx.jz.R.array.setting_font, new com.cxincx.jz.book.f(25, this));
                break;
            case 3:
                SettingThemeActivity settingThemeActivity2 = this.f2286b;
                settingThemeActivity2.startActivity(new Intent(settingThemeActivity2.getActivity(), (Class<?>) SettingFontScaleActivity.class));
                break;
            case 4:
                SettingThemeActivity settingThemeActivity3 = this.f2286b;
                settingThemeActivity3.startActivity(new Intent(settingThemeActivity3.getActivity(), (Class<?>) FeatureSettingActivity.class));
                break;
            case 6: {
                SettingThemeActivity activity = this.f2286b;
                ScrollView scrollView = new ScrollView(activity);
                LinearLayout container = new LinearLayout(activity);
                container.setOrientation(LinearLayout.VERTICAL);
                int sidePad = j(activity, 8.0f);
                int topPad = j(activity, 4.0f);
                container.setPadding(sidePad, topPad, sidePad, topPad);

                TextView dataHeader = new TextView(activity, null, 0, com.cxincx.jz.R.style.Text_Category);
                dataHeader.setText("数据");
                container.addView(dataHeader, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                CommonSettingSwitch swBackup = new CommonSettingSwitch(activity, null);
                swBackup.setTitle(com.cxincx.jz.R.string.menu_backup);
                swBackup.setCheckedWithoutAnim(!AppConfigEntity.a("hide_drawer_backup", false));
                swBackup.setOnClickListener(new com.cxincx.jz.widget.d(swBackup, 1));
                swBackup.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(101));
                container.addView(swBackup, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                CommonSettingSwitch swExport = new CommonSettingSwitch(activity, null);
                swExport.setTitle(com.cxincx.jz.R.string.menu_export);
                swExport.setCheckedWithoutAnim(!AppConfigEntity.a("hide_drawer_export", false));
                swExport.setOnClickListener(new com.cxincx.jz.widget.d(swExport, 1));
                swExport.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(102));
                container.addView(swExport, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                CommonSettingSwitch swRecycle = new CommonSettingSwitch(activity, null);
                swRecycle.setTitle(com.cxincx.jz.R.string.menu_recycle);
                swRecycle.setCheckedWithoutAnim(!AppConfigEntity.a("hide_drawer_recycle", false));
                swRecycle.setOnClickListener(new com.cxincx.jz.widget.d(swRecycle, 1));
                swRecycle.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(103));
                container.addView(swRecycle, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                TextView productHeader = new TextView(activity, null, 0, com.cxincx.jz.R.style.Text_Category);
                productHeader.setText("产品");
                container.addView(productHeader, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                CommonSettingSwitch swFeedback = new CommonSettingSwitch(activity, null);
                swFeedback.setTitle(com.cxincx.jz.R.string.menu_feedback);
                swFeedback.setCheckedWithoutAnim(!AppConfigEntity.a("hide_drawer_feedback", false));
                swFeedback.setOnClickListener(new com.cxincx.jz.widget.d(swFeedback, 1));
                swFeedback.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(104));
                container.addView(swFeedback, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                CommonSettingSwitch swVip = new CommonSettingSwitch(activity, null);
                swVip.setTitle(o1.a.f7875i ? com.cxincx.jz.R.string.menu_vip_active : com.cxincx.jz.R.string.vip_state_no_active_menu);
                swVip.setCheckedWithoutAnim(!AppConfigEntity.a("hide_drawer_vip", false));
                swVip.setOnClickListener(new com.cxincx.jz.widget.d(swVip, 1));
                swVip.setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(105));
                container.addView(swVip, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                scrollView.addView(container);
                AlertDialog dialog = com.cxincx.jz.widget.dialog.d.a(activity).create();
                dialog.setTitle("侧边栏菜单显示");
                dialog.setView(scrollView);
                dialog.setButton(DialogInterface.BUTTON_POSITIVE, activity.getString(com.cxincx.jz.R.string.action_confirm), (DialogInterface.OnClickListener) null);
                dialog.show();
                break;
            }
            default:
                SettingThemeActivity settingThemeActivity4 = this.f2286b;
                settingThemeActivity4.startActivity(new Intent(settingThemeActivity4.getActivity(), (Class<?>) DetailStyleSettingActivity.class));
                break;
        }
    }
}
