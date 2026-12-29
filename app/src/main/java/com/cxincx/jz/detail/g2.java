package com.cxincx.jz.detail;

import com.cxincx.jz.detail.vm.PreIncomeConfirmViewModel;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PreIncomeConfirmActivity f1367e;

    public g2(PreIncomeConfirmActivity preIncomeConfirmActivity, double d) {
        this.f1367e = preIncomeConfirmActivity;
        this.d = d;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        PreIncomeConfirmActivity preIncomeConfirmActivity = this.f1367e;
        ((PreIncomeConfirmViewModel) preIncomeConfirmActivity.getViewModel()).save(this.d, preIncomeConfirmActivity.mBinding.ckb.isChecked());
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Object obj) {
        PreIncomeConfirmActivity preIncomeConfirmActivity = this.f1367e;
        preIncomeConfirmActivity.dismissLoadingDialog();
        Toaster.show(((PreIncomeConfirmViewModel) preIncomeConfirmActivity.getViewModel()).isPreSpeeding() ? com.cxincx.jz.R.string.pre_speeding_success : com.cxincx.jz.R.string.pre_income_success);
        if (((PreIncomeConfirmViewModel) preIncomeConfirmActivity.getViewModel()).getParams() != null) {
            AutoService.p();
        }
        preIncomeConfirmActivity.finish();
    }
}
