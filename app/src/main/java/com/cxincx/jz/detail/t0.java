package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.detail.vm.DetailRefundViewModel;
import com.cxincx.jz.detail.widget.DetailRemarkDialog;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailRefundViewModel f1525b;
    public final /* synthetic */ DetailRefundActivity c;

    public /* synthetic */ t0(DetailRefundActivity detailRefundActivity, DetailRefundViewModel detailRefundViewModel, int i10) {
        this.f1524a = i10;
        this.c = detailRefundActivity;
        this.f1525b = detailRefundViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1524a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.b(this.c.getActivity(), com.cxincx.jz.R.string.detail_refund_account_amount, this.f1525b.getAccountAmount(), com.cxincx.jz.R.string.detail_refund_account_amount_hint, new i(28, this));
                break;
            case 1:
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(this.f1525b.getDate());
                com.cxincx.jz.widget.dialog.d.c(this.c.getActivity(), calendar, new v0(this, calendar, 0));
                break;
            case 2:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(this.f1525b.getDate());
                com.cxincx.jz.widget.dialog.d.r(this.c.getActivity(), calendar2, new w0(this, calendar2, 0));
                break;
            default:
                DetailRefundActivity detailRefundActivity = this.c;
                DetailRemarkDialog.show(detailRefundActivity.getActivity(), detailRefundActivity.mBinding.tvRemark.getText().toString(), this.f1525b.getDetailType(), new c(2, this));
                break;
        }
    }
}
