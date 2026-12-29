package com.cxincx.jz.detail;

import com.cxincx.jz.detail.vm.DetailRefundViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements l5.e, l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailRefundViewModel f1676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailRefundActivity f1677b;

    public /* synthetic */ x0(DetailRefundActivity detailRefundActivity, DetailRefundViewModel detailRefundViewModel) {
        this.f1677b = detailRefundActivity;
        this.f1676a = detailRefundViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r12v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(boolean z4, boolean z7) {
        DetailRefundActivity detailRefundActivity = this.f1677b;
        if (z4) {
            detailRefundActivity.showDeleteDialog();
            return;
        }
        DetailRefundViewModel detailRefundViewModel = this.f1676a;
        if (detailRefundViewModel.getAccountEntity() == null) {
            Toaster.show(com.cxincx.jz.R.string.detail_refund_none);
            return;
        }
        double dB = com.cxincx.jz.core.util.d.B(detailRefundActivity.mBinding.tvAmount.getText().toString());
        double dA = 0.0d;
        if (dB == 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.common_error_amount_invalid);
            return;
        }
        if (detailRefundActivity.mBinding.tvAccountAmount.getVisibility() == 0 && detailRefundViewModel.getAccountAmount() == 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.detail_refund_account_amount_error);
            return;
        }
        if (dB > detailRefundViewModel.getMaxAmount()) {
            dA = com.cxincx.jz.core.util.d.A(dB - detailRefundViewModel.getMaxAmount());
            dB = com.cxincx.jz.core.util.d.A(detailRefundViewModel.getMaxAmount());
        }
        double d = dA;
        double d7 = dB;
        if (!((DetailRefundViewModel) detailRefundActivity.getViewModel()).isIncomeType() || com.cxincx.jz.core.state.d.s().irc < s5.a.p()) {
            detailRefundActivity.save((DetailRefundViewModel) detailRefundActivity.getViewModel(), d7, d);
        } else {
            o1.a.w(detailRefundActivity, 29, new y0(this, d7, d), null, false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void c(String str) {
        DetailRefundActivity detailRefundActivity = this.f1677b;
        detailRefundActivity.mBinding.tvAmount.setText(str);
        ((DetailRefundViewModel) detailRefundActivity.getViewModel()).updateAccountAmount(com.cxincx.jz.core.util.d.B(str));
        detailRefundActivity.mBinding.tvAccountAmount.setText(com.cxincx.jz.utils.b.a(this.f1676a.getAccountAmount()));
    }
}
