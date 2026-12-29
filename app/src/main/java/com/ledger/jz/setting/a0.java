package com.ledger.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f2009a;

    public a0(b0 b0Var) {
        this.f2009a = b0Var;
    }
    public final void run() {
        DetailActionSettingActivity.ViewHolder viewHolder = this.f2009a.f2099a;
        this.f2009a._outer().mBinding.rvList.startDrag(viewHolder);
    }
}
