package com.cxincx.jz.detail.widget;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f1662b;
    public final /* synthetic */ AlertDialog c;
    public final /* synthetic */ TextInputEditText d;

    public /* synthetic */ n(TextInputLayout textInputLayout, AlertDialog alertDialog, TextInputEditText textInputEditText, int i10) {
        this.f1661a = i10;
        this.f1662b = textInputLayout;
        this.c = alertDialog;
        this.d = textInputEditText;
    }
    public final void onClick(View view) {
        switch (this.f1661a) {
            case 0:
                boolean zB = com.cxincx.jz.core.state.d.b("interest_dialog_type", false);
                com.cxincx.jz.core.state.d.A(Boolean.valueOf(!zB), "interest_dialog_type");
                AlertDialog alertDialog = this.c;
                TextInputLayout textInputLayout = this.f1662b;
                if (zB) {
                    textInputLayout.setHint(com.cxincx.jz.R.string.detail_create_interest_hint);
                    alertDialog.setTitle(com.cxincx.jz.R.string.detail_create_interest_title);
                } else {
                    textInputLayout.setHint(com.cxincx.jz.R.string.detail_create_interest_hint2);
                    alertDialog.setTitle(com.cxincx.jz.R.string.detail_create_interest_title2);
                }
                this.d.setText("");
                break;
            default:
                boolean zB2 = com.cxincx.jz.core.state.d.b("preferential_dialog_type", false);
                com.cxincx.jz.core.state.d.A(Boolean.valueOf(!zB2), "preferential_dialog_type");
                AlertDialog alertDialog2 = this.c;
                TextInputLayout textInputLayout2 = this.f1662b;
                if (zB2) {
                    textInputLayout2.setHint(com.cxincx.jz.R.string.detail_create_preferential_msg);
                    alertDialog2.setTitle(com.cxincx.jz.R.string.detail_create_preferential_title);
                } else {
                    textInputLayout2.setHint(com.cxincx.jz.R.string.detail_create_preferential_msg2);
                    alertDialog2.setTitle(com.cxincx.jz.R.string.detail_create_preferential_title2);
                }
                this.d.setText("");
                textInputLayout2.setError("");
                break;
        }
    }
}
