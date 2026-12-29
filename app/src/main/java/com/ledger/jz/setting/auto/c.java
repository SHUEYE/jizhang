package com.ledger.jz.setting.auto;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoConfigActivity f2022b;

    public /* synthetic */ c(AutoConfigActivity autoConfigActivity, int i10) {
        this.f2021a = i10;
        this.f2022b = autoConfigActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.auto.AutoConfigActivity.h(com.ledger.jz.setting.auto.AutoConfigActivity):com.ledger.jz.setting.auto.service.AutoConfig */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f2021a) {
            case 0:
                this.f2022b.mConfig.mt = z4;
                break;
            case 1:
                this.f2022b.mConfig.mtwm = z4;
                break;
            case 2:
                this.f2022b.mConfig.mtyx = z4;
                break;
            case 3:
                this.f2022b.mConfig.dzdp = z4;
                break;
            case 4:
                this.f2022b.mConfig.pdd = z4;
                break;
            case 5:
                this.f2022b.mConfig.dy = z4;
                break;
            case 6:
                this.f2022b.mConfig.dyjs = z4;
                break;
            case 7:
                this.f2022b.mConfig.dyhs = z4;
                break;
            case 8:
                this.f2022b.mConfig.dysc = z4;
                break;
            case 9:
                this.f2022b.mConfig.dss = z4;
                break;
            case 10:
                this.f2022b.mConfig.szrmb = z4;
                break;
            case 11:
                this.f2022b.mConfig.wx = z4;
                break;
            case 12:
                this.f2022b.mConfig.ali = z4;
                break;
            case 13:
                this.f2022b.mConfig.wsbank = z4;
                break;
            case 14:
                this.f2022b.mConfig.ysf = z4;
                break;
            case 15:
                this.f2022b.mConfig.jd = z4;
                break;
            case 16:
                this.f2022b.mConfig.jdjr = z4;
                break;
            default:
                this.f2022b.mConfig.jdwm = z4;
                break;
        }
    }
}
