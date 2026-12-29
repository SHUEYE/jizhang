package com.ledger.jz.setting;

import android.content.Intent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingChartActivity f2392b;

    public /* synthetic */ u0(SettingChartActivity settingChartActivity, int i10) {
        this.f2391a = i10;
        this.f2392b = settingChartActivity;
    }
    public final void onClick(View view) {
        switch (this.f2391a) {
            case 0:
                SettingChartActivity settingChartActivity = this.f2392b;
                settingChartActivity.startActivity(new Intent(settingChartActivity.getActivity(), (Class<?>) ChartHomeSettingActivity.class));
                break;
            case 1:
                o1.a.w(this.f2392b.getActivity(), 9, new com.ledger.jz.chart.g(8, this), null, true);
                break;
            default:
                o1.a.w(this.f2392b.getActivity(), 9, new com.ledger.jz.chart.g(9, this), null, true);
                break;
        }
    }
}
