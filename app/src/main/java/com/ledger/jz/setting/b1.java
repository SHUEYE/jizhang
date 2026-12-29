package com.ledger.jz.setting;

import com.ledger.jz.base.XXBaseActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f2101b;

    public /* synthetic */ b1(a1 a1Var, int i10) {
        this.f2100a = i10;
        this.f2101b = a1Var;
    }
    public final void run() {
        switch (this.f2100a) {
            case 0:
                SettingLockActivity settingLockActivity = this.f2101b.f2011b;
                com.bumptech.glide.manager.t tVar = new com.bumptech.glide.manager.t((XXBaseActivity) settingLockActivity.getActivity());
                tVar.f1029b = new com.ledger.jz.main.home.f(5, this);
                settingLockActivity.mFingerDialog = tVar.a().f1125a;
                break;
            default:
                this.f2101b.f2011b.mBinding.switchFinger.setChecked(false);
                break;
        }
    }
}
