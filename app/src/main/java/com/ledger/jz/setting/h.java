package com.ledger.jz.setting;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppWidgetDataSettingActivity f2282a;

    public h(AppWidgetDataSettingActivity appWidgetDataSettingActivity) {
        this.f2282a = appWidgetDataSettingActivity;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2282a;
        appWidgetDataSettingActivity.mDataConfig.color = z4;
        appWidgetDataSettingActivity.updateStyle();
    }
}
