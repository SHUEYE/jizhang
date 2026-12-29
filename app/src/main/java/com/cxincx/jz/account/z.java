package com.cxincx.jz.account;

import com.cxincx.jz.account.vm.AccountEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements v2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f1241b;

    public /* synthetic */ z(x xVar, int i10) {
        this.f1240a = i10;
        this.f1241b = xVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i10, Object obj) {
        switch (this.f1240a) {
            case 0:
                x xVar = this.f1241b;
                AccountEditActivity accountEditActivity = xVar.c;
                accountEditActivity.mBinding.tvRepay.setText(xVar.f1237b.getRepayDelay()[i10]);
                ((AccountEditViewModel) accountEditActivity.getViewModel()).getEntity().repayDate = ((Integer) obj).intValue();
                break;
            default:
                x xVar2 = this.f1241b;
                AccountEditActivity accountEditActivity2 = xVar2.c;
                accountEditActivity2.mBinding.tvRepay.setText(xVar2.f1237b.getRepayDate()[i10]);
                ((AccountEditViewModel) accountEditActivity2.getViewModel()).getEntity().repayDate = ((Integer) obj).intValue();
                break;
        }
    }
}
