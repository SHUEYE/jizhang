// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.setting;

import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.about.FreeEditionActivity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2284b;

    public /* synthetic */ h0(int i10, boolean z4) {
        this.f2283a = i10;
        this.f2284b = z4;
    }
    public final void run() {
        switch (this.f2283a) {
            case 0:
                boolean z4 = !this.f2284b;
                com.ledger.jz.core.state.d.K = z4;
                com.ledger.jz.account.vm.e.b("hide_member", z4).e(new com.ledger.jz.core.event.m());
                da.e.b().e(new com.ledger.jz.core.event.h(3));
                break;
            case 1:
                boolean z7 = !this.f2284b;
                com.ledger.jz.core.state.d.L = z7;
                com.ledger.jz.account.vm.e.b("hide_shop", z7).e(new com.ledger.jz.core.event.n());
                da.e.b().e(new com.ledger.jz.core.event.h(6));
                break;
            case 2:
                boolean z10 = !this.f2284b;
                com.ledger.jz.core.state.d.M = z10;
                com.ledger.jz.account.vm.e.b("hide_tag", z10).e(new com.ledger.jz.core.event.p());
                da.e.b().e(new com.ledger.jz.core.event.h(1));
                break;
            case 3:
                boolean z11 = !this.f2284b;
                com.ledger.jz.core.state.d.O = z11;
                com.ledger.jz.account.vm.e.b("hide_currency", z11).e(new com.ledger.jz.core.event.h(8));
                break;
            case 4:
                boolean z12 = !this.f2284b;
                com.ledger.jz.core.state.d.P = z12;
                com.ledger.jz.account.vm.e.b("hide_preferential", z12).e(new k3.g());
                break;
            default:
                BaseApplication baseApplication = BaseApplication.f1092a;
                new com.ledger.jz.core.util.h(baseApplication, -3, baseApplication.getString(com.ledger.jz.R.string.app_name), com.ledger.jz.R.drawable.ic_action_eco, baseApplication.getString(com.ledger.jz.R.string.vip_limit_time_out_notify), baseApplication.getString(com.ledger.jz.R.string.vip_limit_time_out_notify_content), false).b(FreeEditionActivity.class, null);
                if (this.f2284b) {
                    Toaster.show(com.ledger.jz.R.string.vip_limit_time_out_toast);
                }
                break;
        }
    }
}
