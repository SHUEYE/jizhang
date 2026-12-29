package com.cxincx.jz.setting.bx;

import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.bx.vm.BxConfirmViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f2137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BxConfirmActivity f2138f;

    public e(BxConfirmActivity bxConfirmActivity, double d, boolean z4) {
        this.f2138f = bxConfirmActivity;
        this.d = d;
        this.f2137e = z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        ((BxConfirmViewModel) this.f2138f.getViewModel()).save(this.d, this.f2137e);
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Object obj) {
        BxConfirmActivity bxConfirmActivity = this.f2138f;
        bxConfirmActivity.dismissLoadingDialog();
        Toaster.show(com.cxincx.jz.R.string.bx_success);
        if (((BxConfirmViewModel) bxConfirmActivity.getViewModel()).getBxParams() != null) {
            AutoService.p();
        }
        bxConfirmActivity.finish();
    }
}
