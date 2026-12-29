package com.cxincx.jz.chart;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f1288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartListActivity.SettingDialog f1289b;

    public q(ChartListActivity.SettingDialog settingDialog, String[] strArr) {
        this.f1289b = settingDialog;
        this.f1288a = strArr;
    }
    public final void onClick(View view) {
        com.cxincx.jz.widget.dialog.d.q(view, this.f1288a, 5, new p(this));
    }
}
