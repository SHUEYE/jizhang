package com.ledger.jz.detail.widget;

import android.content.Context;
import android.text.Editable;
import com.ledger.jz.databinding.DetailCreateHandlingFeeLayoutBinding;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends v2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1648b;
    public final /* synthetic */ double c;
    public final /* synthetic */ Object d;

    public f(Context context, double d, DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding) {
        this.f1647a = 0;
        this.f1648b = context;
        this.c = d;
        this.d = detailCreateHandlingFeeLayoutBinding;
    }

    public f(Context context, TextInputLayout textInputLayout, double d) {
        this.f1647a = 1;
        this.f1648b = context;
        this.d = textInputLayout;
        this.c = d;
    }
    public final void afterTextChanged(Editable editable) {
        double d = this.c;
        Object obj = this.d;
        Context context = this.f1648b;
        switch (this.f1647a) {
            case 0:
                com.ledger.jz.core.db.a.a(context, d, (DetailCreateHandlingFeeLayoutBinding) obj);
                break;
            default:
                TextInputLayout textInputLayout = (TextInputLayout) obj;
                if (!context.getString(com.ledger.jz.R.string.detail_create_interest_hint2).equals(textInputLayout.getHint())) {
                    textInputLayout.setHelperText("");
                } else {
                    double dB = com.ledger.jz.core.util.d.B(editable.toString());
                    textInputLayout.setHelperText(context.getString(com.ledger.jz.R.string.detail_create_interest3, com.ledger.jz.utils.b.i(Math.max(com.ledger.jz.core.util.d.A(d - dB), 0.0d)), com.ledger.jz.utils.b.i(d), com.ledger.jz.utils.b.i(dB)));
                }
                break;
        }
    }
}
