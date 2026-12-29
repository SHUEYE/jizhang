package com.ledger.jz.setting;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeatureSettingActivity f2289b;

    public /* synthetic */ i0(FeatureSettingActivity featureSettingActivity, int i10) {
        this.f2288a = i10;
        this.f2289b = featureSettingActivity;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f2288a) {
            case 0:
                FeatureSettingActivity featureSettingActivity = this.f2289b;
                featureSettingActivity.verifyVip(featureSettingActivity.mBinding.switchMember.getSwitch(), z4, new h0(0, z4));
                break;
            case 1:
                FeatureSettingActivity featureSettingActivity2 = this.f2289b;
                featureSettingActivity2.verifyVip(featureSettingActivity2.mBinding.switchShop.getSwitch(), z4, new h0(1, z4));
                break;
            case 2:
                FeatureSettingActivity featureSettingActivity3 = this.f2289b;
                featureSettingActivity3.verifyVip(featureSettingActivity3.mBinding.switchTag.getSwitch(), z4, new h0(2, z4));
                break;
            case 3:
                FeatureSettingActivity featureSettingActivity4 = this.f2289b;
                featureSettingActivity4.verifyVip(featureSettingActivity4.mBinding.switchCurrency.getSwitch(), z4, new h0(3, z4));
                break;
            case 4:
                FeatureSettingActivity featureSettingActivity5 = this.f2289b;
                featureSettingActivity5.verifyVip(featureSettingActivity5.mBinding.switchPreferential.getSwitch(), z4, new h0(4, z4));
                break;
            default:
                if (!z4) {
                    com.ledger.jz.core.state.d.F(false);
                } else {
                    o1.a.w(this.f2289b, 32, new com.ledger.jz.core.db.e(8), new com.ledger.jz.chart.g(5, this), true);
                }
                break;
        }
    }
}
