package com.ledger.jz.setting;

import android.content.Intent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingHomeActivity f2403b;

    public /* synthetic */ y0(SettingHomeActivity settingHomeActivity, int i10) {
        this.f2402a = i10;
        this.f2403b = settingHomeActivity;
    }
    public final void onClick(View view) {
        switch (this.f2402a) {
            case 0:
                SettingHomeActivity settingHomeActivity = this.f2403b;
                settingHomeActivity.startActivity(new Intent(settingHomeActivity.getActivity(), (Class<?>) SettingBookActivity.class));
                break;
            case 1:
                SettingHomeActivity settingHomeActivity2 = this.f2403b;
                settingHomeActivity2.startActivity(new Intent(settingHomeActivity2.getActivity(), (Class<?>) SettingThemeActivity.class));
                break;
            case 2:
                SettingHomeActivity settingHomeActivity3 = this.f2403b;
                settingHomeActivity3.startActivity(new Intent(settingHomeActivity3.getActivity(), (Class<?>) SettingCreateActivity.class));
                break;
            case 3:
                SettingHomeActivity settingHomeActivity4 = this.f2403b;
                settingHomeActivity4.startActivity(new Intent(settingHomeActivity4.getActivity(), (Class<?>) SettingChartActivity.class));
                break;
            case 4:
                SettingHomeActivity settingHomeActivity5 = this.f2403b;
                settingHomeActivity5.startActivity(new Intent(settingHomeActivity5.getActivity(), (Class<?>) SettingNotifyActivity.class));
                break;
            case 5:
                SettingHomeActivity settingHomeActivity6 = this.f2403b;
                settingHomeActivity6.startActivity(new Intent(settingHomeActivity6.getActivity(), (Class<?>) SettingLockActivity.class));
                break;
            case 6:
                SettingHomeActivity settingHomeActivity7 = this.f2403b;
                settingHomeActivity7.startActivity(new Intent(settingHomeActivity7.getActivity(), (Class<?>) SettingMoreActivity.class));
                break;
            default:
                SettingHomeActivity settingHomeActivity8 = this.f2403b;
                settingHomeActivity8.startActivity(new Intent(settingHomeActivity8.getActivity(), (Class<?>) AboutActivity.class));
                break;
        }
    }
}
