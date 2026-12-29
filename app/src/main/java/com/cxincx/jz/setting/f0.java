package com.cxincx.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f2274b;

    public /* synthetic */ f0(c0 c0Var, int i10) {
        this.f2273a = i10;
        this.f2274b = c0Var;
    }
    public final void run() {
        switch (this.f2273a) {
            case 0:
                this.f2274b.f2146b.requestLocation();
                break;
            default:
                this.f2274b.f2146b.mBinding.layoutLocation.getSwitch().setChecked(false);
                break;
        }
    }
}
