package com.ledger.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingF1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.detail.selector.h f2276b;

    public SettingF1(com.ledger.jz.detail.selector.h hVar, int i10) {
        this.f2275a = i10;
        this.f2276b = hVar;
    }
    public final void run() {
        switch (this.f2275a) {
            case 0:
                ((SettingThemeActivity) this.f2276b.f1493b).mBinding.ckbTheme.postDelayed(new com.ledger.jz.chart.g(11, this), 266L);
                break;
            case 1:
                ((SettingThemeActivity) this.f2276b.f1493b).mBinding.ckbTheme.setChecked(false);
                break;
            default:
                com.ledger.jz.core.state.d.f9456l = false;
                com.ledger.jz.core.state.d.A(Boolean.FALSE, "dynamic_theme");
                da.e.b().e(new com.ledger.jz.core.event.i());
                SettingThemeActivity settingThemeActivity = (SettingThemeActivity) this.f2276b.f1493b;
                if (!settingThemeActivity.isFinishingOrDestroyed()) {
                    settingThemeActivity.recreate();
                }
                break;
        }
    }
}
