package com.ledger.jz.detail.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import com.ledger.jz.databinding.DetailCreateHandlingFeeLayoutBinding;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends v2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1650b;
    public final /* synthetic */ String c;
    public final /* synthetic */ double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1651e;

    public g(double d, DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding, Context context, String str) {
        this.f1649a = 0;
        this.d = d;
        this.f1651e = detailCreateHandlingFeeLayoutBinding;
        this.f1650b = context;
        this.c = str;
    }

    public g(TextInputLayout textInputLayout, Context context, String str, double d) {
        this.f1649a = 1;
        this.f1651e = textInputLayout;
        this.f1650b = context;
        this.c = str;
        this.d = d;
    }
    public final void afterTextChanged(Editable editable) {
        double d = this.d;
        String str = this.c;
        Object obj = this.f1651e;
        Context context = this.f1650b;
        switch (this.f1649a) {
            case 0:
                double dB = com.ledger.jz.core.util.d.B(editable.toString());
                String strI = com.ledger.jz.utils.b.i(dB);
                DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding = (DetailCreateHandlingFeeLayoutBinding) obj;
                if (dB <= d) {
                    detailCreateHandlingFeeLayoutBinding.inputOther.setHelperText(context.getString(com.ledger.jz.R.string.detail_create_handling_fee_rb3, str, strI, com.ledger.jz.utils.b.i(d - dB)));
                } else {
                    detailCreateHandlingFeeLayoutBinding.inputOther.setHelperText(context.getString(com.ledger.jz.R.string.detail_create_handling_fee_rb2, str, strI, com.ledger.jz.utils.b.i(dB - d)));
                }
                break;
            default:
                TextInputLayout textInputLayout = (TextInputLayout) obj;
                if (!TextUtils.isEmpty(editable)) {
                    double dB2 = com.ledger.jz.core.util.d.B(editable.toString());
                    if (!str.contentEquals(textInputLayout.getHint())) {
                        textInputLayout.setHelperText(context.getString(com.ledger.jz.R.string.detail_create_preferential3, com.ledger.jz.utils.b.i(dB2), com.ledger.jz.utils.b.i(dB2 + d), com.ledger.jz.utils.b.i(d)));
                    } else {
                        textInputLayout.setHelperText(context.getString(com.ledger.jz.R.string.detail_create_preferential3, com.ledger.jz.utils.b.i(dB2 - d), com.ledger.jz.utils.b.i(dB2), com.ledger.jz.utils.b.i(d)));
                    }
                } else {
                    textInputLayout.setHelperText(context.getString(com.ledger.jz.R.string.detail_create_preferential_tip));
                }
                break;
        }
    }
}
