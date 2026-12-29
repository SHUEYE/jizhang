package com.ledger.jz.setting;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2293a;

    public k(e eVar) {
        this.f2293a = eVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2293a.f2235b;
        appWidgetDataSettingActivity.mDataConfig.action = i10;
        appWidgetDataSettingActivity.updateAction();
    }
}
