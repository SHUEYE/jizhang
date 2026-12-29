package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.jz.setting.cycle.vm.CycleViewModel;
import com.ledger.jz.setting.cycle.vm.InstallmentDetailViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InstallmentDetailActivity f2223b;

    public /* synthetic */ x(InstallmentDetailActivity installmentDetailActivity, int i10) {
        this.f2222a = i10;
        this.f2223b = installmentDetailActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        InstallmentDetailActivity installmentDetailActivity = this.f2223b;
        switch (this.f2222a) {
            case 0:
                if (!((InstallmentDetailViewModel) installmentDetailActivity.getViewModel()).isEditMode() && CycleViewModel.isNeedVip()) {
                    o1.a.w(installmentDetailActivity, 8, new com.ledger.jz.chart.g(24, this), null, true);
                } else {
                    installmentDetailActivity.save();
                }
                break;
            default:
                com.ledger.jz.widget.dialog.d.f(installmentDetailActivity.getActivity(), installmentDetailActivity.getString(com.ledger.jz.R.string.cycle_installment_detail_repay), installmentDetailActivity.getString(com.ledger.jz.R.string.cycle_installment_repay_tip, com.ledger.jz.utils.b.a(((InstallmentDetailViewModel) installmentDetailActivity.getViewModel()).getLastFee())), installmentDetailActivity.getString(com.ledger.jz.R.string.action_confirm), new com.ledger.jz.setting.auto.s(14, this));
                break;
        }
    }
}
