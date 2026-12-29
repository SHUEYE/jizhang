package com.cxincx.jz.detail.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.jz.databinding.DetailCreateHandlingFeeLayoutBinding;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCreateHandlingFeeLayoutBinding f1656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1657b;
    public final /* synthetic */ k c;
    public final /* synthetic */ double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f1658e;

    public j(DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding, Context context, k kVar, double d, AlertDialog alertDialog) {
        this.f1656a = detailCreateHandlingFeeLayoutBinding;
        this.f1657b = context;
        this.c = kVar;
        this.d = d;
        this.f1658e = alertDialog;
    }
    public final void onClick(View view) {
        double d;
        boolean zB = com.cxincx.jz.core.state.d.b("handling_fee_dialog_type", false);
        k kVar = this.c;
        double d7 = this.d;
        Context context = this.f1657b;
        DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding = this.f1656a;
        if (zB) {
            double dB = com.cxincx.jz.core.util.d.B(detailCreateHandlingFeeLayoutBinding.edtOther.getText().toString());
            if (dB <= 0.0d) {
                detailCreateHandlingFeeLayoutBinding.inputOther.setError(context.getString(com.cxincx.jz.R.string.detail_create_handling_fee_error));
                return;
            } else {
                kVar.a(com.cxincx.jz.core.util.d.A(d7 - dB), false);
                z.i(detailCreateHandlingFeeLayoutBinding.edtOther, context);
            }
        } else {
            if (detailCreateHandlingFeeLayoutBinding.rgType.getCheckedButtonId() == com.cxincx.jz.R.id.rb_percent) {
                if (detailCreateHandlingFeeLayoutBinding.tab.getSelectedTabPosition() == 0) {
                    com.cxincx.jz.core.state.d.A(detailCreateHandlingFeeLayoutBinding.edt.getText().toString(), "handling_fee_dialog_rate1");
                } else {
                    com.cxincx.jz.core.state.d.A(detailCreateHandlingFeeLayoutBinding.edt.getText().toString(), "handling_fee_dialog_rate2");
                }
            }
            double dI = com.cxincx.jz.core.db.a.i(d7, detailCreateHandlingFeeLayoutBinding);
            if (dI == 0.0d) {
                kVar.a(0.0d, detailCreateHandlingFeeLayoutBinding.rbHandlingFee1.isChecked());
            } else {
                if (detailCreateHandlingFeeLayoutBinding.tab.getSelectedTabPosition() == 1) {
                    dI = com.cxincx.jz.core.util.d.A(-dI);
                }
                if (detailCreateHandlingFeeLayoutBinding.rbHandlingFee1.isChecked()) {
                    d = d7 + dI;
                } else {
                    d = d7;
                    d7 -= dI;
                }
                if (d7 <= 0.0d) {
                    detailCreateHandlingFeeLayoutBinding.input.setError(context.getString(com.cxincx.jz.R.string.detail_create_handling_fee_error));
                    return;
                } else {
                    if (d <= 0.0d) {
                        detailCreateHandlingFeeLayoutBinding.input.setError(context.getString(com.cxincx.jz.R.string.detail_create_handling_fee_error2));
                        return;
                    }
                    kVar.a(dI, detailCreateHandlingFeeLayoutBinding.rbHandlingFee1.isChecked());
                }
            }
            z.i(detailCreateHandlingFeeLayoutBinding.edt, context);
        }
        this.f1658e.dismiss();
    }
}
