package com.cxincx.jz.setting;

import com.cxincx.jz.setting.lock.LockActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f2405b;

    public /* synthetic */ z0(a1 a1Var, int i10) {
        this.f2404a = i10;
        this.f2405b = a1Var;
    }
    public final void run() {
        switch (this.f2404a) {
            case 0:
                LockActivity.start(this.f2405b.f2011b.getActivity(), true);
                break;
            default:
                this.f2405b.f2011b.mBinding.switchLock.setChecked(false);
                break;
        }
    }
}
