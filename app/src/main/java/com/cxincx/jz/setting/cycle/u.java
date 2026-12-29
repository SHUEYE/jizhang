package com.cxincx.jz.setting.cycle;

import com.cxincx.jz.setting.cycle.vm.InstallmentCreateViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements l5.e, l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f2195a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.setting.cycle.t.onClick(android.view.View):void] */
    public /* synthetic */ u(t tVar) {
        this.f2195a = tVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(boolean z4, boolean z7) {
        InstallmentCreateActivity installmentCreateActivity = this.f2195a.f2194b;
        ((InstallmentCreateViewModel) installmentCreateActivity.getViewModel()).setAmount(com.cxincx.jz.core.util.d.C(installmentCreateActivity.mBinding.tvInstallmentAmount.getText()));
        installmentCreateActivity.updateTip();
    }
    public void c(String str) {
        this.f2195a.f2194b.mBinding.tvInstallmentAmount.setText(str);
    }
}
