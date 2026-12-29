package com.cxincx.jz.account;

import com.cxincx.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f1174b;

    public /* synthetic */ n0(o0 o0Var, int i10) {
        this.f1173a = i10;
        this.f1174b = o0Var;
    }
    public final void run() {
        switch (this.f1173a) {
            case 0:
                this.f1174b.f1178b.mBinding.ckbCreditAmount.setChecked(false);
                AppConfigEntity.d(Boolean.TRUE, "credit_sort_auto");
                da.e.b().e(new z2.e());
                break;
            default:
                this.f1174b.f1178b.mBinding.ckbCredit.setChecked(false);
                break;
        }
    }
}
