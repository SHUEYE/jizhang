package com.ledger.jz.setting;

import android.widget.CompoundButton;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.LocationEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateSettingActivity f2146b;

    public /* synthetic */ c0(DetailCreateSettingActivity detailCreateSettingActivity, int i10) {
        this.f2145a = i10;
        this.f2146b = detailCreateSettingActivity;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f2145a) {
            case 0:
                this.f2146b.mChange = true;
                com.ledger.jz.core.state.d.C = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "keyboard_show_calculate");
                break;
            case 1:
                this.f2146b.mChange = true;
                com.ledger.jz.core.state.d.B = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "keyboard_desc");
                break;
            case 2:
                if (!z4) {
                    com.ledger.jz.core.state.d.A(Boolean.FALSE, "location");
                } else {
                    boolean z7 = com.ledger.jz.core.db.h.n(LocationEntity.class).c(0L) < ((long) s5.a.q(10, -10));
                    DetailCreateSettingActivity detailCreateSettingActivity = this.f2146b;
                    if (!z7) {
                        o1.a.w(detailCreateSettingActivity, 50, new f0(this, 0), new f0(this, 1), true);
                    } else {
                        detailCreateSettingActivity.requestLocation();
                    }
                }
                break;
            case 3:
                this.f2146b.mChange = true;
                AppConfigEntity.d(Boolean.valueOf(z4), "change_account_by_type");
                break;
            default:
                this.f2146b.mChange = true;
                AppConfigEntity.d(Boolean.valueOf(z4), "change_member_by_type");
                break;
        }
    }
}
