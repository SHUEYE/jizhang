package com.ledger.jz.detail;

import com.ledger.jz.entity.AppConfigEntity;
import com.google.android.material.button.MaterialButtonToggleGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarActivity f1389a;

    public l(DetailCalendarActivity detailCalendarActivity) {
        this.f1389a = detailCalendarActivity;
    }
    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z4) {
        if (z4) {
            if (i10 == com.ledger.jz.R.id.rb_heat_speeding) {
                com.ledger.jz.core.state.l.f9475a = 1;
                AppConfigEntity.d(1, "calendar_heat_map");
            } else if (i10 == com.ledger.jz.R.id.rb_heat_income) {
                com.ledger.jz.core.state.l.f9475a = 2;
                AppConfigEntity.d(2, "calendar_heat_map");
            } else if (i10 == com.ledger.jz.R.id.rb_heat_balance) {
                com.ledger.jz.core.state.l.f9475a = 3;
                AppConfigEntity.d(3, "calendar_heat_map");
            } else {
                com.ledger.jz.core.state.l.f9475a = 0;
                AppConfigEntity.d(0, "calendar_heat_map");
            }
            this.f1389a.updateHeatMap();
            materialButtonToggleGroup.performHapticFeedback(3);
        }
    }
}
