package com.cxincx.jz.setting;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2290a;

    public j(e eVar) {
        this.f2290a = eVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2290a.f2235b;
        appWidgetDataSettingActivity.mDataConfig.style = i10;
        appWidgetDataSettingActivity.updateStyle();
    }
}
