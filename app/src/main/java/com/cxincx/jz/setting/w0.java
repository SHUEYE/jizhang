package com.cxincx.jz.setting;

import android.content.Intent;
import android.view.View;
import com.cxincx.jz.setting.currency.CurrencyManageActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingCreateActivity f2398b;

    public /* synthetic */ w0(SettingCreateActivity settingCreateActivity, int i10) {
        this.f2397a = i10;
        this.f2398b = settingCreateActivity;
    }
    public final void onClick(View view) {
        switch (this.f2397a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.k(this.f2398b.getActivity(), com.cxincx.jz.R.array.setting_long_click, new com.cxincx.jz.book.f(17, this));
                break;
            case 1:
                com.cxincx.jz.widget.dialog.d.k(this.f2398b.getActivity(), com.cxincx.jz.R.array.fab_position, new com.cxincx.jz.book.f(18, this));
                break;
            case 2:
                SettingCreateActivity settingCreateActivity = this.f2398b;
                settingCreateActivity.startActivity(new Intent(settingCreateActivity.getActivity(), (Class<?>) DetailCreateSettingActivity.class));
                break;
            case 3:
                SettingCreateActivity settingCreateActivity2 = this.f2398b;
                settingCreateActivity2.startActivity(new Intent(settingCreateActivity2.getActivity(), (Class<?>) BxSettingActivity.class));
                break;
            case 4:
                SettingCreateActivity settingCreateActivity3 = this.f2398b;
                settingCreateActivity3.startActivity(new Intent(settingCreateActivity3.getActivity(), (Class<?>) LinkSettingActivity.class));
                break;
            default:
                SettingCreateActivity settingCreateActivity4 = this.f2398b;
                settingCreateActivity4.startActivity(new Intent(settingCreateActivity4.getActivity(), (Class<?>) CurrencyManageActivity.class));
                break;
        }
    }
}
