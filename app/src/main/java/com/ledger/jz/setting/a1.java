package com.ledger.jz.setting;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingLockActivity f2011b;

    public /* synthetic */ a1(SettingLockActivity settingLockActivity, int i10) {
        this.f2010a = i10;
        this.f2011b = settingLockActivity;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f2010a) {
            case 0:
                if (!z4) {
                    com.ledger.jz.core.state.d.E = "";
                    com.ledger.jz.core.state.d.A("", "lock");
                } else {
                    o1.a.w(this.f2011b, 17, new z0(this, 0), new z0(this, 1), true);
                }
                break;
            default:
                if (!z4) {
                    com.ledger.jz.core.state.d.F = false;
                    com.ledger.jz.core.state.d.A(Boolean.FALSE, "lock_finger");
                } else {
                    o1.a.w(this.f2011b, 17, new b1(this, 0), new b1(this, 1), true);
                }
                break;
        }
    }
}
