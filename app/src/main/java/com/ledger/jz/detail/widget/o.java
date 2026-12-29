package com.ledger.jz.detail.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f1664b;
    public final /* synthetic */ double c;
    public final /* synthetic */ TextInputLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f1665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f1666f;
    public final /* synthetic */ AlertDialog g;

    public o(double d, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Context context, p pVar, AlertDialog alertDialog) {
        this.f1663a = 0;
        this.c = d;
        this.f1664b = textInputEditText;
        this.d = textInputLayout;
        this.f1665e = context;
        this.f1666f = pVar;
        this.g = alertDialog;
    }

    public o(TextInputEditText textInputEditText, double d, TextInputLayout textInputLayout, Context context, p pVar, AlertDialog alertDialog) {
        this.f1663a = 1;
        this.f1664b = textInputEditText;
        this.c = d;
        this.d = textInputLayout;
        this.f1665e = context;
        this.f1666f = pVar;
        this.g = alertDialog;
    }
    public final void onClick(View view) {
        double dB = 0.0d;
        switch (this.f1663a) {
            case 0:
                boolean zB = com.ledger.jz.core.state.d.b("interest_dialog_type", false);
                double d = this.c;
                TextInputEditText textInputEditText = this.f1664b;
                double dMax = zB ? Math.max(com.ledger.jz.core.util.d.A(d - com.ledger.jz.core.util.d.B(textInputEditText.getText().toString().trim())), 0.0d) : com.ledger.jz.core.util.d.B(textInputEditText.getText().toString().trim());
                Context context = this.f1665e;
                if (dMax <= d) {
                    this.f1666f.b(dMax);
                    z.i(textInputEditText, context);
                    this.g.dismiss();
                } else {
                    this.d.setError(context.getString(com.ledger.jz.R.string.detail_create_interest_error));
                }
                break;
            default:
                boolean zB2 = com.ledger.jz.core.state.d.b("preferential_dialog_type", false);
                Context context2 = this.f1665e;
                TextInputEditText textInputEditText2 = this.f1664b;
                if (zB2) {
                    double dB2 = com.ledger.jz.core.util.d.B(textInputEditText2.getText().toString().trim());
                    double d7 = this.c;
                    if (dB2 < d7) {
                        this.d.setError(context2.getString(com.ledger.jz.R.string.detail_create_preferential_error));
                    } else {
                        dB = com.ledger.jz.core.util.d.A(dB2 - d7);
                    }
                } else {
                    dB = com.ledger.jz.core.util.d.B(textInputEditText2.getText().toString().trim());
                }
                this.f1666f.b(dB);
                z.i(textInputEditText2, context2);
                this.g.dismiss();
                break;
        }
    }
}
