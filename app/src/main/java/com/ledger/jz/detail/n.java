package com.ledger.jz.detail;

import com.ledger.jz.entity.AppConfigEntity;
import com.google.android.material.button.MaterialButtonToggleGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener {
    public DetailCalendarActivity _outer() { return this.f1398a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarActivity.SettingDialog f1398a;

    public n(DetailCalendarActivity.SettingDialog settingDialog) {
        this.f1398a = settingDialog;
    }
    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z4) {
        if (z4) {
            if (i10 == com.ledger.jz.R.id.rb_sat) {
                AppConfigEntity.d(6, "calendar_week_start");
            } else if (i10 == com.ledger.jz.R.id.rb_mon) {
                AppConfigEntity.d(1, "calendar_week_start");
            } else {
                AppConfigEntity.d(7, "calendar_week_start");
            }
            this.f1398a._outer().updateWeekStart();
        }
    }
}
