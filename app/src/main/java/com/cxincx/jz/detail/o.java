package com.cxincx.jz.detail;

import android.widget.CompoundButton;
import com.cxincx.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements CompoundButton.OnCheckedChangeListener {
    public DetailCalendarActivity _outer() { return this.f1401a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarActivity.SettingDialog f1401a;

    public o(DetailCalendarActivity.SettingDialog settingDialog) {
        this.f1401a = settingDialog;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        com.cxincx.jz.core.state.d.f9446d0 = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), "calendar_show_lunar");
        DetailCalendarActivity.SettingDialog settingDialog = this.f1401a;
        this.f1401a._outer().mHeaderBinding.calendar.g();
        this.f1401a._outer().mMonthAdapter.notifyDataSetChanged();
    }
}
