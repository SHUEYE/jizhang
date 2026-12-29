package com.ledger.jz.setting;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppWidgetDataSettingActivity f2287a;

    public i(AppWidgetDataSettingActivity appWidgetDataSettingActivity) {
        this.f2287a = appWidgetDataSettingActivity;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        this.f2287a.mDataConfig.match = z4;
    }
}
