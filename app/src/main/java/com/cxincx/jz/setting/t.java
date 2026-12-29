package com.cxincx.jz.setting;

import android.content.Intent;
import android.widget.CompoundButton;
import com.cxincx.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoNotifySettingActivity f2346b;

    public /* synthetic */ t(AutoNotifySettingActivity autoNotifySettingActivity, int i10) {
        this.f2345a = i10;
        this.f2346b = autoNotifySettingActivity;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f2345a) {
            case 0:
                AppConfigEntity.d(Boolean.valueOf(!z4), "auto_hide_create");
                this.f2346b.sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                break;
            case 1:
                AppConfigEntity.d(Boolean.valueOf(!z4), "auto_hide_logo");
                this.f2346b.sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                break;
            case 2:
                AppConfigEntity.d(Boolean.valueOf(z4), "auto_notify_only_show_title");
                this.f2346b.sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                break;
            default:
                AppConfigEntity.d(Boolean.valueOf(!z4), "auto_hide_template");
                this.f2346b.sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                break;
        }
    }
}
